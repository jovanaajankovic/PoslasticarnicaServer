package controller;

import java.util.ArrayList;

import rs.ac.bg.fon.poslasticarnica.Administrator;
import rs.ac.bg.fon.poslasticarnica.Poslastica;
import rs.ac.bg.fon.poslasticarnica.Racun;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;
import so.admin.SOAddAdministrator;
import so.admin.SODeleteAdministrator;
import so.admin.SOGetAllAdministrator;
import so.admin.SOUpdateAdministrator;
import so.login.SOLogin;
import so.poslastica.SOAddPoslastica;
import so.poslastica.SODeletePoslastica;
import so.poslastica.SOGetAllPoslastica;
import so.poslastica.SOUpdatePoslastica;
import so.racun.SOAddRacun;
import so.racun.SOGetAllRacun;
import so.tipPoslastice.SOAddTipPoslastice;
import so.tipPoslastice.SODeleteTipPoslastice;
import so.tipPoslastice.SOGetAllTipPoslastice;
import so.tipPoslastice.SOUpdateTipPoslastice;

public class ServerController {

	private static ServerController instance;
	private ArrayList<Administrator> ulogovaniAdministratori = new ArrayList<>();

	public ArrayList<Administrator> getUlogovaniAdministratori() {
		return ulogovaniAdministratori;
	}

	public void setUlogovaniAdministratori(ArrayList<Administrator> ulogovaniAdministratori) {
		this.ulogovaniAdministratori = ulogovaniAdministratori;
	}

	private ServerController() {
	}

	public static ServerController getInstance() {
		if (instance == null) {
			instance = new ServerController();
		}
		return instance;
	}

	public Administrator login(Administrator administrator) throws Exception {
		SOLogin so = new SOLogin();
		so.templateExecute(administrator);

		Administrator ulogovani = so.getUlogovani(); // cuvamo podatke ulogovanog

		if (ulogovani != null) {
			synchronized (ulogovaniAdministratori) { // "zakljucana" nit tj. niko ne sme da joj pristupa ili da je menja
				ulogovaniAdministratori.add(ulogovani);
			}
			return ulogovani;
		} else {
			throw new Exception("Logovanje nije uspelo.");
		}
	}

	public void addAdministrator(Administrator administrator) throws Exception {
		(new SOAddAdministrator()).templateExecute(administrator);
	}

	public void addTipPoslastice(TipPoslastice tipPoslastice) throws Exception {
		(new SOAddTipPoslastice()).templateExecute(tipPoslastice);
	}

	public void addRacun(Racun racun) throws Exception {
		(new SOAddRacun()).templateExecute(racun);
	}

	public void addPoslastica(Poslastica poslastica) throws Exception {
		(new SOAddPoslastica()).templateExecute(poslastica);
	}

	public void deleteAdministrator(Administrator administrator) throws Exception {
		(new SODeleteAdministrator()).templateExecute(administrator);
	}

	public void deleteTipPoslastice(TipPoslastice tipPoslastice) throws Exception {
		(new SODeleteTipPoslastice()).templateExecute(tipPoslastice);
	}

	public void deletePoslastica(Poslastica poslastica) throws Exception {
		(new SODeletePoslastica()).templateExecute(poslastica);
	}

	public void updateAdministrator(Administrator administrator) throws Exception {
		(new SOUpdateAdministrator()).templateExecute(administrator);
	}

	public void updateTipPoslastice(TipPoslastice tipPoslastice) throws Exception {
		(new SOUpdateTipPoslastice()).templateExecute(tipPoslastice);
	}

	public void updatePoslastica(Poslastica poslastica) throws Exception {
		(new SOUpdatePoslastica()).templateExecute(poslastica);
	}

	public ArrayList<Administrator> getAllAdministrator() throws Exception {
		SOGetAllAdministrator so = new SOGetAllAdministrator();
		so.templateExecute(new Administrator());
		return so.getLista();
	}

	public ArrayList<Racun> getAllRacun(Administrator admin) throws Exception {
		SOGetAllRacun so = new SOGetAllRacun();

		Racun r = new Racun();
		r.setAdministrator(admin);

		so.templateExecute(r);
		return so.getLista();
	}

	public ArrayList<Poslastica> getAllPoslastica(TipPoslastice tp) throws Exception {
		SOGetAllPoslastica so = new SOGetAllPoslastica();

		Poslastica p = new Poslastica();
		if (tp != null) {
			p.setTipPoslastice(tp);
		}

		so.templateExecute(p);
		return so.getLista();
	}

	public ArrayList<TipPoslastice> getAllTipPoslastice() throws Exception {
		SOGetAllTipPoslastice so = new SOGetAllTipPoslastice();
		so.templateExecute(new TipPoslastice());
		return so.getLista();
	}

	public void logout(Administrator ulogovani) {
		synchronized (ulogovaniAdministratori) {
			ulogovaniAdministratori.remove(ulogovani);

		}
	}
}
