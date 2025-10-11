package so.racun;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Racun;
import rs.ac.bg.fon.poslasticarnica.StavkaRacuna;
import so.AbstractSO;

/**
 * Sistemska operacija za dodavanje novog racuna u bazu podataka.
 * <p>
 * Klasa nasledjuje apstraktnu klasu AbstractSO i implementira metode validate()
 * i execute().
 * </p>
 *
 * @author Jovana Jankovic
 */
public class SOAddRacun extends AbstractSO {

	/**
	 * Proverava ispravnost prosledjenog objekta pre nego sto se izvrsi dodavanje u
	 * bazu.
	 * <p>
	 * Metoda proverava:
	 * <ul>
	 * <li>Da li je objekat instanca klase Racun.</li>
	 * <li>Da li racun ima bar jednu stavku.</li>
	 * </ul>
	 * Ako bilo koji od uslova nije ispunjen, baca se izuzetak.
	 * </p>
	 *
	 * @param ado Domen objekat koji se proverava
	 * @throws java.lang.Exception ako objekat nije instanca klase Racun ili ako
	 *                             nema stavki na racunu
	 */
	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof Racun)) {
			throw new Exception("Prosledjeni objekat nije instanca klase Racun!");
		}

		Racun r = (Racun) ado;

		if (r.getStavkeRacuna().isEmpty()) {
			throw new Exception("Racun mora imati bar jednu stavku!");
		}

	}

	/**
	 * Izvrsava dodavanje novog racuna u bazu podataka.
	 * <p>
	 * Poziva se samo ako je validacija uspesno prosla. Implementacija koristi
	 * insert metodu iz klase DBBroker kako bi upisala novi zapis u bazu podataka.
	 * Ubacuje racun, postavlja generisani ID i ubacuje sve povezane stavke racuna.
	 * </p>
	 *
	 * @see DBBroker
	 * @param ado Domen objekat koji se dodaje
	 * @throws java.lang.Exception ako dodje do greske tokom izvrsavanja SQL komande
	 *                             za dodavanje u bazu
	 */
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		// racun autoinc, poslastica autoinc, mogu ovo da uradim na isti nacin
		// za racun je vezana stavkaracuna
		PreparedStatement ps = DBBroker.getInstance().insert(ado);

		ResultSet tableKeys = ps.getGeneratedKeys();
		tableKeys.next();
		Long racunID = tableKeys.getLong(1);

		Racun r = (Racun) ado;
		r.setRacunID(racunID);

		for (StavkaRacuna stavkaRacuna : r.getStavkeRacuna()) {
			stavkaRacuna.setRacun(r);
			DBBroker.getInstance().insert(stavkaRacuna);
		}
	}

}
