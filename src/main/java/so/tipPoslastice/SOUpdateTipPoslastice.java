package so.tipPoslastice;

import java.util.ArrayList;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;
import so.AbstractSO;

/**
 * Sistemska operacija za izmenu postojeceg tipa poslastice u bazi podataka.
 * <p>
 * Klasa nasledjuje apstraktnu klasu AbstractSO i implementira metode validate()
 * i execute().
 * </p>
 * 
 * @author Jovana Jankovic
 */
public class SOUpdateTipPoslastice extends AbstractSO {

	/**
	 * Proverava ispravnost prosledjenog objekta pre nego sto se izvrsi dodavanje u
	 * bazu.
	 * <p>
	 * Metoda proverava:
	 * <ul>
	 * <li>Da li je objekat instanca klase TipPoslastice.</li>
	 * <li>Da li vec postoji tip poslastice sa istim nazivom u bazi.</li>
	 * </ul>
	 * Ako bilo koji od uslova nije ispunjen, baca se izuzetak.
	 * </p>
	 *
	 * @param ado Domen objekat koji se proverava
	 * @throws java.lang.Exception ako objekat nije instanca klase TipPoslastice ili
	 *                             naziv vec postoji u bazi
	 */
	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof TipPoslastice)) {
			throw new Exception("Prosledjeni objekat nije instanca klase TipPoslastice!");
		}

		TipPoslastice tp = (TipPoslastice) ado;

		@SuppressWarnings("unchecked")
		ArrayList<TipPoslastice> tipovi = (ArrayList<TipPoslastice>) (ArrayList<?>) DBBroker.getInstance().select(ado);

		for (TipPoslastice tipPoslastice : tipovi) {
			if (!tipPoslastice.getTipPoslasticeID().equals(tp.getTipPoslasticeID())) {
				if (tipPoslastice.getNaziv().equals(tp.getNaziv())) {
					throw new Exception("Ovaj tip poslastice vec postoji!");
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
