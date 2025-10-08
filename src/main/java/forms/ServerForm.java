package forms;

import java.awt.EventQueue;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import thread.ThreadServer;

import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JMenu;
import javax.swing.JLabel;

public class ServerForm extends JFrame {

	private static final long serialVersionUID = 1L;

	private JPanel contentPane;
	private JLabel lblServerStatus;
	private JButton btnPokreni;
	private JButton btnUgasi;
	private ThreadServer threadServer;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ServerForm frame = new ServerForm();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public ServerForm() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 550, 350);
		setTitle("Serverska forma");
		setLocationRelativeTo(null);

		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		JMenu mnNewMenu = new JMenu("Konfiguracija baze");
		menuBar.add(mnNewMenu);

		JMenuItem miKonfiguracija = new JMenuItem("Izmeni konfiguraciju");
		mnNewMenu.add(miKonfiguracija);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);

		btnPokreni = new JButton("Pokreni server");
		btnPokreni.setBounds(49, 181, 152, 60);

		btnUgasi = new JButton("Ugasi server");
		btnUgasi.setBounds(318, 181, 152, 61);

		lblServerStatus = new JLabel("Server je ugasen.");
		lblServerStatus.setBounds(49, 111, 421, 45);
		contentPane.setLayout(null);
		contentPane.add(btnPokreni);
		contentPane.add(btnUgasi);
		contentPane.add(lblServerStatus);

		btnPokreni.setEnabled(true);
		btnUgasi.setEnabled(false);

		miKonfiguracija.addActionListener(e -> otvoriKonfiguraciju());
		btnPokreni.addActionListener(e -> pokreniServer());
		btnUgasi.addActionListener(e -> ugasiServer());

	}

	private void ugasiServer() {
		if (threadServer != null && threadServer.getServerSocket() != null
				&& threadServer.getServerSocket().isBound()) {
			try {
				threadServer.getServerSocket().close();
				JOptionPane.showMessageDialog(this, "Server je ugašen. Program će se zatvoriti.");
				System.exit(0);
			} catch (IOException ex) {
				Logger.getLogger(ServerForm.class.getName()).log(Level.SEVERE, null, ex);
			}
		}
	}

	private void pokreniServer() {
		if (threadServer == null || !threadServer.isAlive()) {
			threadServer = new ThreadServer();
			threadServer.start();
			lblServerStatus.setText("Server je pokrenut! Za gašenje pritisnite 'Ugasi server'.");
			btnPokreni.setEnabled(false);
			btnUgasi.setEnabled(true);
		}
	}

	private void otvoriKonfiguraciju() {
		KonfiguracijaBaze kb = new KonfiguracijaBaze();
		kb.setVisible(true);
	}
}
