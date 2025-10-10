package so.tipPoslastice;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import rs.ac.bg.fon.poslasticarnica.TipPoslastice;

class SOAddTipPoslasticeTest {

	private SOAddTipPoslastice soAdd;
	private TipPoslastice tip;

	@BeforeEach
	void setUp() throws Exception {
		soAdd = new SOAddTipPoslastice();

		tip = new TipPoslastice();
		tip.setNaziv("Izmisljeni tip");
	}

	@AfterEach
	void tearDown() {
		soAdd = null;
		tip = null;
	}

	@Test
	@DisplayName("Uspesno dodavanje tipa poslastice")
	void testTemplateExecuteSuccessful() {
		assertDoesNotThrow(() -> soAdd.templateExecute(tip));
	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class,
				() -> soAdd.templateExecute(new rs.ac.bg.fon.poslasticarnica.Administrator()));
	}

	@Test
	@DisplayName("Naziv tipa poslastice vec postoji")
	void testValidationDuplicateName() throws Exception {

		TipPoslastice tp = new TipPoslastice();
		tp.setNaziv("Postojeci Tip");
		soAdd.templateExecute(tp);

		TipPoslastice duplikat = new TipPoslastice();
		duplikat.setNaziv("Postojeci Tip");

		assertThrows(java.lang.Exception.class, () -> soAdd.templateExecute(duplikat));

	}

}
