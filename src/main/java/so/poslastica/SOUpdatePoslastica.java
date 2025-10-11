package so.poslastica;

import java.util.ArrayList;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Poslastica;
import so.AbstractSO;

/**
 * Sistemska operacija za izmenu postojece poslastice u bazi podataka.
 * <p>
 * Klasa nasledjuje apstraktnu klasu AbstractSO i implementira metode validate()
 * i execute().
 * </p>
 *
 * @author Jovana Jankovic
 */
public class SOUpdatePoslastica extends AbstractSO {

	/**
	 * Proverava ispravnost prosledjenog objekta pre nego sto se izvrsi dodavanje u
	 * bazu.
	 * <p>
	 * Metoda proverava:
	 * <ul>
	 * <li>Da li je objekat instanca klase Poslastica.</li>
	 * <li>Da li vec postoji poslastica sa istim nazivom u bazi.</li>
	 * <li>Da li je cena u rasponu od 100 do 5000din.</li>
	 * </ul>
	 * Ako bilo koji od uslova nije ispunjen, baca se izuzetak.
	 * </p>
	 *
	 * @param ado Domen objekat koji se proverava
	 * @throws java.lang.Exception ako objekat nije instanca klase Poslastica, cena
	 *                             nije validna ili naziv vec postoji u bazi
	 */
	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof Poslastica)) {
			throw new Exception("Prosledjeni objekat nije instanca klase Poslastica!");
		}

		Poslastica p = (Poslastica) ado;

		if (p.getCenaPoKomadu() < 100 || p.getCenaPoKomadu() > 5000) {
			throw new Exception("Cena mora biti izmedju 100din i 5000din!");
		}

		@SuppressWarnings("unchecked")
		ArrayList<Poslastica> poslastice = (ArrayList<Poslastica>) (ArrayList<?>) DBBroker.getInstance().select(ado);

		for (Poslastica poslastica : poslastice) {
			if (!poslastica.getPoslasticaID().equals(p.getPoslasticaID())) {
				if (poslastica.getNaziv().equals(p.getNaziv())) {
					throw new Exception("Ovaj naziv poslastice vec postoji!");
				}
			}
		}

	}

	/**
	 * Izvrsava izmenu poslastice u bazi podataka.
	 * <p>
	 * Poziva se samo ako je validacija uspesno prosla. Implementacija koristi
	 * update metodu iz klase DBBroker kako bi izmenila zapis u bazi podataka.
	 * </p>
	 * 
	 * @see DBBroker
	 * @param ado Domen objekat koji se menja
	 * @throws java.lang.Exception ako dodje do greske tokom izvrsavanja SQL komande
	 *                             za izmenu u bazi
	 */
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		DBBroker.getInstance().update(ado);
	}

}
