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
import rs.ac.bg.fon.poslasticarnica.StavkaRacuna;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;

class SOAddRacunTest {

	private SOAddRacun soAdd;
	private Racun racun;
	private Administrator administrator;
	private Poslastica poslastica;

	@BeforeEach
	void setUp() throws Exception {
		soAdd = new SOAddRacun();

		administrator = new Administrator(1L, "Jovana", "Jankovic", "jovana123", "jovana123");

		poslastica = new Poslastica();
		poslastica.setPoslasticaID(1L);
		poslastica.setNaziv("Testna poslastica");
		poslastica.setCenaPoKomadu(200);
		poslastica.setOpis("Opis testne poslastice");
		poslastica.setTipPoslastice(new TipPoslastice(1L, "Torta"));

		racun = new Racun();
		racun.setAdministrator(administrator);
		racun.setDatumVreme(new Date());
		racun.setCena(500);

		ArrayList<StavkaRacuna> stavke = new ArrayList<>();
		stavke.add(new StavkaRacuna(racun, 1, 2, 400, poslastica));
		racun.setStavkeRacuna(stavke);
	}

	@AfterEach
	void tearDown() {
		soAdd = null;
		poslastica = null;
		racun = null;
		administrator = null;
	}

	@Test
	@DisplayName("Uspesno dodavanje racuna")
	void testTemplateExecuteSuccessful() {
		assertDoesNotThrow(() -> soAdd.templateExecute(racun));
		assertNotNull(racun.getRacunID(), "Racun ID mora biti postavljen nakon insert-a");
	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidObject() {
		assertThrows(java.lang.Exception.class,
				() -> soAdd.templateExecute(new rs.ac.bg.fon.poslasticarnica.Administrator()));
	}

	@Test
	@DisplayName("Racun bez stavki racuna")
	void testValidationNoStavke() {
		Racun racunBezStavki = new Racun() {

			private static final long serialVersionUID = 1L;

			// setter za Racun zahteva da racun ima bar jednu stavku, tako da cemo da
			// uradimo override te metode radi prolaska ovog testa
			@Override
			public ArrayList<StavkaRacuna> getStavkeRacuna() {
				return new ArrayList<>();
			}
		};
		racunBezStavki.setAdministrator(administrator);
		racunBezStavki.setDatumVreme(new Date());
		racunBezStavki.setCena(500);
		assertThrows(java.lang.Exception.class, () -> soAdd.validate(racunBezStavki));
	}

}
