package view;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import dao.UsuarioDAO;

public class TelaLogin extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtLogin;
	private JPasswordField txtSenha;
	private JButton btnLogin;
	Font fontePadrao = new Font("Segoe UI", Font.PLAIN, 14);

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaLogin frame = new TelaLogin();
					frame.setLocationRelativeTo(null);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public TelaLogin() {
		setTitle("Pousada Sol Nascente - Login");
		setIconImage(new ImageIcon(getClass().getResource("/images/logo.png")).getImage());
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 350, 250);

		contentPane = new JPanel();
		contentPane.setBackground(new Color(235, 245, 250));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblLogin = new JLabel("Login:", new ImageIcon(getClass().getResource("/images/user.png")), SwingConstants.LEFT);
		lblLogin.setFont(fontePadrao);
		lblLogin.setBounds(40, 40, 80, 30);
		contentPane.add(lblLogin);

		txtLogin = new JTextField();
		txtLogin.setFont(fontePadrao);
		txtLogin.setBounds(120, 40, 160, 30);
		contentPane.add(txtLogin);
		txtLogin.setColumns(10);

		JLabel lblSenha = new JLabel("Senha:", new ImageIcon(getClass().getResource("/images/lock.png")), SwingConstants.LEFT);
		lblSenha.setFont(fontePadrao);
		lblSenha.setBounds(40, 90, 80, 30);
		contentPane.add(lblSenha);

		txtSenha = new JPasswordField();
		txtSenha.setFont(fontePadrao);
		txtSenha.setBounds(120, 90, 160, 30);
		contentPane.add(txtSenha);

		btnLogin = new JButton("Entrar");
		btnLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				autenticar();
			}
		});
		btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
		btnLogin.setBackground(new Color(0, 102, 204));
		btnLogin.setForeground(Color.WHITE);
		btnLogin.setFocusPainted(false);
		btnLogin.setBounds(120, 140, 160, 35);
		contentPane.add(btnLogin);
	}

	private void autenticar() {
		String login = txtLogin.getText();
		String senha = new String(txtSenha.getPassword());

		if (login.trim().isEmpty() || senha.trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Por favor, preencha o utilizador e a palavra-passe.");
			return;
		}

		UsuarioDAO dao = new UsuarioDAO();

		if (dao.autenticar(login, senha)) {
			this.dispose();
			TelaPrincipal principal = new TelaPrincipal();
			principal.setLocationRelativeTo(null);
			principal.setVisible(true);
		} else {
			JOptionPane.showMessageDialog(this, "Utilizador ou palavra-passe incorretos.");
		}
	}
}