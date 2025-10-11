package so.admin;

import java.util.ArrayList;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Administrator;
import so.AbstractSO;

/**
 * Sistemska operacija za dodavanje novog administratora u bazu podataka.
 * <p>
 * Klasa nasledjuje apstraktnu klasu AbstractSO i implementira metode validate()
 * i execute().
 * </p>
 *
 * @author Jovana Jankovic
 */
public class SOAddAdministrator extends AbstractSO {

	/**
	 * Proverava ispravnost prosledjenog objekta pre nego sto se izvrsi dodavanje u
	 * bazu.
	 * <p>
	 * Metoda proverava:
	 * <ul>
	 * <li>Da li je objekat instanca klase Administrator.</li>
	 * <li>Da li vec postoji administrator sa istim korisnickim imenom (username) u
	 * bazi.</li>
	 * </ul>
	 * Ako bilo koji od uslova nije ispunjen, baca se izuzetak.
	 * </p>
	 *
	 * @param ado Domen objekat koji se proverava
	 * @throws java.lang.Exception ako objekat nije instanca klase Administrator ili ako vec
	 *                             postoji username u bazi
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
			if (administrator.getUsername().equals(a.getUsername())) {
				throw new Exception("Korisnicko ime mora biti jedinstveno! Sistem ne moze da zapamti administratora!");
			}
		}

	}

	/**
	 * Izvrsava dodavanje novog administratora u bazu podataka.
	 * <p>
	 * Poziva se samo ako je validacija uspesno prosla. Implementacija koristi
	 * insert metodu iz klase DBBroker kako bi upisala novi zapis u bazu podataka.
	 * </p>
	 * 
	 * @see DBBroker
	 * @param ado Domen objekat koji se dodaje
	 * @throws java.lang.Exception ako dodje do greske tokom izvrsavanja SQL komande
	 *                             za dodavanje u bazu
	 */
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		DBBroker.getInstance().insert(ado);
	}

}
