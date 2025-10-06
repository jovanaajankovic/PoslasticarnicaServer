package so.tipPoslastice;

import java.util.ArrayList;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;
import so.AbstractSO;

/**
 * Sistemska operacija za azuriranje postojeceg tipa poslastice u bazi podataka.
 * <p>
 * Klasa nasledjuje apstraktnu klasu AbstractSO i implementira metode validate()
 * i execute().
 * </p>
 * 
 * @author Jovana Jankovic
 */
public class SOUpdateTipPoslastice extends AbstractSO {

	/**
	 * Validacija objekta pre izvrsenja operacije.
	 * <p>
	 * Proverava da prosledjeni objekat predstavlja instancu klase TipPoslastice i
	 * da naziv tipa poslastice koji se azurira nije vec zauzet od strane drugog
	 * tipa.
	 * </p>
	 *
	 * @param ado Domen objekat koji se azurira
	 * @throws java.lang.Exception ako objekat nije instanca klase TipPoslastice ili
	 *                             naziv vec postoji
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
	 * Izvrsava azuriranje tipa poslastice u bazi podataka.
	 *
	 * @param ado Domen objekat koji se azurira
	 * @throws java.lang.Exception ako dodje do greske pri radu sa bazom
	 */
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		DBBroker.getInstance().update(ado);
	}

}
