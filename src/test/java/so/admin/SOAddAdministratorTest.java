package so.admin;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import rs.ac.bg.fon.poslasticarnica.Administrator;
import rs.ac.bg.fon.poslasticarnica.Poslastica;

class SOAddAdministratorTest {

	private SOAddAdministrator so;
	private Administrator administrator;

	@BeforeEach
	void setUp() {
		so = new SOAddAdministrator();
		administrator = new Administrator();
	}

	@AfterEach
	void tearDown() {
		so = null;
		administrator = null;
	}

	@DisplayName("Uspesno dodavanje administratora")
	@Test
	void testExecuteOperationSuccessful() {
		administrator.setIme("Nemanja");
		administrator.setPrezime("Jankovic");
		administrator.setUsername("nemanja123" + System.currentTimeMillis()); // trenutno vreme se koristi da bi test
																				// mogao da se pokrene vise puta bez da
																				// se korisnik brise iz baze
		administrator.setPassword("nemanja123");

		assertDoesNotThrow(() -> so.templateExecute(administrator)); // ako izuzetak nije bacen, test je prosao
	}

	@DisplayName("Pogresan tip podataka")
	@Test
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class, () -> so.templateExecute(new Poslastica()));
	}

	
	@DisplayName("Username nije jedinstven u bazi")
	@Test
	void testValidationDuplicateUsername() throws Exception {
		String username = "user" + System.currentTimeMillis();

		Administrator prvi = new Administrator();
		prvi.setIme("Marko");
		prvi.setPrezime("Markovic");
		prvi.setUsername(username);
		prvi.setPassword("marko123");
		so.templateExecute(prvi);

		Administrator duplikat = new Administrator();
		duplikat.setIme("Nikola");
		duplikat.setPrezime("Nikolic");
		duplikat.setUsername(username);
		duplikat.setPassword("nikola123");

		assertThrows(java.lang.Exception.class, () -> so.templateExecute(duplikat));
	}

	@DisplayName("Username je jedinstven u bazi")
	@Test
	void testValidationUniqueUsername() {
		administrator.setIme("Sofija");
		administrator.setPrezime("Damnjanovic");
		administrator.setUsername("sofija123");
		administrator.setPassword("sofija123");

		assertDoesNotThrow(() -> so.validate(administrator));
	}

}
