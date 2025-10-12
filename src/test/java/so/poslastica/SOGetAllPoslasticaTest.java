package so.poslastica;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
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
	private Poslastica poslastica;
	private TipPoslastice tip;
	private ArrayList<Sastojak> sastojci;

	@BeforeEach
	void setUp() throws Exception {
		soGetAll = new SOGetAllPoslastica();

		tip = new TipPoslastice();
		tip.setNaziv("TestGetAllTip" + System.currentTimeMillis());
		PreparedStatement psT = DBBroker.getInstance().insert(tip);
		ResultSet keysT = psT.getGeneratedKeys();
		if (keysT.next()) {
			tip.setTipPoslasticeID(keysT.getLong(1));
		}

		poslastica = new Poslastica();
		poslastica.setNaziv("TestPoslastica" + System.currentTimeMillis());
		poslastica.setCenaPoKomadu(300);
		poslastica.setOpis("Opis test poslastice");
		poslastica.setTipPoslastice(tip);

		sastojci = new ArrayList<>();
		Sastojak s1 = new Sastojak();
		s1.setNaziv("Secer" + System.currentTimeMillis());
		s1.setRb(1);
		s1.setPoslastica(poslastica);
		sastojci.add(s1);

		Sastojak s2 = new Sastojak();
		s2.setNaziv("Brasno" + System.currentTimeMillis());
		s2.setRb(2);
		s2.setPoslastica(poslastica);
		sastojci.add(s2);

		poslastica.setSastojci(sastojci);

		PreparedStatement psP = DBBroker.getInstance().insert(poslastica);
		ResultSet keysP = psP.getGeneratedKeys();
		if (keysP.next()) {
			poslastica.setPoslasticaID(keysP.getLong(1));
		}

		DBBroker.getInstance().insert(s1);
		DBBroker.getInstance().insert(s2);

	}

	@AfterEach
	void tearDown() throws SQLException {
		tip = null;
		poslastica = null;
		soGetAll = null;
		sastojci = null;
	}

	@Test
	@DisplayName("Uspesno vracanje svih poslastica iz baze")
	void testExecuteSuccessful() throws SQLException {
		assertDoesNotThrow(() -> soGetAll.validate(poslastica));
		assertDoesNotThrow(() -> soGetAll.execute(poslastica));

		ArrayList<Poslastica> lista = soGetAll.getLista();
		assertNotNull(lista, "Lista poslastica ne sme biti null");
		Poslastica ucitanaTestPoslastica = lista.stream()
				.filter(p -> p.getPoslasticaID().equals(poslastica.getPoslasticaID())).findFirst().orElse(null);
		assertNotNull(ucitanaTestPoslastica, "Test poslastica koju smo ubacili mora biti pronadjena.");
		assertNotNull(ucitanaTestPoslastica.getSastojci(), "Lista sastojaka za test poslasticu ne sme biti null.");

		assertEquals(2, ucitanaTestPoslastica.getSastojci().size(), "Test poslastica treba da ima 2 sastojka.");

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
