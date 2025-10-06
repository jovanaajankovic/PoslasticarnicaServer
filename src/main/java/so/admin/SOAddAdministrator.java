package so.admin;

import java.util.ArrayList;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Administrator;
import so.AbstractSO;

public class SOAddAdministrator extends AbstractSO {

	@SuppressWarnings("unchecked")
	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof Administrator)) {
			throw new Exception("Prosledjeni objekat nije instanca klase Administrator!");
		}

		Administrator a = (Administrator) ado;

		ArrayList<Administrator> administratori = (ArrayList<Administrator>) (ArrayList<?>) DBBroker.getInstance()
				.select(ado);

		for (Administrator administrator : administratori) {
			if (administrator.getUsername().equals(a.getUsername())) {
				throw new Exception("Korisnicko ime mora biti jedinstveno! Sistem ne moze da zapamti administratora!");
			}
		}

	}

	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		DBBroker.getInstance().insert(ado);
	}

}
