package so.racun;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Racun;
import rs.ac.bg.fon.poslasticarnica.StavkaRacuna;
import so.AbstractSO;

public class SOAddRacun extends AbstractSO {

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
