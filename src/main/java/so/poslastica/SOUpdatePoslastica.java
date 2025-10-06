package so.poslastica;

import java.util.ArrayList;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Poslastica;
import so.AbstractSO;

public class SOUpdatePoslastica extends AbstractSO {

	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof Poslastica)) {
			throw new Exception("Prosledjeni objekat nije instanca klase Poslastica!");
		}

		Poslastica p = (Poslastica) ado;

		if (p.getCenaPoKomadu() < 100 || p.getCenaPoKomadu() > 5000) {
			throw new Exception("Cena mora biti izmedju 100din i 5000din!");
		}

		@SuppressWarnings("unchecked")
		ArrayList<Poslastica> poslastice = (ArrayList<Poslastica>) (ArrayList<?>) DBBroker.getInstance().select(ado);

		for (Poslastica poslastica : poslastice) {
			if (!poslastica.getPoslasticaID().equals(p.getPoslasticaID())) {
				if (poslastica.getNaziv().equals(p.getNaziv())) {
					throw new Exception("Ovaj naziv poslastice vec postoji!");
				}
			}
		}

	}

	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		DBBroker.getInstance().update(ado);
	}

}
