package so.admin;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Administrator;
import so.AbstractSO;

/**
 * Sistemska operacija za brisanje administratora iz baze podataka.
 * <p>
 * Klasa nasledjuje apstraktnu klasu AbstractSO i implementira metode validate()
 * i execute().
 * </p>
 *
 * @author Jovana Jankovic
 */
public class SODeleteAdministrator extends AbstractSO {

	/**
	 * Proverava ispravnost prosledjenog objekta pre nego sto se izvrsi brisanje iz
	 * baze.
	 * <p>
	 * Ova metoda proverava da li je objekat instanca klase Administrator. Ako nije,
	 * baca se izuzetak i brisanje se ne izvrsava.
	 * </p>
	 *
	 * @param ado Domen objekat koji se proverava
	 * @throws java.lang.Exception ako objekat nije instanca klase Administrator
	 */
	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof Administrator)) {
			throw new Exception("Prosledjeni objekat nije instanca klase Administrator!");
		}
	}

	/**
	 * Izvrsava brisanje administratora iz baze podataka.
	 * <p>
	 * Poziva se samo ako je validacija uspesno prosla. Metoda koristi delete metodu
	 * iz klase DBBroker kako bi uklonila zapis iz baze podataka koji odgovara
	 * prosledjenom objektu klase Administrator.
	 * </p>
	 *
	 * @see DBBroker
	 * @param ado Domen objekat koji se brise
	 * @throws java.lang.Exception ako dodje do greske tokom izvrsavanja SQL
	 *                             operacije za brisanje iz baze
	 */
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		DBBroker.getInstance().delete(ado);
	}

}
