package so.admin;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import rs.ac.bg.fon.poslasticarnica.Administrator;

class SOGetAllAdministratorTest {

	private SOGetAllAdministrator soGetAll;
	private SOAddAdministrator soAdd; // testni administrator
	private Administrator administrator;

	@BeforeEach
	void setUp() {
		soGetAll = new SOGetAllAdministrator();
		soAdd = new SOAddAdministrator();
		administrator = new Administrator();
	}

	@AfterEach
	void tearDown() {
		soGetAll = null;
		soAdd = null;
		administrator = null;
	}

	@Test
	@DisplayName("Uspesno vracanje liste svih administratora iz baze")
	void testExecuteReturnsAdministrators() {
		// dodavanje administrator ako je baza prazna
		administrator.setIme("Test");
		administrator.setPrezime("Admin");
		administrator.setUsername("test" + System.currentTimeMillis());
		administrator.setPassword("test123");

		assertDoesNotThrow(() -> soAdd.templateExecute(administrator));

		assertDoesNotThrow(() -> soGetAll.templateExecute(new Administrator()));

	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class,
				() -> soGetAll.templateExecute(new rs.ac.bg.fon.poslasticarnica.Poslastica()));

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
