package so.login;

import java.util.ArrayList;

import controller.ServerController;
import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Administrator;
import so.AbstractSO;

public class SOLogin extends AbstractSO {

	Administrator ulogovani;

	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof Administrator)) {
			throw new Exception("Prosledjeni objekat nije instanca klase Administrator!");
		}

		Administrator a = (Administrator) ado;

		for (Administrator administrator : ServerController.getInstance().getUlogovaniAdministratori()) {
			if (administrator.getUsername().equals(a.getUsername())) {
				throw new Exception("Ovaj administrator je vec ulogovan na sistem!");
			}
		}

	}

	@SuppressWarnings("unchecked")
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {

		Administrator a = (Administrator) ado;

		ArrayList<Administrator> administratori = (ArrayList<Administrator>) (ArrayList<?>) DBBroker.getInstance()
				.select(ado);

		for (Administrator administrator : administratori) {
			if (administrator.getUsername().equals(a.getUsername())
					&& administrator.getPassword().equals(a.getPassword())) {
				ulogovani = administrator;

				ServerController.getInstance().getUlogovaniAdministratori().add(administrator);
				return;
			}
		}

		throw new Exception("Korisnicko ime i sifra nisu ispravni.");

	}

	public Administrator getUlogovani() {
		return ulogovani;
	}

}
