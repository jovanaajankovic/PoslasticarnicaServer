package so.tipPoslastice;

import java.util.ArrayList;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;
import so.AbstractSO;

/**
 * Sistemska operacija za ucitavanje svih tipova poslastica iz baze podataka.
 * <p>
 * Klasa nasledjuje apstraktnu klasu AbstarctSO i implementira metode validate()
 * i execute().
 * </p>
 *
 * @author Jovana Jankovic
 */
public class SOGetAllTipPoslastice extends AbstractSO {

	/** Lista svih tipova poslastice izabranih iz baze podataka. */
	private ArrayList<TipPoslastice> lista;

	/**
	 * Proverava ispravnost prosledjenog objekta pre nego sto se izvrsi ucitavanje
	 * iz baze.
	 * <p>
	 * Ova metoda proverava da li je objekat instanca klase TipPoslastice. Ako nije,
	 * baca se izuzetak i ucitavanje se ne izvrsava.
	 * </p>
	 *
	 * @param ado Domen objekat koji se proverava
	 * @throws java.lang.Exception ako objekat nije instanca klase TipPoslastice
	 */
	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof TipPoslastice)) {
			throw new Exception("Prosledjeni objekat nije instanca klase TipPoslastice!");
		}
	}

	/**
	 * Izvrsava ucitavanje svih tipova poslastica iz baze podataka.
	 * <p>
	 * Poziva se samo ako je validacija uspesno prosla. Implementacija koristi
	 * select metodu iz klase DBBroker kako bi ucitala zapis iz baze podataka.
	 * </p>
	 *
	 * @see DBBroker
	 * @param ado Domen objekat koji se ucitava
	 * @throws java.lang.Exception ako dodje do greske tokom izvrsavanja SQL komande
	 *                             za ucitavanje iz baze
	 */
	@SuppressWarnings("unchecked")
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		ArrayList<AbstractDomainObject> tipoviPoslastice = DBBroker.getInstance().select(ado);
		lista = (ArrayList<TipPoslastice>) (ArrayList<?>) tipoviPoslastice;
	}

	/**
	 * Vraca listu svih tipova poslastice ucitanih iz baze podataka.
	 *
	 * @return lista tipova poslastice
	 */
	public ArrayList<TipPoslastice> getLista() {
		return lista;
	}

}
