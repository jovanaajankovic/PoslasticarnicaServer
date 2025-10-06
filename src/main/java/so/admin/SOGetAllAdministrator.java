package so.admin;

import java.util.ArrayList;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Administrator;
import so.AbstractSO;

public class SOGetAllAdministrator extends AbstractSO {

	private ArrayList<Administrator> lista;

	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof Administrator)) {
			throw new Exception("Prosledjeni objekat nije instanca klase Administrator!");
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		ArrayList<AbstractDomainObject> administratori = DBBroker.getInstance().select(ado);
		lista = (ArrayList<Administrator>) (ArrayList<?>) administratori;
	}

	public ArrayList<Administrator> getLista() {
		return lista;
	}

}
