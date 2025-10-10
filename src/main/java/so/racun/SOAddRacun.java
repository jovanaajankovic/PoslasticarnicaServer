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
	 * Validacija objekta pre izvrsenja operacije.
	 * <p>
	 * Proverava:
	 * <ul>
	 * <li>da prosledjeni objekat predstavlja instancu klase Racun,</li>
	 * <li>da racun sadrzi bar jednu stavku.</li>
	 * </ul>
	 * </p>
	 *
	 * @param ado Domen objekat koji se dodaje
	 * @throws java.lang.Exception ako objekat nije instanca klase Racun ili ako
	 *                             nema stavki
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
	 * Izvrsava dodavanje racuna u bazu podataka.
	 * <p>
	 * Nakon dodavanja racuna dobija se automatski generisani ID, koji se potom
	 * postavlja za sve stavke racuna pre njihovog dodavanja u bazu.
	 * </p>
	 *
	 * @param ado Domen objekat koji se dodaje
	 * @throws java.lang.Exception ako dodje do greske pri radu sa bazom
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
