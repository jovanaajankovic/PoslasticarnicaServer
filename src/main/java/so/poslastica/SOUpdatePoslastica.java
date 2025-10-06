package so.poslastica;

import java.util.ArrayList;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;
import rs.ac.bg.fon.poslasticarnica.Poslastica;
import so.AbstractSO;

/**
 * Sistemska operacija za azuriranje postojece poslastice u bazi podataka.
 * <p>
 * Klasa nasledjuje apstraktnu klasu AbstractSO i implementira metode validate()
 * i execute().
 * </p>
 *
 * @author Jovana Jankovic
 */
public class SOUpdatePoslastica extends AbstractSO {

	/**
	 * Validacija objekta pre izvrsenja operacije.
	 * <p>
	 * Proverava:
	 * <ul>
	 * <li>da prosledjni objekat predstavlja instancu klase Poslastica,</li>
	 * <li>da cena poslastice bude izmedju 100 i 5000 dinara,</li>
	 * <li>da naziv poslastice bude jedinstven (osim trenutno azurirane
	 * poslastice).</li>
	 * </ul>
	 * </p>
	 *
	 * @param ado Domen objekat koji se azurira
	 * @throws java.lang.Exception ako objekat nije instanca klase Poslastica, ako
	 *                             je cena neispravna, ili ako naziv vec postoji za
	 *                             drugu poslasticu
	 */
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

	/**
	 * Izvrsava azuriranje poslastice u bazi podataka.
	 *
	 * @param ado Domen objekat koji se azurira
	 * @throws java.lang.Exception ako dodje do greske pri radu sa bazom
	 */
	@Override
	protected void execute(AbstractDomainObject ado) throws Exception {
		DBBroker.getInstance().update(ado);
	}

}
