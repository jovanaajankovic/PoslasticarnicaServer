package so.racun;

import static org.junit.jupiter.api.Assertions.*;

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
import rs.ac.bg.fon.poslasticarnica.StavkaRacuna;

class SOAddRacunTest {

	private SOAddRacun soAdd;
	private Racun racun;
	private Administrator administrator;
	private ArrayList<Racun> created;

	@BeforeEach
	void setUp() throws Exception {
		soAdd = new SOAddRacun();
		created = new ArrayList<>();

		administrator = new Administrator();
		administrator.setAdministratorID(1L);
		administrator.setIme("AdminTest");
		administrator.setPrezime("Racun");
		administrator.setUsername("username123");
		administrator.setPassword("test123");

	}

	@AfterEach
	void tearDown() throws SQLException {
		for (Racun r : created) {
			if (r.getRacunID() != null && r.getRacunID() > 0) {
				// prvo brisemo stavke racuna
				StavkaRacuna probaStavka = new StavkaRacuna();
				probaStavka.setRacun(r);

				// pozivamo delete samo ako stavka ima validan uslov
				if (probaStavka.uslov() != null && !probaStavka.uslov().isEmpty()) {
					DBBroker.getInstance().delete(probaStavka);
				}

				// zatim brisemo racun
				if (r.uslov() != null && !r.uslov().isEmpty()) {
					DBBroker.getInstance().delete(r);
				}
			}
		}
		created.clear();
		soAdd = null;
		administrator = null;

	}

	@Test
	@DisplayName("Uspesno dodavanje racuna")
	void testExecuteSuccessful() throws SQLException {
		racun = new Racun();
		racun.setDatumVreme(new Date());
		racun.setCena(500.0);
		racun.setAdministrator(administrator);

		StavkaRacuna stavka = new StavkaRacuna();
		stavka.setKolicina(2);
		stavka.setRb(1);
		stavka.setCena(250.0);
		ArrayList<StavkaRacuna> stavke = new ArrayList<>();
		stavke.add(stavka);

		Poslastica poslastica = new Poslastica();
		poslastica.setPoslasticaID(1L);
		poslastica.setNaziv("TestPoslastica" + System.currentTimeMillis());
		poslastica.setCenaPoKomadu(250);
		stavka.setPoslastica(poslastica);
		racun.setStavkeRacuna(stavke);

		assertDoesNotThrow(() -> soAdd.validate(racun));
		assertDoesNotThrow(() -> soAdd.execute(racun));

		created.add(racun);

		Racun proba = new Racun();
		proba.setRacunID(racun.getRacunID());
		@SuppressWarnings("unchecked")
		ArrayList<Racun> lista = (ArrayList<Racun>) (ArrayList<?>) DBBroker.getInstance().select(proba);
		assertTrue(lista.stream().anyMatch(r -> r.getRacunID().equals(racun.getRacunID()))); // provera da je racun u
																								// bazi

		// provera da li racun ima stavke
		StavkaRacuna probaStavka = new StavkaRacuna();
		probaStavka.setRacun(racun);
		@SuppressWarnings("unchecked")
		ArrayList<StavkaRacuna> stavkeIzBaze = (ArrayList<StavkaRacuna>) (ArrayList<?>) DBBroker.getInstance()
				.select(probaStavka);
		assertTrue(stavkeIzBaze.size() >= 1, "Ocekivano bar jedna stavka u bazi za taj racun");
	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidTypr() {
		assertThrows(java.lang.Exception.class, () -> soAdd.validate(new Administrator()));
	}

	@Test
	@DisplayName("Racun bez stavki racuna")
	void testValidationNoStavke() {
		racun = new Racun();
		racun.setDatumVreme(new Date());
		racun.setCena(500.0);
		racun.setAdministrator(administrator);

		racun.setStavkeRacuna(new ArrayList<>());
		assertThrows(java.lang.Exception.class, () -> soAdd.validate(racun));
	}

}
