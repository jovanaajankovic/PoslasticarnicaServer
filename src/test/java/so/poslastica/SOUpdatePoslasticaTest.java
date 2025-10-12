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

class SOUpdatePoslasticaTest {

	private SOUpdatePoslastica soUpdate;
	private Poslastica poslastica;
	private TipPoslastice tip;

	@BeforeEach
	void setUp() throws SQLException {
		soUpdate = new SOUpdatePoslastica();

		tip = new TipPoslastice();
		tip.setNaziv("Torta" + System.currentTimeMillis());
		PreparedStatement psT = DBBroker.getInstance().insert(tip);
		ResultSet keysT = psT.getGeneratedKeys();
		if (keysT.next()) {
			tip.setTipPoslasticeID(keysT.getLong(1));
		}

		poslastica = new Poslastica();
		poslastica.setNaziv("TestUpdatePoslastica" + System.currentTimeMillis());
		poslastica.setCenaPoKomadu(300);
		poslastica.setOpis("Originalni opis");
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
		soUpdate = null;
		poslastica = null;
		tip = null;
	}

	@Test
	@DisplayName("Uspesna izmena poslastice")
	void testExecuteSuccessful() throws SQLException {
		poslastica.setCenaPoKomadu(400);
		poslastica.setOpis("Izmenjen opis");

		assertDoesNotThrow(() -> soUpdate.validate(poslastica));
		assertDoesNotThrow(() -> soUpdate.execute(poslastica));

		// provera da li su izmene upisane u bazu
		Poslastica proba = new Poslastica();
		proba.setPoslasticaID(poslastica.getPoslasticaID());
		@SuppressWarnings("unchecked")
		ArrayList<Poslastica> lista = (ArrayList<Poslastica>) (ArrayList<?>) DBBroker.getInstance().select(proba);

		assertTrue(
				lista.stream()
						.anyMatch(p -> p.getPoslasticaID().equals(poslastica.getPoslasticaID())
								&& p.getOpis().equals("Izmenjen opis") && p.getCenaPoKomadu() == 400),
				"Izmena poslastice nije upisana u bazu!");
	}

	@Test
	@DisplayName("Pogresan tip objekta")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class, () -> soUpdate.validate(new Administrator()));
	}

	@Test
	@DisplayName("Uspesna validacija")
	void testValidateValidType() {
		assertDoesNotThrow(() -> soUpdate.validate(poslastica));
	}

	@Test
	@DisplayName("Naziv poslastice nije jedinstven")
	void testValidationDuplicateNaziv() throws Exception {
		String naziv = "TestNaziv" + System.currentTimeMillis();

		Poslastica p1 = new Poslastica();
		p1.setNaziv(naziv);
		p1.setCenaPoKomadu(700);
		p1.setOpis("Najbolja je hladna");
		p1.setTipPoslastice(new TipPoslastice(1L, "Torta"));
		ArrayList<Sastojak> sastojci = new ArrayList<>();
		sastojci.add(new Sastojak(p1, 1, "Secer"));
		sastojci.add(new Sastojak(p1, 2, "Badem"));
		p1.setSastojci(sastojci);
		DBBroker.getInstance().insert(p1);

		Poslastica p2 = new Poslastica();
		p2.setNaziv("NazivDruge");
		p2.setCenaPoKomadu(300);
		p2.setOpis("Druga poslastica");
		p2.setTipPoslastice(new TipPoslastice(1L, "Torta"));
		ArrayList<Sastojak> sastojci2 = new ArrayList<>();
		sastojci2.add(new Sastojak(p2, 1, "Secer"));
		sastojci2.add(new Sastojak(p2, 2, "Orah"));
		p2.setSastojci(sastojci2);
		DBBroker.getInstance().insert(p2);

		p2.setNaziv(p1.getNaziv()); // postavljanje naziva da bude kao za prvu poslasticu

		assertThrows(java.lang.Exception.class, () -> soUpdate.validate(p2));

		DBBroker.getInstance().delete(p1);
		DBBroker.getInstance().delete(p2);
	}

	@Test
	@DisplayName("Cena je preniska")
	void testValidateCenaPreniska() {
		poslastica.setCenaPoKomadu(50);
		assertThrows(java.lang.Exception.class, () -> soUpdate.validate(poslastica));
	}

	@Test
	@DisplayName("Cena je previsoka")
	void testValidateCenaPrevisoka() {
		poslastica.setCenaPoKomadu(6000);
		assertThrows(java.lang.Exception.class, () -> soUpdate.validate(poslastica));
	}
}