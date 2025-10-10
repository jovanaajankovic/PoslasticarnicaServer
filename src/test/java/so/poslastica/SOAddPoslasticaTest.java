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

class SOAddPoslasticaTest {

	private SOAddPoslastica so;
	private Poslastica poslastica;
	private TipPoslastice tip;

	@BeforeEach
	void setUp() {
		so = new SOAddPoslastica();
		tip = new TipPoslastice(1L, "Torta");
		poslastica = new Poslastica();
	}

	@AfterEach
	void tearDown() {
		so = null;
		poslastica = null;
		tip = null;
	}

	@Test
	@DisplayName("Uspesno dodavanje poslastice")
	void testTemplateExecuteSuccessful() {
		poslastica.setNaziv("Cokoladna torta");
		poslastica.setCenaPoKomadu(3000.0);
		poslastica.setOpis("Cokoladni raj.");
		poslastica.setTipPoslastice(tip);

		ArrayList<Sastojak> sastojci = new ArrayList<>();
		sastojci.add(new Sastojak(poslastica, 1, "Cokolada"));
		sastojci.add(new Sastojak(poslastica, 2, "Keks"));
		sastojci.add(new Sastojak(poslastica, 3, "Margarin"));
		poslastica.setSastojci(sastojci);

		assertDoesNotThrow(() -> so.templateExecute(poslastica));
		assertNotNull(poslastica.getPoslasticaID(), "Poslastica ID mora biti postavljen nakon insert-a");
	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidObject() {
		assertThrows(java.lang.Exception.class,
				() -> so.templateExecute(new rs.ac.bg.fon.poslasticarnica.Administrator()));
	}

	@Test
	@DisplayName("Cena manja od 100")
	void testValidationInvalidCena100() {
		poslastica.setNaziv("Mini torta");
		poslastica.setCenaPoKomadu(50); // manje od 100
		poslastica.setOpis("Mala torta");
		poslastica.setTipPoslastice(tip);
		poslastica.setSastojci(new ArrayList<Sastojak>() {

			private static final long serialVersionUID = 1L;

			{
				add(new Sastojak(poslastica, 19, "Secer"));
				add(new Sastojak(poslastica, 20, "Mleko"));
			}
		});

		assertThrows(java.lang.Exception.class, () -> so.templateExecute(poslastica));

	}

	@Test
	@DisplayName("Cena veca od 5000")
	void testValidationInvalidCena5000() {
		poslastica.setNaziv("Grande torta");
		poslastica.setCenaPoKomadu(5500); // vece od 5000
		poslastica.setOpis("Velika torta");
		poslastica.setTipPoslastice(tip);
		poslastica.setSastojci(new ArrayList<Sastojak>() {

			private static final long serialVersionUID = 1L;

			{
				add(new Sastojak(poslastica, 22, "Brasno"));
				add(new Sastojak(poslastica, 23, "Jaja"));
			}
		});

		assertThrows(java.lang.Exception.class, () -> so.templateExecute(poslastica));

	}

	@Test
	@DisplayName("Nedovoljan broj sastojaka")
	void testValidationInsufficientSastojci() {
		poslastica.setNaziv("Mini torta");
		poslastica.setCenaPoKomadu(200);
		poslastica.setOpis("Mala torta");
		poslastica.setTipPoslastice(tip);

		ArrayList<Sastojak> sastojci = new ArrayList<>();
		sastojci.add(new Sastojak(poslastica, 50, "Secer"));
		poslastica.setSastojci(sastojci); // samo jedan sastojak

		assertThrows(java.lang.Exception.class, () -> so.templateExecute(poslastica));
	}

	@Test
	@DisplayName("Naziv nije jedinstven")
	void testValidationDuplicateNaziv() {
		poslastica.setNaziv("Reforma");
		poslastica.setCenaPoKomadu(500);
		poslastica.setOpis("Nova torta");
		poslastica.setTipPoslastice(tip);
		ArrayList<Sastojak> sastojci = new ArrayList<>();
		sastojci.add(new Sastojak(poslastica, 1, "Cokolada"));
		sastojci.add(new Sastojak(poslastica, 2, "Keks"));
		sastojci.add(new Sastojak(poslastica, 3, "Margarin"));
		poslastica.setSastojci(sastojci);

		assertThrows(java.lang.Exception.class, () -> so.templateExecute(poslastica));
	}

}
