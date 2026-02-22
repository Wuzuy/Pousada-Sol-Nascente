package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class TelaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	Font fontePadrao = new Font("Segoe UI", Font.PLAIN, 14);
	Font fonteMenu = new Font("Segoe UI", Font.BOLD, 14);

	public TelaPrincipal() {
		setTitle("Pousada Sol Nascente - Menu");
		setIconImage(new ImageIcon(getClass().getResource("/images/logo.png")).getImage());
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 600, 450);

		contentPane = new JPanel();
		contentPane.setBackground(new Color(235, 245, 250));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblTitulo = new JLabel("Pousada Sol Nascente", SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 32));
		lblTitulo.setForeground(new Color(20, 50, 80));
		lblTitulo.setBounds(0, 20, 600, 40);
		contentPane.add(lblTitulo);

		JLabel lblSubtitulo = new JLabel("Sistema de Gestão", SwingConstants.CENTER);
		lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblSubtitulo.setForeground(new Color(100, 100, 100));
		lblSubtitulo.setBounds(0, 60, 600, 30);
		contentPane.add(lblSubtitulo);

		JPanel separador = new JPanel();
		separador.setBackground(new Color(0, 102, 204));
		separador.setBounds(250, 95, 100, 2);
		contentPane.add(separador);

		JLabel lblLogo = new JLabel(new ImageIcon(getClass().getResource("/images/logo.png")));
		lblLogo.setBounds(172, 110, 256, 256);
		contentPane.add(lblLogo);

		JMenuBar menuBar = new JMenuBar();
		menuBar.setBackground(Color.WHITE);

		JMenu menuCadastros = new JMenu("Cadastros");
		menuCadastros.setFont(fonteMenu);

		JMenuItem itemHospedes = new JMenuItem("Hóspedes", new ImageIcon(getClass().getResource("/images/hospede.png")));
		itemHospedes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TelaHospede hospede = new TelaHospede();
				hospede.setLocationRelativeTo(null);
				hospede.setVisible(true);
				dispose();
			}
		});
		itemHospedes.setFont(fontePadrao);
		menuCadastros.add(itemHospedes);

		JMenuItem itemQuartos = new JMenuItem("Quartos", new ImageIcon(getClass().getResource("/images/quarto.png")));
		itemQuartos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TelaQuarto quarto = new TelaQuarto();
				quarto.setLocationRelativeTo(null);
				quarto.setVisible(true);
				dispose();
			}
		});
		itemQuartos.setFont(fontePadrao);
		menuCadastros.add(itemQuartos);

		JMenu menuOperacoes = new JMenu("Operações");
		menuOperacoes.setFont(fonteMenu);

		JMenuItem itemReservas = new JMenuItem("Reservas", new ImageIcon(getClass().getResource("/images/reserva.png")));
		itemReservas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TelaReserva reserva = new TelaReserva();
				reserva.setLocationRelativeTo(null);
				reserva.setVisible(true);
				dispose();
			}
		});
		itemReservas.setFont(fontePadrao);
		menuOperacoes.add(itemReservas);

		JMenu menuSistema = new JMenu("Sistema");
		menuSistema.setFont(fonteMenu);

		JMenuItem itemSair = new JMenuItem("Sair", new ImageIcon(getClass().getResource("/images/sair.png")));
		itemSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				TelaLogin login = new TelaLogin();
				login.setLocationRelativeTo(null);
				login.setVisible(true);
			}
		});
		itemSair.setFont(fontePadrao);
		menuSistema.add(itemSair);

		menuBar.add(menuCadastros);
		menuBar.add(menuOperacoes);
		menuBar.add(menuSistema);

		setJMenuBar(menuBar);
	}
}