package thread;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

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

	ThreadClient(Socket socket) {
		this.socket = socket;
	}

	@Override
	public void run() {
		try {
			while (!socket.isClosed()) {
				ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
				Request request = (Request) in.readObject();
				Response response = handleRequest(request);
				ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
				out.writeObject(response);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private Response handleRequest(Request request) {
		Response response = new Response(null, null, ResponseStatus.Success);
		try {
			switch (request.getOperation()) {
			case Operation.ADD_ADMINISTRATOR:
				ServerController.getInstance().addAdministrator((Administrator) request.getData());
				break;
			case Operation.ADD_POSLASTICA:
				ServerController.getInstance().addPoslastica((Poslastica) request.getData());
				break;
			case Operation.ADD_TIP_POSLASTICE:
				ServerController.getInstance().addTipPoslastice((TipPoslastice) request.getData());
				break;
			case Operation.ADD_RACUN:
				ServerController.getInstance().addRacun((Racun) request.getData());
				break;
			case Operation.DELETE_ADMINISTRATOR:
				ServerController.getInstance().deleteAdministrator((Administrator) request.getData());
				break;
			case Operation.DELETE_TIP_POSLASTICE:
				ServerController.getInstance().deleteTipPoslastice((TipPoslastice) request.getData());
				break;
			case Operation.DELETE_POSLASTICA:
				ServerController.getInstance().deletePoslastica((Poslastica) request.getData());
				break;
			case Operation.UPDATE_ADMINISTRATOR:
				ServerController.getInstance().updateAdministrator((Administrator) request.getData());
				break;
			case Operation.UPDATE_TIP_POSLASTICE:
				ServerController.getInstance().updateTipPoslastice((TipPoslastice) request.getData());
				break;
			case Operation.UPDATE_POSLASTICA:
				ServerController.getInstance().updatePoslastica((Poslastica) request.getData());
				break;
			case Operation.GET_ALL_ADMINISTRATOR:
				response.setData(ServerController.getInstance().getAllAdministrator());
				break;
			case Operation.GET_ALL_RACUN:
				response.setData(ServerController.getInstance().getAllRacun((Administrator) request.getData()));
				break;
			case Operation.GET_ALL_POSLASTICA:
				response.setData(ServerController.getInstance().getAllPoslastica((TipPoslastice) request.getData()));
				break;
			case Operation.GET_ALL_TIP_POSLASTICE:
				response.setData(ServerController.getInstance().getAllTipPoslastice());
				break;
			case Operation.LOGIN:
				Administrator administrator = (Administrator) request.getData();
				Administrator a = ServerController.getInstance().login(administrator);
				response.setData(a);
				break;
			case Operation.LOGOUT:
				Administrator ulogovani = (Administrator) request.getData();
				ServerController.getInstance().logout(ulogovani);
				break;
			default:
				return null;
			}
		} catch (Exception e) {
			response.setResponseStatus(ResponseStatus.Error);
			response.setException(e);
		}
		return response;
	}

}
