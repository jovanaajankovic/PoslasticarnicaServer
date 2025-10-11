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

class SOGetAllTipPoslasticeTest {

	private SOGetAllTipPoslastice soGetAll;
	private TipPoslastice tip;

	@BeforeEach
	void setUp() throws Exception {
		soGetAll = new SOGetAllTipPoslastice();
		tip = new TipPoslastice();
	}

	@AfterEach
	void tearDown() throws Exception {
		soGetAll = null;
		tip = null;
	}

	@Test
	@DisplayName("Uspesno vracanje svih tipova poslastice iz baze")
	void testExecuteSuccessful() throws SQLException {
		tip.setNaziv("TipZaVracanje");
		DBBroker.getInstance().insert(tip); // dodavanje testnog tipa poslastice u bazu

		assertDoesNotThrow(() -> soGetAll.validate(tip));
		assertDoesNotThrow(() -> soGetAll.execute(tip));

		ArrayList<TipPoslastice> lista = soGetAll.getLista();
		assertNotNull(lista); // provera da je lista inicijalizovana
		assertTrue(lista.stream().anyMatch(tp -> tp.getNaziv().equals(tip.getNaziv()))); // u listi
																							// trazimo
																							// tip poslastice
																							// koji smo
																							// dodali po
																							// nazivu

		DBBroker.getInstance().delete(tip); // ciscenje baze da se ne bi bila prenatrpala podacima
	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class, () -> soGetAll.validate(new Administrator()));
	}

	@Test
	@DisplayName("Validacija ispravnog objekta")
	void testValidationValidObject() {
		tip.setNaziv("TipTest");

		assertDoesNotThrow(() -> soGetAll.validate(tip));
	}
}
