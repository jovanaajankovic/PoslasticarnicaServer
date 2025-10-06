package so.tipPoslastice;

import java.util.ArrayList;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;
import so.AbstractSO;

/**
 * Sistemska operacija za dobijanje svih tipova poslastica iz baze podataka.
 * <p>
 * Klasa nasledjuje apstraktnu klasu AbstarctSO i implementira metode validate()
 * i execute().
 * </p>
 *
 * @author Jovana Jankovic
 */
public class SOGetAllTipPoslastice extends AbstractSO {

	/** Lista tipova poslastice dobijenih iz baze */
	private ArrayList<TipPoslastice> lista;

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
	 * Izvrsava selektovanje svih tipova poslastice iz baze.
	 *
	 * @param ado Domen objekat koji se selektuje
	 * @throws java.lang.Exception ako dodje do greske pri radu sa bazom
	 */
	@SuppressWarnings("unchecked")
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		ArrayList<AbstractDomainObject> tipoviPoslastice = DBBroker.getInstance().select(ado);
		lista = (ArrayList<TipPoslastice>) (ArrayList<?>) tipoviPoslastice;
	}

	/**
	 * Vraca listu svih tipova poslastice dobijenih iz baze.
	 *
	 * @return lista tipova poslastice
	 */
	public ArrayList<TipPoslastice> getLista() {
		return lista;
	}

}
