package so.poslastica;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Poslastica;
import so.AbstractSO;

/**
 * Sistemska operacija za brisanje poslastice iz baze podataka.
 * <p>
 * Klasa nasledjuje apstraktnu klasu AbstractSO i implementira metode validate()
 * i execute().
 * </p>
 * 
 * @author Jovana Jankovic
 */
public class SODeletePoslastica extends AbstractSO {

	/**
	 * Validacija poslastice pre brisanja iz baze.
	 * <p>
	 * Provera ukljucuje tip objekta.
	 * </p>
	 *
	 * @param ado Domen objekat koji se brise
	 * @throws java.lang.Exception ako objekat nije instanca klase Poslastica
	 */
	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof Poslastica)) {
			throw new Exception("Prosledjeni objekat nije instanca klase Poslastica!");
		}
	}

	/**
	 * Izvrsava brisanje poslastice iz baze podataka.
	 *
	 * @param ado Domen objekat koji se brise
	 * @throws java.lang.Exception ako dodje do greske pri brisanju iz baze
	 */
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		DBBroker.getInstance().delete(ado);
	}

}
