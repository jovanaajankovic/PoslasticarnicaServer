package so.admin;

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

class SODeleteAdministratorTest {

	private SODeleteAdministrator soDelete;
	private Administrator administrator;

	@BeforeEach
	void setUp() {
		soDelete = new SODeleteAdministrator();
		administrator = new Administrator();
	}

	@AfterEach
	void tearDown() {
		soDelete = null;
		administrator = null;
	}

	@Test
	@DisplayName("Uspesno brisanje administratora")
	void testExecuteSuccessful() throws SQLException {
		administrator.setIme("TestDelete");
		administrator.setPrezime("Execute");
		administrator.setUsername("user" + System.currentTimeMillis());
		administrator.setPassword("test123");

		DBBroker.getInstance().insert(administrator); // dodavanje testnog administratora za potrebe testa

		assertDoesNotThrow(() -> soDelete.validate(administrator));
		assertDoesNotThrow(() -> soDelete.execute(administrator));

		@SuppressWarnings("unchecked")
		ArrayList<Administrator> administratori = (ArrayList<Administrator>) (ArrayList<?>) DBBroker.getInstance()
				.select(administrator);
		assertTrue(administratori.isEmpty(), "Administrator nije obrisan iz baze"); // provera da li je obrisan iz baze

		DBBroker.getInstance().delete(administrator); // ciscenje baze, da se ne bi prenatrapala podacima

	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class, () -> soDelete.validate(new Poslastica()));

	}

	@Test
	@DisplayName("Validacija ispravnog administratora")
	void testValidation() {
		assertDoesNotThrow(() -> soDelete.validate(administrator));
	}
}
