package so.poslastica;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.Administrator;
import rs.ac.bg.fon.poslasticarnica.Poslastica;
import rs.ac.bg.fon.poslasticarnica.Sastojak;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;

class SOGetAllPoslasticaTest {

	private SOGetAllPoslastica soGetAll;
	private TipPoslastice tip;
	private Poslastica poslastica;

	@BeforeEach
	void setUp() throws Exception {
		soGetAll = new SOGetAllPoslastica();
		tip = new TipPoslastice(1L, "Torta");

		poslastica = new Poslastica();
		poslastica.setNaziv("TestPoslastica" + System.currentTimeMillis());
		poslastica.setCenaPoKomadu(300);
		poslastica.setOpis("Opis poslastice");
		poslastica.setTipPoslastice(tip);

		ArrayList<Sastojak> sastojci = new ArrayList<>();
		Sastojak s1 = new Sastojak();
		s1.setNaziv("S1");
		Sastojak s2 = new Sastojak();
		s2.setNaziv("S2");
		sastojci.add(s1);
		sastojci.add(s2);
		poslastica.setSastojci(sastojci);
	}

	@AfterEach
	void tearDown() {
		tip = null;
		poslastica = null;
		soGetAll = null;
	}

	@Test
	@DisplayName("Uspesno vracanje svih poslastica iz baze")
	void testExecuteSuccessful() throws SQLException {
		DBBroker.getInstance().insert(poslastica); // dodavanje testne poslastice u bazu
		assertDoesNotThrow(() -> soGetAll.validate(poslastica));
		assertDoesNotThrow(() -> soGetAll.execute(poslastica));

		ArrayList<Poslastica> lista = soGetAll.getLista();
		assertNotNull(lista);
		assertTrue(lista.stream().anyMatch(p -> p.getNaziv().equals(poslastica.getNaziv()))); // u listi
		// trazimo
		// poslasticu
		// koju smo
		// dodali po
		// nazovu

		for (Poslastica p : lista) {
			assertNotNull(p.getSastojci(), "Lista sastojaka ne sme biti null");
		}

		DBBroker.getInstance().delete(poslastica); // ciscenje baze da se ne bi bila prenatrpala podacima

	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class, () -> soGetAll.validate(new Administrator()));

	}

	@Test
	@DisplayName("Validacija ispravnog objekta")
	void testValidationValidObject() {
		assertDoesNotThrow(() -> soGetAll.validate(poslastica));
	}

}
