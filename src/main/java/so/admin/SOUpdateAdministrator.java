package so.admin;

import java.util.ArrayList;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Administrator;
import so.AbstractSO;

/**
 * Sistemska operacija za izmenu postojeceg administratora u bazi podataka.
 * <p>
 * Klasa nasledjuje apstraktnu klasu AbstractSO i implementira njene metode
 * validate() i execute().
 * </p>
 * 
 * @author Jovana Jankovic
 */
public class SOUpdateAdministrator extends AbstractSO {

	/**
	 * Validira prosledjeni objekat pre izmene u bazi podataka.
	 * <p>
	 * Provera ukljucuje:
	 * <ul>
	 * <li>da je objekat tipa Administrator,</li>
	 * <li>da novi username nije vec zauzet od strane drugog administratora.</li>
	 * </ul>
	 * </p>
	 *
	 * @param ado Domen objekat koji se proverava
	 * @throws java.lang.Exception ako objekat nije instanca klase Administrator ili
	 *                             ako username vec postoji
	 */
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
			if (!administrator.getAdministratorID().equals(a.getAdministratorID())) {
				if (administrator.getUsername().equals(a.getUsername())) {
					throw new Exception("Korisnicko ime mora biti jedinstveno!");
				}
			}
		}

	}

	/**
	 * Izvrsava izmenu administratora u bazi podataka.
	 * <p>
	 * Poziva update metodu iz klase DBBroker kako bi se sacuvale izmene u bazi.
	 * </p>
	 *
	 * @param ado Domen objekat koji se azurira
	 * @throws java.lang.Exception ako dodje do greske pri SQL operaciji
	 */
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		DBBroker.getInstance().update(ado);
	}

}
