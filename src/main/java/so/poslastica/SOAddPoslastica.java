package so.poslastica;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Poslastica;
import rs.ac.bg.fon.poslasticarnica.Sastojak;
import so.AbstractSO;

/**
 * Sistemska operacija za dodavanje nove poslastice u bazu podataka.
 * <p>
 * Klasa nasledjuje apstraktnu klasu AbstractSO i implementira metode validate()
 * i execute().
 * </p>
 * 
 * @author Jovana Jankovic
 */
public class SOAddPoslastica extends AbstractSO {

	/**
	 * Proverava ispravnost prosledjenog objekta pre nego sto se izvrsi dodavanje u
	 * bazu.
	 * <p>
	 * Metoda proverava:
	 * <ul>
	 * <li>Da li je objekat instanca klase Poslastica.</li>
	 * <li>Da li vec postoji poslastica sa istim nazivom u bazi.</li>
	 * <li>Da li je cena u rasponu od 100 do 5000din.</li>
	 * <li>Da li poslastica ima bar dva sastojka.</li>
	 * </ul>
	 * Ako bilo koji od uslova nije ispunjen, baca se izuzetak.
	 * </p>
	 *
	 * @param ado Domen objekat koji se proverava
	 * @throws java.lang.Exception ako objekat nije instanca klase Poslastica, cena
	 *                             nije validna, poslastica nema dovoljno sastojaka
	 *                             ili naziv vec postoji u bazi
	 */
	@SuppressWarnings("unchecked")
	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof Poslastica)) {
			throw new Exception("Prosledjeni objekat nije instanca klase Poslastica!");
		}

		Poslastica p = (Poslastica) ado;

		if (p.getCenaPoKomadu() < 100 || p.getCenaPoKomadu() > 5000) {
			throw new Exception("Cena mora biti izmedju 100din i 5000din!");
		}

		if (p.getSastojci().size() < 2) {
			throw new Exception("Poslastica mora da ima barem dva sastojka!");
		}

		ArrayList<Poslastica> poslastice = (ArrayList<Poslastica>) (ArrayList<?>) DBBroker.getInstance().select(ado);

		for (Poslastica poslastica : poslastice) {
			if (poslastica.getNaziv().equals(p.getNaziv())) {
				throw new Exception("Ovaj naziv poslastice vec postoji!");
			}
		}

	}

	/**
	 * Izvrsava dodavanje nove poslastice u bazu podataka.
	 * <p>
	 * Poziva se samo ako je validacija uspesno prosla. Implementacija koristi
	 * insert metodu iz klase DBBroker kako bi upisala novi zapis u bazu podataka.
	 * Ubacuje poslasticu, postavlja generisani ID i ubacuje sve povezane sastojke.
	 * </p>
	 *
	 * @see DBBroker
	 * @param ado Domen objekat koji se dodaje
	 * @throws java.lang.Exception ako dodje do greske tokom izvrsavanja SQL komande
	 *                             za dodavanje u bazu
	 */
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {

		PreparedStatement ps = DBBroker.getInstance().insert(ado); // poslastica je autoinc

		// ovde vracam kljuceve svake poslastice
		ResultSet tableKeys = ps.getGeneratedKeys();
		tableKeys.next();
		Long poslasticaID = tableKeys.getLong(1);

		// id je bio null - to sam radila u btndodajposlasticu, ovim ga setujem
		Poslastica p = (Poslastica) ado;
		p.setPoslasticaID(poslasticaID);

		// dodajem sastojak za svaku poslasticu
		for (Sastojak sastojak : p.getSastojci()) {
			sastojak.setPoslastica(p); // poslasticu sam stavila na null u btndodajsastojak, pa moram prvo da je
										// setujem ovde
			DBBroker.getInstance().insert(sastojak);
		}

	}

}
