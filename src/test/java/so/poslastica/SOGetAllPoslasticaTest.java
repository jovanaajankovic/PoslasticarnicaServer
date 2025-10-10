package so.poslastica;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import rs.ac.bg.fon.poslasticarnica.Poslastica;
import rs.ac.bg.fon.poslasticarnica.Sastojak;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;

class SOGetAllPoslasticaTest {

	private SOGetAllPoslastica soGetAll;
	private Poslastica poslastica;

	@BeforeEach
	void setUp() throws Exception {
		soGetAll = new SOGetAllPoslastica();

		//kreiranje test poslastice
		poslastica = new Poslastica();
		poslastica.setNaziv("Test Poslastica" + System.currentTimeMillis());
		poslastica.setCenaPoKomadu(250);
		poslastica.setOpis("Opis test poslastice");
		poslastica.setTipPoslastice(new TipPoslastice(1L, "Kolac"));

		ArrayList<Sastojak> sastojci = new ArrayList<>();
		sastojci.add(new Sastojak(poslastica, 1, "Cokolada"));
		sastojci.add(new Sastojak(poslastica, 2, "Keks"));
		poslastica.setSastojci(sastojci);

		// dodavanje poslastice u bazu
		so.poslastica.SOAddPoslastica soAdd = new so.poslastica.SOAddPoslastica();
		assertDoesNotThrow(() -> soAdd.templateExecute(poslastica));
	}
	
	@AfterEach
	void tearDown() {
		soGetAll = null;
		poslastica = null;
	}

	@Test
	@DisplayName("Uspesno vracanje svih poslastica iz baze")
	void testTemplateExecuteSuccessful() {
		assertDoesNotThrow(() -> soGetAll.templateExecute(new Poslastica()));
	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class,
				() -> soGetAll.templateExecute(new rs.ac.bg.fon.poslasticarnica.Administrator()));

	}
	
	@Test
	@DisplayName("Validacija ispravnog objekta")
	void testValidationValidObject() {
		assertDoesNotThrow(() -> soGetAll.validate(poslastica));
	}



}
