package so.tipPoslastice;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import rs.ac.bg.fon.poslasticarnica.TipPoslastice;

class SOUpdateTipPoslasticeTest {

	private SOUpdateTipPoslastice soUpdate;
	private SOAddTipPoslastice soAdd;
	private TipPoslastice tip;

	@BeforeEach
	void setUp() throws Exception {
		soUpdate = new SOUpdateTipPoslastice();
		soAdd = new SOAddTipPoslastice();
		tip = new TipPoslastice();

	}

	@AfterEach
	void tearDown() throws Exception {
		soUpdate = null;
		soAdd = null;
		tip = null;
	}

	@Test
	@DisplayName("Uspesno azuriranje tipa poslastice")
	void testExecuteSuccessful() throws Exception {
		tip.setNaziv("OriginalTip" + System.currentTimeMillis());
		soAdd.templateExecute(tip);
		tip.setNaziv("UpdatedTip");
		assertDoesNotThrow(() -> soUpdate.templateExecute(tip));
	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class,
				() -> soUpdate.templateExecute(new rs.ac.bg.fon.poslasticarnica.Administrator()));
	}

	@Test
	@DisplayName("Naziv vec postoji za drugi tip poslastice")
	void testValidationDuplicateName() throws Exception {
		TipPoslastice prviTip = new TipPoslastice();
		prviTip.setNaziv("PostojeciTip");

		TipPoslastice drugiTip = new TipPoslastice();
		drugiTip.setNaziv(prviTip.getNaziv());

		assertDoesNotThrow(() -> soAdd.templateExecute(prviTip));

		assertThrows(java.lang.Exception.class, () -> soUpdate.templateExecute(drugiTip));
	}

}
