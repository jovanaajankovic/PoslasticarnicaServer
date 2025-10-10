package so.tipPoslastice;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import rs.ac.bg.fon.poslasticarnica.TipPoslastice;

class SODeleteTipPoslasticeTest {

	private SODeleteTipPoslastice soDelete;
	private SOAddTipPoslastice soAdd;
	private TipPoslastice tip;

	@BeforeEach
	void setUp() throws Exception {
		soDelete = new SODeleteTipPoslastice();
		soAdd = new SOAddTipPoslastice();
		tip = new TipPoslastice();
	}

	@AfterEach
	void tearDown() {
		soDelete = null;
		soAdd = null;
		tip = null;
	}

	@Test
	@DisplayName("Uspesno brisanje tipa poslastice")
	void testTemplateExecuteSuccessful() throws Exception {
		tip.setNaziv("TipZaBrisanje" + System.currentTimeMillis());
		soAdd.templateExecute(tip);
		assertDoesNotThrow(() -> soDelete.templateExecute(tip));
	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class,
				() -> soDelete.templateExecute(new rs.ac.bg.fon.poslasticarnica.Administrator()));
	}

	@Test
	@DisplayName("Validacija ispravnog tipa")
	void testValidationValidAdministrator() {
		tip.setNaziv("TipZaBrisanje" + System.currentTimeMillis());
		assertDoesNotThrow(() -> soDelete.validate(tip));
	}

}
