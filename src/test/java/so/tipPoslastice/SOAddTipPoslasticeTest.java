package so.tipPoslastice;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.Administrator;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;

class SOAddTipPoslasticeTest {

	private SOAddTipPoslastice soAdd;
	private TipPoslastice tip;

	@BeforeEach
	void setUp() throws Exception {
		soAdd = new SOAddTipPoslastice();
		tip = new TipPoslastice();

	}

	@AfterEach
	void tearDown() {
		soAdd = null;
		tip = null;
	}

	@Test
	@DisplayName("Uspesno dodavanje tipa poslastice u bazu")
	void testExecuteSuccessful() throws SQLException {
		tip.setNaziv("TestTip");

		assertDoesNotThrow(() -> soAdd.validate(tip)); // prvo validate da ne bi bilo duplikata
		assertDoesNotThrow(() -> soAdd.execute(tip)); // sada execute

		@SuppressWarnings("unchecked")
		ArrayList<TipPoslastice> tipovi = (ArrayList<TipPoslastice>) (ArrayList<?>) DBBroker.getInstance().select(tip);
		assertTrue(tipovi.stream().anyMatch(tp -> tp.getNaziv().equals(tip.getNaziv()))); // provera
																							// da li
																							// je
																							// stvarno
																							// dodat

		DBBroker.getInstance().delete(tip); // ciscenje baze da se ne bi prenatrpala podacima
	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class, () -> soAdd.validate(new Administrator()));
	}

	@Test
	@DisplayName("Naziv nije jedinstven u bazi")
	void testValidationDuplicateNaziv() throws Exception {
		String naziv = "naziv" + System.currentTimeMillis();

		TipPoslastice prvi = new TipPoslastice();
		prvi.setNaziv(naziv);
		DBBroker.getInstance().insert(prvi); // dodavanje prvog tipa u bazu

		TipPoslastice drugi = new TipPoslastice();
		drugi.setNaziv(naziv);

		assertThrows(java.lang.Exception.class, () -> soAdd.validate(drugi)); // provera naziva u bazi

		DBBroker.getInstance().delete(prvi);
	}

	@Test
	@DisplayName("Naziv je jedinstven u bazi")
	void testValidationUniqueNaziv() {
		tip.setNaziv("TestNaziv" + System.currentTimeMillis());

		assertDoesNotThrow(() -> soAdd.validate(tip));
	}

}
