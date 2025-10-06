package so.tipPoslastice;

import java.util.ArrayList;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;
import so.AbstractSO;

public class SOGetAllTipPoslastice extends AbstractSO {

	private ArrayList<TipPoslastice> lista;

	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof TipPoslastice)) {
			throw new Exception("Prosledjeni objekat nije instanca klase TipPoslastice!");
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		ArrayList<AbstractDomainObject> tipoviPoslastice = DBBroker.getInstance().select(ado);
		lista = (ArrayList<TipPoslastice>) (ArrayList<?>) tipoviPoslastice;
	}

	public ArrayList<TipPoslastice> getLista() {
		return lista;
	}

}
