package so.admin;

import java.util.ArrayList;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Administrator;
import so.AbstractSO;

/**
 * Sistemska operacija za preuzimanje svih administratora iz baze podataka.
 * <p>
 * Klasa nasledjuje apstraktnu klasu AbstractSO i implementira njene metode
 * validate() i execute().
 * </p>
 *
 * @author Jovana Jankovic
 */
public class SOGetAllAdministrator extends AbstractSO {

	/** Lista svih administratora izabranih iz baze podataka. */
	private ArrayList<Administrator> lista;

	/**
	 * Validira prosledjeni objekat pre selektovanja iz baze podataka.
	 * <p>
	 * Ova metoda proverava da li je objekat instanca klase Administrator. Ako nije,
	 * baca se izuzetak i selektovanje se ne izvrsava.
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
	 * Izvrsava selektovanje svih administratora iz baze podataka.
	 * <p>
	 * Metoda koristi select metodu iz klase DBBroker za uzimanje svih zapisa koji
	 * odgovaraju tipu Administrator.
	 * </p>
	 *
	 * @param ado Domen objekat tipa Administrator koji se koristi za upit
	 * @throws java.lang.Exception ako dodje do greske tokom izvrsavanja SQL
	 *                             operacije
	 */
	@SuppressWarnings("unchecked")
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		ArrayList<AbstractDomainObject> administratori = DBBroker.getInstance().select(ado);
		lista = (ArrayList<Administrator>) (ArrayList<?>) administratori;
	}

	/**
	 * Vraca listu svih administratora uzetih iz baze podataka.
	 *
	 * @return lista administratora
	 */
	public ArrayList<Administrator> getLista() {
		return lista;
	}

}
