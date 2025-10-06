package so.poslastica;

import java.util.ArrayList;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Poslastica;
import rs.ac.bg.fon.poslasticarnica.Sastojak;
import so.AbstractSO;

/**
 * Sistemska operacija za ucitavanje svih poslastica iz baze podataka.
 * <p>
 * Klasa nasledjuje apstraktnu klasu AbstractSO i implementira metode validate()
 * i execute().
 * </p>
 * 
 * @author Jovana Jankovic
 */
public class SOGetAllPoslastica extends AbstractSO {

	/**
	 * Lista svih poslastica preuzetih iz baze.
	 */
	private ArrayList<Poslastica> lista;

	/**
	 * Validacija objekta pre izvrsenja operacije.
	 * <p>
	 * Proverava da prosledjeni objekat predstavlja instancu klase Poslastica.
	 * </p>
	 *
	 * @param ado Domen objekat koji se koristi za operaciju
	 * @throws java.lang.Exception ako objekat nije instanca klase Poslastica
	 */
	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof Poslastica)) {
			throw new Exception("Prosledjeni objekat nije instanca klase Poslastica!");
		}
	}

	/**
	 * Izvrsava operaciju preuzimanja svih poslastica iz baze, ukljucujuci i njihove
	 * sastojke.
	 *
	 * @param ado Domen objekat koji se preuzima
	 * @throws java.lang.Exception ako dodje do greske pri radu sa bazom
	 */
	@SuppressWarnings("unchecked")
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {

		ArrayList<AbstractDomainObject> poslastice = DBBroker.getInstance().select(ado);
		lista = (ArrayList<Poslastica>) (ArrayList<?>) poslastice;

		// poslastica ima slab objekat sastojak, tako da sada moram da vratim i sastojke
		// za vracene poslastice
		for (Poslastica poslastica : lista) {
			Sastojak sastojak = new Sastojak();
			sastojak.setPoslastica(poslastica); // for each ce da prodje kroz listu poslastica i da setuje na trenutno
												// na koju je dosao

			ArrayList<Sastojak> sastojci = (ArrayList<Sastojak>) (ArrayList<?>) DBBroker.getInstance().select(sastojak); // vraca
																															// sastojke
																															// za
																															// tu
																															// poslasticu
																															// koja
																															// je
																															// trenutna
			// u klasi Sastojak je prosledjen uslov za select koji ce DBB da iskoristi

			poslastica.setSastojci(sastojci); // trenutna poslastica dobija sastojke vracene selectom
		}

	}

	/**
	 * Vraca listu preuzetih poslastica sa njihovim sastojcima.
	 *
	 * @return lista poslastica
	 */
	public ArrayList<Poslastica> getLista() {
		return lista;
	}

}
