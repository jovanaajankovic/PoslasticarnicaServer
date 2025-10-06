package forms;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class KonfiguracijaBaze extends JDialog {

	 private static final long serialVersionUID = 1L;
	    private final JPanel contentPanel = new JPanel();
	    private JLabel lblNazivBaze;
	    private JTextField txtNazivBaze;
	    private JTextField txtUsername;
	    private JPasswordField txtPassword;
	    private JButton btnSacuvaj;

	    /**
	     * Create the dialog.
	     */
	    public KonfiguracijaBaze() {
	        setTitle("Konfiguracija baze");
	        setLocationRelativeTo(null);
	        setBounds(100, 100, 450, 300);
	        getContentPane().setLayout(new BorderLayout());
	        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
	        getContentPane().add(contentPanel, BorderLayout.CENTER);
	        contentPanel.setLayout(null); // slobodan raspored, možemo koristiti setBounds
	        
	        lblNazivBaze = new JLabel("Naziv baze:");
	        lblNazivBaze.setBounds(20, 20, 100, 25);
	        contentPanel.add(lblNazivBaze);

	        txtNazivBaze = new JTextField();
	        txtNazivBaze.setBounds(130, 20, 250, 25);
	        contentPanel.add(txtNazivBaze);

	        JLabel lblUsername = new JLabel("Username:");
	        lblUsername.setBounds(20, 60, 100, 25);
	        contentPanel.add(lblUsername);

	        txtUsername = new JTextField();
	        txtUsername.setBounds(130, 60, 250, 25);
	        contentPanel.add(txtUsername);

	        JLabel lblPassword = new JLabel("Password:");
	        lblPassword.setBounds(20, 100, 100, 25);
	        contentPanel.add(lblPassword);

	        txtPassword = new JPasswordField();
	        txtPassword.setBounds(130, 100, 250, 25);
	        contentPanel.add(txtPassword);

	        JPanel buttonPane = new JPanel();
	        buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
	        getContentPane().add(buttonPane, BorderLayout.SOUTH);

	        btnSacuvaj = new JButton("Sacuvaj konfiguraciju");
	        btnSacuvaj.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                sacuvajKonfiguraciju();
	            }
	        });
	        buttonPane.add(btnSacuvaj);

	        popuniPolja();
	    }

	    private void popuniPolja() {
	        try {
	            Properties properties = new Properties();
	            properties.load(new FileInputStream("dbconfig.properties"));
	            String url = properties.getProperty("url");
	            String username = properties.getProperty("username");
	            String password = properties.getProperty("password");

	            txtNazivBaze.setText(url.substring(url.lastIndexOf("/") + 1));
	            txtUsername.setText(username);
	            txtPassword.setText(password);

	        } catch (FileNotFoundException ex) {
	            Logger.getLogger(KonfiguracijaBaze.class.getName()).log(Level.WARNING, "Konfiguracioni fajl nije pronadjen", ex);
	        } catch (IOException ex) {
	            Logger.getLogger(KonfiguracijaBaze.class.getName()).log(Level.SEVERE, null, ex);
	        }
	    }

	    private void sacuvajKonfiguraciju() {
	        try {
	            String nazivBaze = txtNazivBaze.getText();
	            String username = txtUsername.getText();
	            String password = String.valueOf(txtPassword.getPassword());

	            if (nazivBaze.isEmpty()) {
	                javax.swing.JOptionPane.showMessageDialog(this, "Morate uneti naziv baze!");
	                return;
	            }

	            Properties prop = new Properties();
	            FileOutputStream out = new FileOutputStream("dbconfig.properties");

	            prop.setProperty("url", "jdbc:mysql://localhost:3306/" + nazivBaze);
	            prop.setProperty("username", username);
	            prop.setProperty("password", password);

	            prop.store(out, null);
	            out.close();

	            javax.swing.JOptionPane.showMessageDialog(this, "Uspesno sacuvana konfiguracija.");
	            this.dispose();

	        } catch (IOException ex) {
	            Logger.getLogger(KonfiguracijaBaze.class.getName()).log(Level.SEVERE, null, ex);
	        }
	    }

	    /**
	     * Launch the dialog independently for testiranje
	     */
	    public static void main(String[] args) {
	        try {
	            KonfiguracijaBaze dialog = new KonfiguracijaBaze();
	            dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
	            dialog.setVisible(true);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
}
