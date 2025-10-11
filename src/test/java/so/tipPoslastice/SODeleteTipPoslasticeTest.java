package so.tipPoslastice;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.Administrator;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;

class SODeleteTipPoslasticeTest {

	private SODeleteTipPoslastice soDelete;
	private TipPoslastice tip;

	@BeforeEach
	void setUp() throws Exception {
		soDelete = new SODeleteTipPoslastice();
		tip = new TipPoslastice();
	}

	@AfterEach
	void tearDown() {
		soDelete = null;
		tip = null;
	}

	@Test
	@DisplayName("Uspesno brisanje tipa poslastice")
	void testExecuteSuccessful() throws Exception {
		tip.setNaziv("TipZaBrisanje" + System.currentTimeMillis());
		DBBroker.getInstance().insert(tip); // dodavanje testnog tipa poslastice za potrebe testa

		assertDoesNotThrow(() -> soDelete.validate(tip));
		assertDoesNotThrow(() -> soDelete.execute(tip));

		DBBroker.getInstance().delete(tip); // ciscenje baze da se ne bi prenatrapala podacima
	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class, () -> soDelete.validate(new Administrator()));
	}

	@Test
	@DisplayName("Validacija ispravnog tipa")
	void testValidationValidAdministrator() {
		assertDoesNotThrow(() -> soDelete.validate(tip));
	}

}
