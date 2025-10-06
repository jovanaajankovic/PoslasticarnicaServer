package so.racun;

import java.util.ArrayList;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Racun;
import rs.ac.bg.fon.poslasticarnica.StavkaRacuna;
import so.AbstractSO;

/**
 * Sistemska operacija za dobijanje svih racuna iz baze podataka.
 * <p>
 * Klasa nasledjuje apstraktnu klasu AbstractSO i implementira metode validate()
 * i execute().
 * </p>
 * 
 * @author Jovana Jankovic
 */
public class SOGetAllRacun extends AbstractSO {

	/** Lista svih racuna ucitanih iz baze. */
	private ArrayList<Racun> lista;

	/**
	 * Validacija objekta pre izvrsenja operacije.
	 * <p>
	 * Proverava da prosledjeni objekat predstavlja instancu klase Racun.
	 * </p>
	 *
	 * @param ado Domen objekat koji se ucitava iz baze
	 * @throws java.lang.Exception ako objekat nije instanca klase Racun
	 */
	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof Racun)) {
			throw new Exception("Prosledjeni objekat nije instanca klase Racun!");
		}
	}

	/**
	 * Izvrsava ucitavanje svih racuna iz baze.
	 * <p>
	 * Za svaki racun ucitava sve povezane stavke racuna i postavlja ih u listu
	 * stavki racuna unutar objekta tipa Racun.
	 * </p>
	 *
	 * @param ado Domen objekat koji se ucitava
	 * @throws java.lang.Exception ako dodje do greske pri radu sa bazom
	 */
	@SuppressWarnings("unchecked")
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		ArrayList<AbstractDomainObject> racuni = DBBroker.getInstance().select(ado);
		lista = (ArrayList<Racun>) (ArrayList<?>) racuni;

		for (Racun racun : lista) {

			StavkaRacuna stavkaRacuna = new StavkaRacuna();
			stavkaRacuna.setRacun(racun); // stavka racuna se vezuje za racun na kom je for each u tom momentu

			ArrayList<StavkaRacuna> stavkeRacuna = (ArrayList<StavkaRacuna>) (ArrayList<?>) DBBroker.getInstance()
					.select(stavkaRacuna); // dbb dobija upit za select iz klase stavkaracuna

			racun.setStavkeRacuna(stavkeRacuna); // trenutni racun iz for each dobija stavke racuna koje su vracene iz
													// select upita
		}
	}

	/**
	 * Vraca listu svih ucitanih racuna.
	 *
	 * @return lista racuna iz baze
	 */
	public ArrayList<Racun> getLista() {
		return lista;
	}

}
