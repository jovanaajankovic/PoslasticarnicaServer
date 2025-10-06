package so.tipPoslastice;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;
import so.AbstractSO;

/**
 * Sistemska operacija za brisanje tipa poslastice iz baze podataka.
 * <p>
 * Klasa nasledjuje apstraktnu klasu AbstractSO i implementira metode validate()
 * i execute().
 * </p>
 *
 * @author Jovana Jankovic
 */
public class SODeleteTipPoslastice extends AbstractSO {

	/**
	 * Validacija objekta pre izvrsenja operacije.
	 * <p>
	 * Proverava da prosledjeni objekat predstavlja instancu klase TipPoslastice.
	 * </p>
	 *
	 * @param ado Domen objekat koji se koristi za operaciju
	 * @throws java.lang.Exception ako objekat nije instanca klase TipPoslastice
	 */
	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof TipPoslastice)) {
			throw new Exception("Prosledjeni objekat nije instanca klase TipPoslastice!");
		}
	}

	/**
	 * Izvrsava brisanje tipa poslastice iz baze.
	 *
	 * @param ado Domen objekat koji se koristi za operaciju
	 * @throws java.lang.Exception ako dodje do greske pri radu sa bazom
	 */
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		DBBroker.getInstance().delete(ado);
	}

}
