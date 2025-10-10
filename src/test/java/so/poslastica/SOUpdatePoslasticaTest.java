package so.poslastica;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import rs.ac.bg.fon.poslasticarnica.Administrator;
import rs.ac.bg.fon.poslasticarnica.Poslastica;
import rs.ac.bg.fon.poslasticarnica.Sastojak;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;

class SOUpdatePoslasticaTest {

	private SOUpdatePoslastica soUpdate;
	private SOAddPoslastica soAdd;
    private Poslastica poslastica;

    @BeforeEach
    void setUp() {
        soUpdate = new SOUpdatePoslastica();
        soAdd = new SOAddPoslastica();

        //testna poslastica
        poslastica = new Poslastica();
        poslastica.setNaziv("Test Poslastica " + System.currentTimeMillis());
        poslastica.setCenaPoKomadu(250);
        poslastica.setOpis("Opis test poslastice");
        poslastica.setTipPoslastice(new TipPoslastice(1L, "Kolac"));

        ArrayList<Sastojak> sastojci = new ArrayList<>();
        sastojci.add(new Sastojak(poslastica, 1, "Cokolada"));
        sastojci.add(new Sastojak(poslastica, 2, "Keks"));
        poslastica.setSastojci(sastojci);

        //dodavanje poslastice u bazu
        assertDoesNotThrow(() -> soAdd.templateExecute(poslastica));
    }

    @AfterEach
    void tearDown() {
        soUpdate = null;
        soAdd = null;
        poslastica = null;
    }

    @Test
    @DisplayName("Uspesan update poslastice")
    void testTemplateExecuteSuccessful() {
        poslastica.setOpis("Promenjen opis");
        assertDoesNotThrow(() -> soUpdate.templateExecute(poslastica));
    }

    @Test
    @DisplayName("Pogresan tip objekta")
    void testValidationInvalidType() {
        assertThrows(Exception.class, 
            () -> soUpdate.templateExecute(new Administrator()));
    }

    @Test
    @DisplayName("Duplikat naziva poslastice")
    void testValidationDuplicateName() throws Exception {
    	Poslastica p1 = new Poslastica();
    	p1.setNaziv("Cokomoko torta");
    	p1.setCenaPoKomadu(700);
    	p1.setOpis("Najbolja je hladna");
    	p1.setTipPoslastice(new TipPoslastice(1L, "Torta"));
    	ArrayList<Sastojak> sastojci = new ArrayList<>();
        sastojci.add(new Sastojak(p1, 1, "Secer"));
        sastojci.add(new Sastojak(p1, 2, "Badem"));
        p1.setSastojci(sastojci);
       
        Poslastica druga = new Poslastica();
        druga.setNaziv(p1.getNaziv());
        druga.setCenaPoKomadu(300);
        druga.setOpis("Druga poslastica");
        druga.setTipPoslastice(new TipPoslastice(1L, "Torta"));
        ArrayList<Sastojak> sastojci2 = new ArrayList<>();
        sastojci2.add(new Sastojak(druga, 1, "Secer"));
        sastojci2.add(new Sastojak(druga, 2, "Orah"));
        druga.setSastojci(sastojci2);

        assertDoesNotThrow(() -> soAdd.templateExecute(p1));

        assertThrows(java.lang.Exception.class, () -> soUpdate.templateExecute(druga));
    }
}