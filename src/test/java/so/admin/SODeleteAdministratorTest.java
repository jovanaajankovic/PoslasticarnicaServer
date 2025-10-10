package so.admin;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import rs.ac.bg.fon.poslasticarnica.Administrator;

class SODeleteAdministratorTest {

	private SODeleteAdministrator soDelete;
	private SOAddAdministrator soAdd; // testni adminsitrator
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
	void testDeleteOperationSuccessful() {
		administrator.setIme("Test");
		administrator.setPrezime("Admin");
		administrator.setUsername("test" + System.currentTimeMillis());
		administrator.setPassword("test123");

		assertDoesNotThrow(() -> soAdd.templateExecute(administrator));

		assertDoesNotThrow(() -> soDelete.templateExecute(administrator));
	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class,
				() -> soDelete.templateExecute(new rs.ac.bg.fon.poslasticarnica.Poslastica()));

	}

	@Test
	@DisplayName("Validacija ispravnog administratora")
	void testValidationValidAdministrator() {
		administrator.setIme("Valid");
		administrator.setPrezime("Admin");
		administrator.setUsername("valid" + System.currentTimeMillis());
		administrator.setPassword("valid123");

		assertDoesNotThrow(() -> soDelete.validate(administrator));
	}
}
