package so.admin;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import rs.ac.bg.fon.poslasticarnica.Administrator;
import rs.ac.bg.fon.poslasticarnica.Poslastica;

class SODeleteAdministratorTest {

	private SODeleteAdministrator soDelete;
	private SOAddAdministrator soAdd; // testni administrator
	private Administrator administrator;

	@BeforeEach
	void setUp() {
		soDelete = new SODeleteAdministrator();
		soAdd = new SOAddAdministrator();
		administrator = new Administrator();
	}

	@AfterEach
	void tearDown() {
		soDelete = null;
		soAdd = null;
		administrator = null;
	}

	@Test
	@DisplayName("Uspesno brisanje administratora")
	void testExecuteSuccessful() {
		administrator.setIme("TestDelete");
		administrator.setPrezime("Execute");
		administrator.setUsername("user" + System.currentTimeMillis());
		administrator.setPassword("test123");

		assertDoesNotThrow(() -> soAdd.templateExecute(administrator)); // prvo ga dodamo u bazu, za slucaj da je ona
																		// prazna
		assertDoesNotThrow(() -> soDelete.templateExecute(administrator)); // brisanje administratora
	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class, () -> soDelete.templateExecute(new Poslastica()));

	}

	@Test
	@DisplayName("Validacija ispravnog administratora")
	void testValidation() {
		assertDoesNotThrow(() -> soDelete.validate(administrator));
	}
}
