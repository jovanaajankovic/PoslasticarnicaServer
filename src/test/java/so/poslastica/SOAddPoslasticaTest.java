package so.poslastica;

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
import rs.ac.bg.fon.poslasticarnica.Sastojak;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;

class SOAddPoslasticaTest {

	private SOAddPoslastica soAdd;
	private Poslastica poslastica;
	private final ArrayList<Poslastica> created = new ArrayList<>(); // cuvanje svih poslastica u testu
	private TipPoslastice tip;

	@BeforeEach
	void setUp() throws SQLException {
		soAdd = new SOAddPoslastica();
		poslastica = new Poslastica();
		tip = new TipPoslastice(1L, "Torta");
		DBBroker.getInstance().insert(tip);
	}

	@AfterEach
	void tearDown() throws SQLException {
		for (Poslastica p : created) {
			// obrisane stavke racuna da bi test radio
			String sql = "DELETE FROM stavkaracuna WHERE PoslasticaID = " + p.getPoslasticaID();
			DBBroker.getInstance().getConnection().createStatement().executeUpdate(sql);

			// prvo je potrebno da se obrise sastojak pre poslastice
			if (p.getPoslasticaID() != null) {
				Sastojak s = new Sastojak();
				s.setPoslastica(p);
				DBBroker.getInstance().delete(s);
			}
			// brisanje poslastica
			DBBroker.getInstance().delete(p);
		}
		created.clear(); // ciscenje liste

		soAdd = null;
		poslastica = null;
		tip = null;
	}

	@Test
	@DisplayName("Uspesno dodavanje poslastice")
	void testExecuteSuccessful() throws SQLException {
		String naziv = "nazivAddPoslastica" + System.currentTimeMillis();
		poslastica.setNaziv(naziv);
		poslastica.setCenaPoKomadu(350);
		poslastica.setTipPoslastice(tip);

		// dodamo najmanje dva sastojka
		ArrayList<Sastojak> sastojci = new ArrayList<>();
		Sastojak s1 = new Sastojak();
		s1.setNaziv("Sastojak1" + System.currentTimeMillis());
		s1.setRb(1);
		Sastojak s2 = new Sastojak();
		s2.setNaziv("Sastojak2" + System.currentTimeMillis());
		s2.setRb(2);
		sastojci.add(s1);
		sastojci.add(s2);
		poslastica.setSastojci(sastojci);

		assertDoesNotThrow(() -> soAdd.validate(poslastica)); // validate proverava tip, cenu i broj sastojaka
		assertDoesNotThrow(() -> soAdd.execute(poslastica));

		created.add(poslastica); // dodato u listu za kasnije ciscenje

		// provera da li je poslastica dodata u bazu
		Poslastica proba = new Poslastica();
		proba.setNaziv(naziv);
		@SuppressWarnings("unchecked")
		ArrayList<Poslastica> lista = (ArrayList<Poslastica>) (ArrayList<?>) DBBroker.getInstance().select(proba);
		assertTrue(lista.stream().anyMatch(p -> p.getNaziv().equals(poslastica.getNaziv())));

		// sada provera da li su sastojci ubaceni (select po sastojku sa postavljenom
		// poslasticom)
		Sastojak probeS = new Sastojak();
		probeS.setPoslastica(poslastica);
		@SuppressWarnings("unchecked")
		ArrayList<Sastojak> sastIzBaze = (ArrayList<Sastojak>) (ArrayList<?>) DBBroker.getInstance().select(probeS);
		assertNotNull(sastIzBaze);
		assertTrue(sastIzBaze.size() >= 2, "Ocekivano najmanje 2 sastojka u bazi za tu poslasticu");

	}

	@Test
	@DisplayName("Pogresan tip podataka")
	void testValidationInvalidType() {
		assertThrows(java.lang.Exception.class, () -> soAdd.validate(new Administrator()));
	}

	@Test
	@DisplayName("Cena manja od 100")
	void testValidationInvalidCena100() {
		poslastica.setNaziv("nazivTest" + System.currentTimeMillis());
		poslastica.setCenaPoKomadu(50); // manje od 100
		ArrayList<Sastojak> sastojci = new ArrayList<>();
		Sastojak s1 = new Sastojak();
		s1.setNaziv("S1");
		Sastojak s2 = new Sastojak();
		s2.setNaziv("S2");
		sastojci.add(s1);
		sastojci.add(s2);
		poslastica.setSastojci(sastojci);

		assertThrows(java.lang.Exception.class, () -> soAdd.validate(poslastica));
	}

	@Test
	@DisplayName("Cena veca od 5000")
	void testValidationInvalidCena5000() {
		poslastica.setNaziv("nazivTest" + System.currentTimeMillis());
		poslastica.setCenaPoKomadu(6000); // vise od 5000
		ArrayList<Sastojak> sastojci = new ArrayList<>();
		Sastojak s1 = new Sastojak();
		s1.setNaziv("S1");
		Sastojak s2 = new Sastojak();
		s2.setNaziv("S2");
		sastojci.add(s1);
		sastojci.add(s2);
		poslastica.setSastojci(sastojci);

		assertThrows(java.lang.Exception.class, () -> soAdd.validate(poslastica));

	}

	@Test
	@DisplayName("Nedovoljan broj sastojaka")
	void testValidationInsufficientSastojci() {
		poslastica.setNaziv("nazivTest" + System.currentTimeMillis());
		poslastica.setCenaPoKomadu(200);
		ArrayList<Sastojak> sastojci = new ArrayList<>();
		Sastojak s1 = new Sastojak();
		s1.setNaziv("Sastojak A");
		sastojci.add(s1);
		poslastica.setSastojci(sastojci);

		assertThrows(java.lang.Exception.class, () -> soAdd.validate(poslastica));

	}

	@Test
	@DisplayName("Naziv nije jedinstven")
	void testValidationDuplicateNaziv() throws SQLException {
		String naziv = "nazivTest" + System.currentTimeMillis();

		Poslastica p1 = new Poslastica();
		p1.setNaziv(naziv);
		p1.setCenaPoKomadu(200);
		p1.setTipPoslastice(tip);
		ArrayList<Sastojak> sastojci = new ArrayList<>();
		Sastojak s1 = new Sastojak();
		s1.setNaziv("S1");
		sastojci.add(s1);
		Sastojak s2 = new Sastojak();
		s2.setNaziv("S2");
		sastojci.add(s2);
		p1.setSastojci(sastojci);

		DBBroker.getInstance().insert(p1); // dodavanje u bazu
		@SuppressWarnings("unchecked")
		ArrayList<Poslastica> result = (ArrayList<Poslastica>) (ArrayList<?>) DBBroker.getInstance().select(p1); // biranje
																													// iz
																													// baze
																													// sa
																													// ID
		Poslastica izBaze = result.get(0);
		created.add(izBaze);

		Poslastica duplikat = new Poslastica();
		duplikat.setNaziv(naziv);
		duplikat.setCenaPoKomadu(300);
		duplikat.setTipPoslastice(tip);
		ArrayList<Sastojak> sastojci2 = new ArrayList<>();
		Sastojak s21 = new Sastojak();
		s21.setNaziv("S21");
		sastojci2.add(s21);
		Sastojak s22 = new Sastojak();
		s22.setNaziv("S22");
		sastojci2.add(s22);
		duplikat.setSastojci(sastojci2);

		assertThrows(java.lang.Exception.class, () -> soAdd.validate(duplikat));

	}

}
