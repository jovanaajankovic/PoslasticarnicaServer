package so.tipPoslastice;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;
import so.AbstractSO;

public class SODeleteTipPoslastice extends AbstractSO {

	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof TipPoslastice)) {
			throw new Exception("Prosledjeni objekat nije instanca klase TipPoslastice!");
		}
	}

	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		DBBroker.getInstance().delete(ado);
	}

}
