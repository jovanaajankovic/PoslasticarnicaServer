package so.racun;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import db.DBBroker;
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
	private TipPoslastice tip;

	@BeforeEach
	void setUp() throws Exception {
		soGetAll = new SOGetAllRacun();

		tip = new TipPoslastice();
		PreparedStatement psT = DBBroker.getInstance().insert(tip);
		ResultSet keysT = psT.getGeneratedKeys();
		if (keysT.next()) {
			tip.setTipPoslasticeID(keysT.getLong(1));
		}

		poslastica = new Poslastica();
		poslastica.setNaziv("TestPoslasticaa" + System.currentTimeMillis());
		poslastica.setCenaPoKomadu(300);
		poslastica.setOpis("Opis test poslastice");
		poslastica.setTipPoslastice(tip);

		ArrayList<Sastojak> sastojci = new ArrayList<>();
		Sastojak s1 = new Sastojak();
		s1.setRb(1);
		s1.setNaziv("Secer" + System.currentTimeMillis());
		s1.setPoslastica(poslastica);
		Sastojak s2 = new Sastojak();
		s2.setRb(2);
		s2.setNaziv("Brasno" + System.currentTimeMillis());
		s2.setPoslastica(poslastica);
		sastojci.add(s1);
		sastojci.add(s2);
		poslastica.setSastojci(sastojci);

		PreparedStatement psP = DBBroker.getInstance().insert(poslastica);
		ResultSet keysP = psP.getGeneratedKeys();
		if (keysP.next()) {
			poslastica.setPoslasticaID(keysP.getLong(1));
		}

		DBBroker.getInstance().insert(s1);
		DBBroker.getInstance().insert(s2);

		administrator = new Administrator();
		administrator.setIme("AdminGetAll" + System.currentTimeMillis());
		administrator.setPrezime("Test");
		administrator.setUsername("user" + System.currentTimeMillis());
		administrator.setPassword("test123");
		PreparedStatement psA = DBBroker.getInstance().insert(administrator);
		ResultSet keysA = psA.getGeneratedKeys();
		if (keysA.next()) {
			administrator.setAdministratorID(keysA.getLong(1));
		}

		racun = new Racun();
		racun.setDatumVreme(new Date());
		racun.setCena(600);
		racun.setAdministrator(administrator);

		PreparedStatement psR = DBBroker.getInstance().insert(racun);
		ResultSet keysR = psR.getGeneratedKeys();
		if (keysR.next()) {
			racun.setRacunID(keysR.getLong(1));
		}

		StavkaRacuna stavka = new StavkaRacuna();
		stavka.setRb(1);
		stavka.setPoslastica(poslastica);
		stavka.setKolicina(2);
		stavka.setCena(300);
		stavka.setRacun(racun);

		DBBroker.getInstance().insert(stavka);

		ArrayList<StavkaRacuna> stavke = new ArrayList<>();
		stavke.add(stavka);
		racun.setStavkeRacuna(stavke);
	}

	@AfterEach
	void tearDown() {
		soGetAll = null;
		racun = null;
		poslastica = null;
		tip = null;
		administrator = null;
	}

	@Test
	@DisplayName("Uspesno vracanje svih racuna iz baze")
	void testExecuteSuccessful() throws Exception {
		assertDoesNotThrow(() -> soGetAll.validate(racun));
		assertDoesNotThrow(() -> soGetAll.execute(racun));

		ArrayList<Racun> lista = soGetAll.getLista();
		assertNotNull(lista, "Lista racuna ne sme biti null");
		assertTrue(lista.size() > 0, "Ocekivano je da postoji bar jedan racun u bazi");

		// provera da svaki racun ima bar jednu stavku
		boolean sviImajuStavke = lista.stream()
				.allMatch(r -> r.getStavkeRacuna() != null && !r.getStavkeRacuna().isEmpty());
		assertTrue(sviImajuStavke, "Svi racuni moraju imati bar jednu stavku");

	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class, () -> soGetAll.validate(new Administrator()));

	}

	@Test
	@DisplayName("Validacija ispravnog objekta")
	void testValidationValidObject() {
		assertDoesNotThrow(() -> soGetAll.validate(racun));
	}

}
