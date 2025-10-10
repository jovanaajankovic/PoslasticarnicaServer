package so.admin;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import rs.ac.bg.fon.poslasticarnica.Administrator;

class SOUpdateAdministratorTest {

	private SOAddAdministrator soAdd;
	private SOUpdateAdministrator soUpdate;
	private SOGetAllAdministrator soGetAll;
	private Administrator administrator;

	@BeforeEach
	void setUp() {
		soAdd = new SOAddAdministrator();
		soUpdate = new SOUpdateAdministrator();
		soGetAll = new SOGetAllAdministrator();
		administrator = new Administrator();
	}

	@AfterEach
	void tearDown() {
		soAdd = null;
		soUpdate = null;
		soGetAll = null;
		administrator = null;
	}

	@Test
	@DisplayName("Uspesno azuriranje administratora u bazi")
	void testExecuteUpdateAdministrator() {
		// novi admin
		administrator.setIme("Milan");
		administrator.setPrezime("Jovanovic");
		administrator.setUsername("update" + System.currentTimeMillis());
		administrator.setPassword("update123");

		assertDoesNotThrow(() -> soAdd.templateExecute(administrator));

		// uzimanje admina iz baze
		assertDoesNotThrow(() -> soGetAll.templateExecute(new Administrator()));
		ArrayList<Administrator> lista = soGetAll.getLista();
		Administrator izBaze = lista.stream().filter(a -> a.getUsername().equals(administrator.getUsername()))
				.findFirst().orElse(null);

		assertNotNull(izBaze, "Administrator mora postojati u bazi nakon dodavanja");

		// azuriranje
		izBaze.setIme("Mihailo");
		izBaze.setPassword("mihailo123");

		assertDoesNotThrow(() -> soUpdate.templateExecute(izBaze));

		// provera izmena
		assertDoesNotThrow(() -> soGetAll.templateExecute(new Administrator()));
		ArrayList<Administrator> novaLista = soGetAll.getLista();

		Administrator azuriran = novaLista.stream()
				.filter(a -> a.getAdministratorID().equals(izBaze.getAdministratorID())).findFirst().orElse(null);

		assertNotNull(azuriran);
		assertEquals("Mihailo", azuriran.getIme());
		assertEquals("mihailo123", azuriran.getPassword());

	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class,
				() -> soUpdate.templateExecute(new rs.ac.bg.fon.poslasticarnica.Poslastica()));
	}

	@Test
	@DisplayName("Duplikat username-a")
	void testValidationDuplicateUsername() {
		Administrator a1 = new Administrator();
		a1.setIme("Petar");
		a1.setPrezime("Petrovic");
		a1.setUsername("duplikat" + System.currentTimeMillis());
		a1.setPassword("petar123");

		Administrator a2 = new Administrator();
		a2.setIme("Jovan");
		a2.setPrezime("Jovanovic");
		a2.setUsername(a1.getUsername()); // isti username
		a2.setPassword("jovan123");

		assertDoesNotThrow(() -> soAdd.templateExecute(a1));

		// mora da padne jer postoji username
		assertThrows(java.lang.Exception.class, () -> soUpdate.templateExecute(a2));

	}

}
