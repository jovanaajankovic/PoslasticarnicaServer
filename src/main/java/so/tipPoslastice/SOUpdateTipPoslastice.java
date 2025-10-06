package so.tipPoslastice;

import java.util.ArrayList;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;
import so.AbstractSO;

public class SOUpdateTipPoslastice extends AbstractSO {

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

	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		DBBroker.getInstance().update(ado);
	}

}
