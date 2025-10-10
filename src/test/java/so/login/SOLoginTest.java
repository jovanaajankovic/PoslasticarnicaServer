package so.login;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import controller.ServerController;
import rs.ac.bg.fon.poslasticarnica.Administrator;

class SOLoginTest {

	private SOLogin soLogin;
	private Administrator administrator;

	@BeforeEach
	void setUp() throws Exception {
		soLogin = new SOLogin();

		// testni administrator
		administrator = new Administrator();
		administrator.setAdministratorID(1L);
		administrator.setUsername("jovana123");
		administrator.setPassword("jovana123");

		// resetovanje liste ulogovanih administratore pre svakog testa
		ServerController.getInstance().getUlogovaniAdministratori().clear();
	}

	@AfterEach
	void tearDown() {
		soLogin = null;
		administrator = null;
		ServerController.getInstance().getUlogovaniAdministratori().clear();
	}

	@Test
	@DisplayName("Uspesan login administratora")
	void testLoginSuccessful() {
		assertDoesNotThrow(() -> soLogin.templateExecute(administrator));
		assertNotNull(soLogin.getUlogovani());
		assertEquals("jovana123", soLogin.getUlogovani().getUsername());
		assertEquals("jovana123", soLogin.getUlogovani().getPassword());
		assertTrue(ServerController.getInstance().getUlogovaniAdministratori().contains(soLogin.getUlogovani()));
	}

	@Test
	@DisplayName("Login sa pogresnim username-om")
	void testLoginInvalidUsername() {
		Administrator pogresanUsername = new Administrator();
		pogresanUsername.setUsername("pogresno");
		pogresanUsername.setPassword("lozinka123");

		assertThrows(java.lang.Exception.class, () -> soLogin.templateExecute(pogresanUsername));
	}

	@Test
	@DisplayName("Login sa pogresnom sifrom")
	void testLoginInvalidPassword() {
		Administrator pogresnaSifra = new Administrator();
		pogresnaSifra.setUsername("testAdmin");
		pogresnaSifra.setPassword("pogresna");

		assertThrows(java.lang.Exception.class, () -> soLogin.templateExecute(pogresnaSifra));
	}

	@Test
	@DisplayName("Login vec ulogovanog administratora")
	void testLoginAlreadyLoggedIn() throws Exception {
		soLogin.templateExecute(administrator);

		// logovanje istog admina
		SOLogin soLogin2 = new SOLogin();
		assertThrows(java.lang.Exception.class, () -> soLogin2.templateExecute(administrator));
	}

	@Test
	@DisplayName("Pogresan tip objekta")
	void testLoginInvalidType() {
		assertThrows(java.lang.Exception.class,
				() -> soLogin.templateExecute(new rs.ac.bg.fon.poslasticarnica.Poslastica()));
	}

}
