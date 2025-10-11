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

class SOUpdateAdministratorTest {

	private SOUpdateAdministrator soUpdate;
	private Administrator administrator;

	@BeforeEach
	void setUp() {
		soUpdate = new SOUpdateAdministrator();
		administrator = new Administrator();
	}

	@AfterEach
	void tearDown() {
		soUpdate = null;
		administrator = null;
	}

	@Test
	@DisplayName("Uspesno azuriranje administratora u bazi")
	void testExecuteSuccessful() throws SQLException {
		administrator.setIme("TestUpdate");
		administrator.setPrezime("Execute");
		administrator.setUsername("user" + System.currentTimeMillis());
		administrator.setPassword("test123");

		DBBroker.getInstance().insert(administrator); // dodamo testnog admina u bazu

		administrator.setIme("PromenjenoIme");
		administrator.setPrezime("PromenjenoPrezime");

		assertDoesNotThrow(() -> soUpdate.validate(administrator));
		assertDoesNotThrow(() -> soUpdate.execute(administrator));

		@SuppressWarnings("unchecked")
		ArrayList<Administrator> administratori = (ArrayList<Administrator>) (ArrayList<?>) DBBroker.getInstance()
				.select(administrator);
		assertTrue(administratori.stream().anyMatch(a -> a.getUsername().equals(administrator.getUsername())
				&& a.getIme().equals("PromenjenoIme") && a.getPrezime().equals("PromenjenoPrezime"))); // provera da li
																										// se promenilo
																										// u bazi

		DBBroker.getInstance().delete(administrator); // brisanje iz baze da se ne bi natrpala podacima

	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class,
				() -> soUpdate.validate(new Poslastica()));
	}

	@Test
	@DisplayName("Duplikat username-a")
	void testValidationDuplicateUsername() throws SQLException {
		String username = "user" + System.currentTimeMillis();

		Administrator prvi = new Administrator();
		prvi.setIme("ImePrvi");
		prvi.setPrezime("PrezimePrvi");
		prvi.setUsername(username);
		prvi.setPassword("sifraPrvi123");
		DBBroker.getInstance().insert(prvi);

		Administrator duplikat = new Administrator();
		duplikat.setIme("ImeDuplikat");
		duplikat.setPrezime("PrezimeDuplikat");
		duplikat.setUsername("UsernameDrugi" + System.currentTimeMillis());
		duplikat.setPassword("sifraDrugi123");
		DBBroker.getInstance().insert(duplikat);

        duplikat.setUsername(username); //postavljanje username-a da bude kao za prvog administratora

        assertThrows(java.lang.Exception.class, () -> soUpdate.validate(duplikat));
        DBBroker.getInstance().delete(prvi);
        DBBroker.getInstance().delete(duplikat);

	}

}
