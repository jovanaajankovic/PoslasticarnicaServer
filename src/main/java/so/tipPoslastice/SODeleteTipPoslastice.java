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
	 * Proverava ispravnost prosledjenog objekta pre nego sto se izvrsi brisanje iz
	 * baze.
	 * <p>
	 * Ova metoda proverava da li je objekat instanca klase TipPoslastice. Ako nije,
	 * baca se izuzetak i brisanje se ne izvrsava.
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
	 * Izvrsava brisanje tipa poslastice iz baze podataka.
	 * <p>
	 * Poziva se samo ako je validacija uspesno prosla. Metoda koristi delete metodu
	 * iz klase DBBroker kako bi uklonila zapis iz baze podataka koji odgovara
	 * prosledjenom objektu klase TipPoslastice.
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
