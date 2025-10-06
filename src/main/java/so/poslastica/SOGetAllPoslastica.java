package so.poslastica;

import java.util.ArrayList;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Poslastica;
import rs.ac.bg.fon.poslasticarnica.Sastojak;
import so.AbstractSO;

public class SOGetAllPoslastica extends AbstractSO {

	private ArrayList<Poslastica> lista;

	@Override
	protected void validate(AbstractDomainObject ado) throws Exception {
		if (!(ado instanceof Poslastica)) {
			throw new Exception("Prosledjeni objekat nije instanca klase Poslastica!");
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {

		ArrayList<AbstractDomainObject> poslastice = DBBroker.getInstance().select(ado);
		lista = (ArrayList<Poslastica>) (ArrayList<?>) poslastice;

		// poslastica ima slab objekat sastojak, tako da sada moram da vratim i sastojke
		// za vracene poslastice
		for (Poslastica poslastica : lista) {
			Sastojak sastojak = new Sastojak();
			sastojak.setPoslastica(poslastica); // for each ce da prodje kroz listu poslastica i da setuje na trenutno
												// na koju je dosao

			ArrayList<Sastojak> sastojci = (ArrayList<Sastojak>) (ArrayList<?>) DBBroker.getInstance().select(sastojak); // vraca
																															// sastojke
																															// za
																															// tu
																															// poslasticu
																															// koja
																															// je
																															// trenutna
			// u klasi Sastojak je prosledjen uslov za select koji ce DBB da iskoristi

			poslastica.setSastojci(sastojci); // trenutna poslastica dobija sastojke vracene selectom
		}

	}

	public ArrayList<Poslastica> getLista() {
		return lista;
	}

}
