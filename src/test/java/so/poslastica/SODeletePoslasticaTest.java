package so.poslastica;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.Administrator;
import rs.ac.bg.fon.poslasticarnica.Poslastica;
import rs.ac.bg.fon.poslasticarnica.Sastojak;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;

class SODeletePoslasticaTest {

	private SODeletePoslastica soDelete;
	private Poslastica poslastica;
	private TipPoslastice tip;

	@BeforeEach
	public void setUp() throws Exception {
		soDelete = new SODeletePoslastica();

		tip = new TipPoslastice();
		tip.setNaziv("Torta" + System.currentTimeMillis());
		PreparedStatement psTip = DBBroker.getInstance().insert(tip);
		ResultSet rsTip = psTip.getGeneratedKeys();
		if (rsTip.next()) {
			tip.setTipPoslasticeID(rsTip.getLong(1));
		}

		poslastica = new Poslastica();
		poslastica.setNaziv("TestDeletePoslastica" + System.currentTimeMillis());
		poslastica.setCenaPoKomadu(200);
		poslastica.setOpis("Test opis");
		poslastica.setTipPoslastice(tip);

		// bar 2 sastojka
		ArrayList<Sastojak> sastojci = new ArrayList<>();
		Sastojak s1 = new Sastojak();
		s1.setNaziv("S1" + System.currentTimeMillis());
		s1.setRb(1);
		Sastojak s2 = new Sastojak();
		s2.setNaziv("S2" + System.currentTimeMillis());
		s2.setRb(2);
		sastojci.add(s1);
		sastojci.add(s2);
		poslastica.setSastojci(sastojci);

		// ubacivanje poslastice u bazu
		PreparedStatement ps = DBBroker.getInstance().insert(poslastica);
		ResultSet keys = ps.getGeneratedKeys();
		if (keys.next()) {
			poslastica.setPoslasticaID(keys.getLong(1));
		}
	}

	@AfterEach
	void tearDown() {
		soDelete = null;
		poslastica = null;
		tip = null;
	}

	@Test
	@DisplayName("Uspesno brisanje poslastice")
	void testExecuteSuccessful() throws SQLException {
		assertDoesNotThrow(() -> soDelete.validate(poslastica));
		assertDoesNotThrow(() -> soDelete.execute(poslastica));

		// provera da li je obrisana iz baze
		Poslastica proba = new Poslastica();
		proba.setPoslasticaID(poslastica.getPoslasticaID());
		@SuppressWarnings("unchecked")
		ArrayList<Poslastica> lista = (ArrayList<Poslastica>) (ArrayList<?>) DBBroker.getInstance().select(proba);

		assertFalse(lista.stream().anyMatch(p -> p.getPoslasticaID().equals(poslastica.getPoslasticaID())),
				"Poslastica ne bi smela da postoji u bazi nakon brisanja!");
	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class, () -> soDelete.validate(new Administrator()));

	}

	@Test
	public void testValidationValid() {
		assertDoesNotThrow(() -> soDelete.validate(poslastica));
	}

}
