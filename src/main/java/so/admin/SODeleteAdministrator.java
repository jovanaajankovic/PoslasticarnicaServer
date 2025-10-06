package so.admin;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Administrator;
import so.AbstractSO;

/**
 * Sistemska operacija za brisanje administratora iz baze podataka.
 * <p>
 * Klasa nasledjuje apstraktnu klasu AbstractSO i implementira njene metode
 * validate() i execute().
 * </p>
 *
 * @author Jovana Jankovic
 */
public class SODeleteAdministrator extends AbstractSO {

	/**
	 * Validira prosledjeni objekat pre brisanja iz baze podataka.
	 * <p>
	 * Ova metoda proverava da li je objekat instanca klase Administrator. Ako nije,
	 * baca se izuzetak i brisanje se ne izvrsava.
	 * </p>
	 *
	 * @param ado Domen objekat koji se proverava
	 * @throws java.lang.Exception ako prosledjeni objekat nije instanca klase
	 *                             Administrator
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
	 * Metoda koristi delete metodu iz klase DBBroker za uklanjanje zapisa koji
	 * odgovara prosledjenom objektu klase Administrator.
	 * </p>
	 *
	 * @param ado Domen objekat tipa Administrator koji se brise
	 * @throws java.lang.Exception ako dodje do greske tokom izvrsavanja SQL
	 *                             operacije
	 */
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		DBBroker.getInstance().delete(ado);
	}

}
