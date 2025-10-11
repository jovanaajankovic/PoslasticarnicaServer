package so.tipPoslastice;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.Administrator;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;

class SOUpdateTipPoslasticeTest {

	private SOUpdateTipPoslastice soUpdate;
	private TipPoslastice tip;

	@BeforeEach
	void setUp() throws Exception {
		soUpdate = new SOUpdateTipPoslastice();
		tip = new TipPoslastice();

	}

	@AfterEach
	void tearDown() throws Exception {
		soUpdate = null;
		tip = null;
	}

	@Test
	@DisplayName("Uspesno azuriranje tipa poslastice")
	void testExecuteSuccessful() throws Exception {
		tip.setNaziv("Naziv1" + System.currentTimeMillis());

		DBBroker.getInstance().insert(tip); // dodavanje testnog tipa poslastice u bazu

		@SuppressWarnings("unchecked")
		ArrayList<TipPoslastice> tipovi = (ArrayList<TipPoslastice>) (ArrayList<?>) DBBroker.getInstance().select(tip); // izvlacimo
																														// iz
																														// baze
		TipPoslastice ubacen = tipovi.stream().filter(tp -> tp.getNaziv().equals(tip.getNaziv())).findFirst()
				.orElseThrow(() -> new RuntimeException("Tip poslastice nije pronadjen nakon inserta!"));

		String noviNaziv = "noviNaziv" + System.currentTimeMillis();
		ubacen.setNaziv(noviNaziv);

		assertDoesNotThrow(() -> soUpdate.validate(ubacen));
		assertDoesNotThrow(() -> soUpdate.execute(ubacen));

		@SuppressWarnings("unchecked")
		ArrayList<TipPoslastice> lista = (ArrayList<TipPoslastice>) (ArrayList<?>) DBBroker.getInstance()
				.select(new TipPoslastice());
		assertTrue(
				lista.stream()
						.anyMatch(tp -> tp.getTipPoslasticeID().equals(ubacen.getTipPoslasticeID())
								&& tp.getNaziv().equals(noviNaziv)),
				"Tip poslastice nije azuriran sa novim nazivom u bazi!");

		DBBroker.getInstance().delete(tip); // ciscenje baze da se ne bi prenatrpala podacima
	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class, () -> soUpdate.validate(new Administrator()));
	}

	@Test
	@DisplayName("Naziv vec postoji za drugi tip poslastice")
	void testValidationDuplicateNaziv() throws Exception {
		String naziv = "testNaziv" + System.currentTimeMillis();

		TipPoslastice prviTip = new TipPoslastice();
		prviTip.setNaziv(naziv);
		DBBroker.getInstance().insert(prviTip);

		TipPoslastice drugiTip = new TipPoslastice();
		drugiTip.setNaziv("drugiNaziv" + System.currentTimeMillis());
		DBBroker.getInstance().insert(drugiTip);

		drugiTip.setNaziv(prviTip.getNaziv()); // postavljanje naziva da bude kao za prvi tip poslastice

		assertThrows(java.lang.Exception.class, () -> soUpdate.validate(drugiTip));

		DBBroker.getInstance().delete(prviTip);
		DBBroker.getInstance().delete(drugiTip);
	}

}
