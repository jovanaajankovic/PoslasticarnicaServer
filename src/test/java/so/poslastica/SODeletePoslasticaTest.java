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

class SODeletePoslasticaTest {

	private SODeletePoslastica soDelete;
    private Poslastica poslastica;

    @BeforeEach
    public void setUp() throws Exception {
        soDelete = new SODeletePoslastica();

        //nova poslastica
        poslastica = new Poslastica();
        poslastica.setNaziv("Test Poslastica");
        poslastica.setCenaPoKomadu(200);
        poslastica.setOpis("Opis test poslastice");
        poslastica.setTipPoslastice(new TipPoslastice(1L, "Kolac"));
        ArrayList<Sastojak> sastojci = new ArrayList<>();
		sastojci.add(new Sastojak(poslastica, 1, "Cokolada"));
		sastojci.add(new Sastojak(poslastica, 2, "Keks"));
		sastojci.add(new Sastojak(poslastica, 3, "Margarin"));
		poslastica.setSastojci(sastojci);

        //dodavanje u bazu
        SOAddPoslastica soAdd = new SOAddPoslastica();
        soAdd.templateExecute(poslastica);
    }
    
    @AfterEach
	void tearDown() {
		soDelete = null;
		poslastica = null;
	}

    @Test
    @DisplayName("Uspesno brisanje")
    void testTemplateExecuteSuccessful() {
        assertDoesNotThrow(() -> soDelete.templateExecute(poslastica));
    }
    
    @Test
    @DisplayName("Pogresan tip podataka")
    void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class,
				() -> soDelete.templateExecute(new rs.ac.bg.fon.poslasticarnica.Administrator()));

	}
    
    @Test
    public void testValidationValidPoslastica() {
        assertDoesNotThrow(() -> soDelete.templateExecute(poslastica));
    }

    

}
