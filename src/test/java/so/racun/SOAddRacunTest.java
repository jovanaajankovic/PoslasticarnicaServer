package so.racun;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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

class SOAddRacunTest {

	private SOAddRacun soAdd;
	private Racun racun;
	private Administrator administrator;
	private Poslastica poslastica;
	private TipPoslastice tip;

	@BeforeEach
	void setUp() throws Exception {
		soAdd = new SOAddRacun();

		tip = new TipPoslastice();
		tip.setNaziv("testNaziv" + System.currentTimeMillis());
		DBBroker.getInstance().insert(tip);
		PreparedStatement psT = DBBroker.getInstance().insert(tip);
		ResultSet keysT = psT.getGeneratedKeys();
		if (keysT.next()) {
			tip.setTipPoslasticeID(keysT.getLong(1));
		}

		poslastica = new Poslastica();
		poslastica.setNaziv("TestPoslastica" + System.currentTimeMillis());
		poslastica.setCenaPoKomadu(300);
		poslastica.setOpis("Opis poslastice");
		poslastica.setTipPoslastice(tip);

		ArrayList<Sastojak> sastojci = new ArrayList<>();
		Sastojak s1 = new Sastojak();
		s1.setRb(1);
		s1.setNaziv("S1" + System.currentTimeMillis());
		s1.setPoslastica(poslastica);
		Sastojak s2 = new Sastojak();
		s2.setRb(2);
		s2.setNaziv("S2" + System.currentTimeMillis());
		s2.setPoslastica(poslastica);
		sastojci.add(s1);
		sastojci.add(s2);
		poslastica.setSastojci(sastojci);

		// ubacivanje poslastice u bazu
		PreparedStatement ps = DBBroker.getInstance().insert(poslastica);
		ResultSet keys = ps.getGeneratedKeys();
		if (keys.next()) {
			poslastica.setPoslasticaID(keys.getLong(1));
		}

		DBBroker.getInstance().insert(s1);
		DBBroker.getInstance().insert(s2);

		administrator = new Administrator();
		administrator.setIme("AdminAdd" + System.currentTimeMillis());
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
		racun.setCena(300);
		racun.setAdministrator(administrator);

		StavkaRacuna stavka = new StavkaRacuna();
		stavka.setRb(1);
		stavka.setPoslastica(poslastica);
		stavka.setKolicina(2);
		stavka.setCena(150);
		stavka.setRacun(racun);

		ArrayList<StavkaRacuna> stavke = new ArrayList<>();
		stavke.add(stavka);
		racun.setStavkeRacuna(stavke);

	}

	@AfterEach
	void tearDown() throws SQLException {

		soAdd = null;
		racun = null;
		poslastica = null;
		tip = null;
		administrator = null;

	}

	@Test
	@DisplayName("Uspesno dodavanje racuna")
	void testExecuteSuccessful() throws SQLException {
		assertDoesNotThrow(() -> soAdd.validate(racun));
		assertDoesNotThrow(() -> soAdd.execute(racun));

		// provera da li je racun dodat u bazu
		Racun proba = new Racun();
		proba.setRacunID(racun.getRacunID());
		@SuppressWarnings("unchecked")
		ArrayList<Racun> lista = (ArrayList<Racun>) (ArrayList<?>) DBBroker.getInstance().select(proba);
		assertTrue(lista.stream().anyMatch(r -> r.getRacunID().equals(racun.getRacunID())));

		// provera da li racun ima bar jednu stavku
		StavkaRacuna probaStavka = new StavkaRacuna();
		probaStavka.setRacun(racun);
		@SuppressWarnings("unchecked")
		ArrayList<StavkaRacuna> stavkeIzBaze = (ArrayList<StavkaRacuna>) (ArrayList<?>) DBBroker.getInstance()
				.select(probaStavka);
		assertTrue(stavkeIzBaze.size() >= 1, "Ocekivano bar jedna stavka u bazi za taj racun");
	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class, () -> soAdd.validate(new Administrator()));
	}

	@Test
	@DisplayName("Racun bez stavki racuna")
	void testValidationNoStavke() {
		racun.setStavkeRacuna(new ArrayList<>());
		assertThrows(java.lang.Exception.class, () -> soAdd.validate(racun));
	}

	@Test
	void testValidateSuccessful() {
		assertDoesNotThrow(() -> soAdd.validate(racun));
	}

}
