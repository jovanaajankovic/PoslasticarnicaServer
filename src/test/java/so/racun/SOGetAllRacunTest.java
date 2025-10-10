package so.racun;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Date;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import rs.ac.bg.fon.poslasticarnica.Administrator;
import rs.ac.bg.fon.poslasticarnica.Poslastica;
import rs.ac.bg.fon.poslasticarnica.Racun;
import rs.ac.bg.fon.poslasticarnica.Sastojak;
import rs.ac.bg.fon.poslasticarnica.StavkaRacuna;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;

class SOGetAllRacunTest {

	private SOGetAllRacun soGetAll;
	private Racun racun;
	private Poslastica poslastica;
	private Administrator administrator;

	@BeforeEach
	void setUp() throws Exception {
		soGetAll = new SOGetAllRacun();

		administrator = new Administrator(1L, "Jovana", "Jankovic", "jovana123", "jovana123");

		poslastica = new Poslastica(1L, "Rafaelo", 200, "Opis", new TipPoslastice(1L, "Kolac"),
				new ArrayList<Sastojak>());

		racun = new Racun();
		racun.setDatumVreme(new Date());
		racun.setCena(400);
		racun.setAdministrator(administrator);

		StavkaRacuna stavka = new StavkaRacuna(racun, 1, 2, 400, poslastica);
		ArrayList<StavkaRacuna> stavke = new ArrayList<>();
		stavke.add(stavka);
		racun.setStavkeRacuna(stavke);

		SOAddRacun soAdd = new SOAddRacun();
		soAdd.templateExecute(racun);
	}

	@AfterEach
	void tearDown() {
		soGetAll = null;
		poslastica = null;
		racun = null;
		poslastica = null;
	}

	@Test
	@DisplayName("Validacija ispravnog objekta")
	void testValidationValidObject() {
		assertDoesNotThrow(() -> soGetAll.validate(racun));
	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class,
				() -> soGetAll.templateExecute(new rs.ac.bg.fon.poslasticarnica.Administrator()));

	}

	@Test
	@DisplayName("Uspesno vracanje svih racuna iz baze")
	void testExecuteSuccessful() {

		assertDoesNotThrow(() -> soGetAll.templateExecute(new Racun()));
		ArrayList<Racun> lista = soGetAll.getLista();
		assertNotNull(lista, "Lista racuna ne sme biti null");
		assertTrue(lista.size() > 0, "Lista racuna ne sme biti prazna");

		// Proveravamo da svi racuni imaju stavke i administratora
		for (Racun r : lista) {
			assertNotNull(r.getStavkeRacuna(), "Lista stavki racuna ne sme biti null");
			assertTrue(r.getStavkeRacuna().size() > 0, "Racun mora imati bar jednu stavku");
			assertNotNull(r.getAdministrator(), "Racun mora imati administratora");
		}

	}

}
