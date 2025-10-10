package so.tipPoslastice;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import rs.ac.bg.fon.poslasticarnica.TipPoslastice;

class SOGetAllTipPoslasticeTest {

	private SOGetAllTipPoslastice soGetAll;
	private SOAddTipPoslastice soAdd;
	private TipPoslastice tip;

	@BeforeEach
	void setUp() throws Exception {
		soGetAll = new SOGetAllTipPoslastice();
		soAdd = new SOAddTipPoslastice();
		tip = new TipPoslastice();
	}

	@AfterEach
	void tearDown() throws Exception {
		soGetAll = null;
		soAdd = null;
		tip = null;
	}

	@Test
	@DisplayName("Uspesno vracanje svih tipova poslastice iz baze")
	void testExecuteSuccessful() {
		tip.setNaziv("TipZaVracanje");
		assertDoesNotThrow(() -> soAdd.templateExecute(tip));

		assertDoesNotThrow(() -> soGetAll.templateExecute(new TipPoslastice()));
	}

	@Test
	@DisplayName("Pogresan tip objekta za getAll")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class,
				() -> soGetAll.templateExecute(new rs.ac.bg.fon.poslasticarnica.Administrator()));
	}

	@Test
	@DisplayName("Validacija ispravnog objekta")
	void testValidationValidObject() {
		tip.setNaziv("TipX");

		assertDoesNotThrow(() -> soGetAll.validate(tip));
	}
}
