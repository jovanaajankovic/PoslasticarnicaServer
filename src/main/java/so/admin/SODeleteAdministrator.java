package so.admin;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Administrator;
import so.AbstractSO;

public class SODeleteAdministrator extends AbstractSO {

	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof Administrator)) {
			throw new Exception("Prosledjeni objekat nije instanca klase Administrator!");
		}
	}

	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		DBBroker.getInstance().delete(ado);
	}

}
