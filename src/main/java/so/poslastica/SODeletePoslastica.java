package so.poslastica;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Poslastica;
import so.AbstractSO;

public class SODeletePoslastica extends AbstractSO {

	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof Poslastica)) {
			throw new Exception("Prosledjeni objekat nije instanca klase Poslastica!");
		}
	}

	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		DBBroker.getInstance().delete(ado);
	}

}
