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

class SOGetAllAdministratorTest {

	private SOGetAllAdministrator soGetAll;
	private Administrator administrator;

	@BeforeEach
	void setUp() {
		soGetAll = new SOGetAllAdministrator();
		administrator = new Administrator();
	}

	@AfterEach
	void tearDown() {
		soGetAll = null;
		administrator = null;
	}

	@Test
	@DisplayName("Uspesno vracanje liste svih administratora")
	void testExecuteSuccessful() throws SQLException {
		// dodavanje administratora ako je baza prazna
		administrator.setIme("TestGetAll");
		administrator.setPrezime("Execute");
		administrator.setUsername("user" + System.currentTimeMillis());
		administrator.setPassword("test123");
		DBBroker.getInstance().insert(administrator);

		assertDoesNotThrow(() -> soGetAll.validate(administrator));
		assertDoesNotThrow(() -> soGetAll.execute(administrator));

		ArrayList<Administrator> lista = soGetAll.getLista();
		assertNotNull(lista); // provera da je lista inicijalizovana
		assertTrue(lista.stream().anyMatch(a -> a.getUsername().equals(administrator.getUsername()))); // u listi
																										// trazimo
																										// administratora
																										// kog smo
																										// dodali po
																										// username-u

		DBBroker.getInstance().delete(administrator); // ciscenje baze da ne bi bila prenatrpana podacima

	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class, () -> soGetAll.validate(new Poslastica()));

	}

	@Test
	@DisplayName("Validacija ispravnog objekta")
	void testValidationValidObject() {
		administrator.setIme("Petar");
		administrator.setPrezime("Petrovic");
		administrator.setUsername("valid" + System.currentTimeMillis());
		administrator.setPassword("valid123");

		assertDoesNotThrow(() -> soGetAll.validate(administrator));
	}

}
