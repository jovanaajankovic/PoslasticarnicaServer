package thread;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import controller.ServerController;
import rs.ac.bg.fon.poslasticarnica.Administrator;
import rs.ac.bg.fon.poslasticarnica.Poslastica;
import rs.ac.bg.fon.poslasticarnica.Racun;
import rs.ac.bg.fon.poslasticarnica.TipPoslastice;
import transfer.Request;
import transfer.Response;
import transfer.util.Operation;
import transfer.util.ResponseStatus;

public class ThreadClient extends Thread {

	private Socket socket;
	private final Gson gson = new Gson(); // omogucena serijalizacija i deserijalizacija
	private final Gson gsonPretty = new GsonBuilder().setPrettyPrinting().create(); // da bude citljivo klijentu

	ThreadClient(Socket socket) {
		this.socket = socket;
	}

	@Override
	public void run() {
		try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
				PrintWriter out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()), true)) {
			String jsonRequest;
			while (!socket.isClosed() && (jsonRequest = in.readLine()) != null) { // citanje dok klijent salje podatke

				System.out.println("Primljeni JSON zahtev od klijenta:");
				System.out.println(jsonRequest);

				Request request = gson.fromJson(jsonRequest, Request.class); // deserijalizacija
				Response response = handleRequest(request); // obradaKZ
				String jsonResponse = gsonPretty.toJson(response); // serijalizacija

				System.out.println("JSON odgovor koji se salje klijentu:");
				System.out.println(jsonResponse);
				out.println(jsonResponse);
			}
		} catch (Exception e) {
			System.out.println("Klijent se diskonektovao ili je doslo do greske: " + e.getMessage());
		} finally {
			try {
				if (socket != null && !socket.isClosed())
					socket.close();
			} catch (IOException ignored) {
			}
		}
	}

	private <T> T convertData(Object data, Class<T> targetClass) {
		if (data == null)
			return null;
		return gson.fromJson(gson.toJson(data), targetClass); // serijaliazija u JSON string, pa deserijalizacija u
																// target class
	}

	private Response handleRequest(Request request) {
		Response response = new Response(null, null, ResponseStatus.SUCCESS);
		Object requestData = request.getData();

		try {
			switch (request.getOperation()) {
			case Operation.ADD_ADMINISTRATOR:
				Administrator a_add = convertData(requestData, Administrator.class); // convertData jer je LinkedTreeMap
				ServerController.getInstance().addAdministrator(a_add);
				break;
			case Operation.ADD_POSLASTICA:
				Poslastica p_add = convertData(requestData, Poslastica.class);
				ServerController.getInstance().addPoslastica(p_add);
				break;
			case Operation.ADD_TIP_POSLASTICE:
				TipPoslastice tp_add = convertData(requestData, TipPoslastice.class);
				ServerController.getInstance().addTipPoslastice(tp_add);
				break;
			case Operation.ADD_RACUN:
				Racun r_add = convertData(requestData, Racun.class);
				ServerController.getInstance().addRacun(r_add);
				break;
			case Operation.DELETE_ADMINISTRATOR:
				Administrator a_delete = convertData(requestData, Administrator.class);
				ServerController.getInstance().deleteAdministrator(a_delete);
				break;
			case Operation.DELETE_TIP_POSLASTICE:
				TipPoslastice tp_delete = convertData(requestData, TipPoslastice.class);
				ServerController.getInstance().deleteTipPoslastice(tp_delete);
				break;
			case Operation.DELETE_POSLASTICA:
				Poslastica p_delete = convertData(requestData, Poslastica.class);
				ServerController.getInstance().deletePoslastica(p_delete);
				break;
			case Operation.UPDATE_ADMINISTRATOR:
				Administrator a_update = convertData(requestData, Administrator.class);
				ServerController.getInstance().updateAdministrator(a_update);
				break;
			case Operation.UPDATE_TIP_POSLASTICE:
				TipPoslastice tp_update = convertData(requestData, TipPoslastice.class);
				ServerController.getInstance().updateTipPoslastice(tp_update);
				break;
			case Operation.UPDATE_POSLASTICA:
				Poslastica p_update = convertData(requestData, Poslastica.class);
				ServerController.getInstance().updatePoslastica(p_update);
				break;
			case Operation.GET_ALL_ADMINISTRATOR:
				response.setData(ServerController.getInstance().getAllAdministrator());
				break;
			case Operation.GET_ALL_RACUN:
				Administrator a_racun = convertData(requestData, Administrator.class);
				response.setData(ServerController.getInstance().getAllRacun(a_racun));
				break;
			case Operation.GET_ALL_POSLASTICA:
				TipPoslastice tp_poslastic = convertData(requestData, TipPoslastice.class);
				response.setData(ServerController.getInstance().getAllPoslastica(tp_poslastic));
				break;
			case Operation.GET_ALL_TIP_POSLASTICE:
				response.setData(ServerController.getInstance().getAllTipPoslastice());
				break;
			case Operation.LOGIN:
				Administrator administrator = convertData(requestData, Administrator.class);
				Administrator a = ServerController.getInstance().login(administrator);
				response.setData(a);
				break;
			case Operation.LOGOUT:
				Administrator ulogovani = convertData(requestData, Administrator.class);
				ServerController.getInstance().logout(ulogovani);
				break;
			default:
				response.setResponseStatus(ResponseStatus.ERROR);
				response.setErrorMessage("Nepoznata operacija klijenta.");
				return response;
			}
		} catch (Exception e) {
			response.setResponseStatus(ResponseStatus.ERROR);
			String porukaGreske = (e.getMessage() != null) ? e.getMessage() : "Doslo je do serverske greske.";
			response.setErrorMessage(porukaGreske);
			response.setData(null);
		}
		return response;
	}

	// ORIGINAL KOD - PRE UVODJENJA JSON-A
	/*
	 * @Override public void run() { try { while (!socket.isClosed()) {
	 * ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
	 * Request request = (Request) in.readObject(); Response response =
	 * handleRequest(request); ObjectOutputStream out = new
	 * ObjectOutputStream(socket.getOutputStream()); out.writeObject(response); } }
	 * catch (Exception e) { e.printStackTrace(); } }
	 * 
	 * 
	 * private Response handleRequest(Request request) { Response response = new
	 * Response(null, null, ResponseStatus.Success); try { switch
	 * (request.getOperation()) { case Operation.ADD_ADMINISTRATOR:
	 * ServerController.getInstance().addAdministrator((Administrator)
	 * request.getData()); break; case Operation.ADD_POSLASTICA:
	 * ServerController.getInstance().addPoslastica((Poslastica) request.getData());
	 * break; case Operation.ADD_TIP_POSLASTICE:
	 * ServerController.getInstance().addTipPoslastice((TipPoslastice)
	 * request.getData()); break; case Operation.ADD_RACUN:
	 * ServerController.getInstance().addRacun((Racun) request.getData()); break;
	 * case Operation.DELETE_ADMINISTRATOR:
	 * ServerController.getInstance().deleteAdministrator((Administrator)
	 * request.getData()); break; case Operation.DELETE_TIP_POSLASTICE:
	 * ServerController.getInstance().deleteTipPoslastice((TipPoslastice)
	 * request.getData()); break; case Operation.DELETE_POSLASTICA:
	 * ServerController.getInstance().deletePoslastica((Poslastica)
	 * request.getData()); break; case Operation.UPDATE_ADMINISTRATOR:
	 * ServerController.getInstance().updateAdministrator((Administrator)
	 * request.getData()); break; case Operation.UPDATE_TIP_POSLASTICE:
	 * ServerController.getInstance().updateTipPoslastice((TipPoslastice)
	 * request.getData()); break; case Operation.UPDATE_POSLASTICA:
	 * ServerController.getInstance().updatePoslastica((Poslastica)
	 * request.getData()); break; case Operation.GET_ALL_ADMINISTRATOR:
	 * response.setData(ServerController.getInstance().getAllAdministrator());
	 * break; case Operation.GET_ALL_RACUN:
	 * response.setData(ServerController.getInstance().getAllRacun((Administrator)
	 * request.getData())); break; case Operation.GET_ALL_POSLASTICA:
	 * response.setData(ServerController.getInstance().getAllPoslastica((
	 * TipPoslastice) request.getData())); break; case
	 * Operation.GET_ALL_TIP_POSLASTICE:
	 * response.setData(ServerController.getInstance().getAllTipPoslastice());
	 * break; case Operation.LOGIN: Administrator administrator = (Administrator)
	 * request.getData(); Administrator a =
	 * ServerController.getInstance().login(administrator); response.setData(a);
	 * break; case Operation.LOGOUT: Administrator ulogovani = (Administrator)
	 * request.getData(); ServerController.getInstance().logout(ulogovani); break;
	 * default: return null; } } catch (Exception e) {
	 * response.setResponseStatus(ResponseStatus.Error); response.setException(e); }
	 * return response; }
	 */
}
