package view;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import dao.ReservaDAO;
import model.Hospede;
import model.Quarto;
import model.Reserva;

public class TelaReserva extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtId;
	private JTextField txtHospedeCpf;
	private JTextField txtQuartoNum;
	private JTextField txtEntrada;
	private JTextField txtSaida;
	private JButton btnSalvar;
	private JButton btnAlterar;
	private JButton btnExcluir;
	private JButton btnConsultar;
	private JButton btnLimpar;
	private JButton btnVoltar;

	public TelaReserva() {
		setTitle("Pousada Sol Nascente - Registro de Reservas");
		setIconImage(new ImageIcon(getClass().getResource("/images/logo.png")).getImage());
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 600, 330);
		
		contentPane = new JPanel();
		contentPane.setBackground(new Color(220, 240, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		ImageIcon iconLogo = new ImageIcon(getClass().getResource("/images/logo.png"));
		Image imgLogo = iconLogo.getImage().getScaledInstance(128, 128, Image.SCALE_SMOOTH);
		JLabel lblLogo = new JLabel(new ImageIcon(imgLogo));
		lblLogo.setBounds(386, 40, 128, 128);
		contentPane.add(lblLogo);

		JLabel lblId = new JLabel("ID:");
		lblId.setBounds(20, 20, 50, 25);
		contentPane.add(lblId);

		txtId = new JTextField();
		txtId.setEditable(false);
		txtId.setBounds(160, 20, 50, 25);
		contentPane.add(txtId);
		txtId.setColumns(10);

		JLabel lblHospede = new JLabel("CPF Hóspede:");
		lblHospede.setBounds(20, 60, 100, 25);
		contentPane.add(lblHospede);

		txtHospedeCpf = new JTextField();
		txtHospedeCpf.setBounds(160, 60, 130, 25);
		contentPane.add(txtHospedeCpf);
		txtHospedeCpf.setColumns(10);

		JLabel lblQuarto = new JLabel("Nº Quarto:");
		lblQuarto.setBounds(20, 100, 100, 25);
		contentPane.add(lblQuarto);

		txtQuartoNum = new JTextField();
		txtQuartoNum.setBounds(160, 100, 100, 25);
		contentPane.add(txtQuartoNum);
		txtQuartoNum.setColumns(10);

		JLabel lblEntrada = new JLabel("Entrada (DD/MM/AAAA):");
		lblEntrada.setBounds(20, 140, 150, 25);
		contentPane.add(lblEntrada);

		txtEntrada = new JTextField();
		txtEntrada.setBounds(170, 140, 100, 25);
		contentPane.add(txtEntrada);
		txtEntrada.setColumns(10);

		JLabel lblSaida = new JLabel("Saída (DD/MM/AAAA):");
		lblSaida.setBounds(20, 180, 150, 25);
		contentPane.add(lblSaida);

		txtSaida = new JTextField();
		txtSaida.setBounds(170, 180, 100, 25);
		contentPane.add(txtSaida);
		txtSaida.setColumns(10);

		btnSalvar = new JButton("Salvar");
		btnSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				salvar();
			}
		});
		btnSalvar.setBounds(20, 240, 80, 25);
		contentPane.add(btnSalvar);

		btnAlterar = new JButton("Alterar");
		btnAlterar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				alterar();
			}
		});
		btnAlterar.setBounds(110, 240, 80, 25);
		contentPane.add(btnAlterar);

		btnExcluir = new JButton("Excluir");
		btnExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				excluir();
			}
		});
		btnExcluir.setBounds(200, 240, 80, 25);
		contentPane.add(btnExcluir);

		btnConsultar = new JButton("Consultar");
		btnConsultar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				consultar();
			}
		});
		btnConsultar.setBounds(290, 240, 90, 25);
		contentPane.add(btnConsultar);

		btnLimpar = new JButton("Limpar");
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limparCampos();
			}
		});
		btnLimpar.setBounds(390, 240, 80, 25);
		contentPane.add(btnLimpar);

		btnVoltar = new JButton("Voltar");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				TelaPrincipal principal = new TelaPrincipal();
				principal.setLocationRelativeTo(null);
				principal.setVisible(true);
			}
		});
		btnVoltar.setBounds(480, 240, 80, 25);
		contentPane.add(btnVoltar);
	}

	private void limparCampos() {
		txtId.setText("");
		txtHospedeCpf.setText("");
		txtQuartoNum.setText("");
		txtEntrada.setText("");
		txtSaida.setText("");
	}

	private boolean validarCamposStr(String cpf, String numQuarto, String entrada, String saida) {
		if (cpf.isEmpty() || numQuarto.isEmpty() || entrada.isEmpty() || saida.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Todos os campos (exceto ID) são obrigatórios!", "Erro", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		return true;
	}

	private Hospede buscarHospedePorCpf(String cpf) {
		for (Hospede h : new dao.HospedeDAO().consultar()) {
			if (h.getCpf().equals(cpf)) return h;
		}
		return null;
	}

	private Quarto buscarQuartoPorNumero(int numero) {
		for (Quarto q : new dao.QuartoDAO().consultar()) {
			if (q.getNumero() == numero) return q;
		}
		return null;
	}

	private Hospede buscarHospedePorId(int id) {
		for (Hospede h : new dao.HospedeDAO().consultar()) {
			if (h.getId() == id) return h;
		}
		return null;
	}

	private boolean idExiste(int id) {
		for (Reserva r : new ReservaDAO().consultar()) {
			if (r.getId() == id) {
				return true;
			}
		}
		return false;
	}

	private boolean reservaConflita(int quartoId, Date entrada, Date saida, int idIgnorado) {
		for (Reserva r : new ReservaDAO().consultar()) {
			if (r.getQuartoId() == quartoId && r.getId() != idIgnorado) {
				if (entrada.before(r.getDataSaida()) && saida.after(r.getDataEntrada())) {
					return true;
				}
			}
		}
		return false;
	}

	private void salvar() {
		String cpfStr = txtHospedeCpf.getText().trim();
		String quartoStr = txtQuartoNum.getText().trim();
		String entradaStr = txtEntrada.getText().trim();
		String saidaStr = txtSaida.getText().trim();

		if (!validarCamposStr(cpfStr, quartoStr, entradaStr, saidaStr)) return;

		try {
			DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			Date dataEnt = Date.valueOf(LocalDate.parse(entradaStr, fmt));
			Date dataSai = Date.valueOf(LocalDate.parse(saidaStr, fmt));

			if (!dataSai.after(dataEnt)) {
				JOptionPane.showMessageDialog(this, "A data de saída deve ser posterior à data de entrada!", "Erro", JOptionPane.ERROR_MESSAGE);
				return;
			}

			Hospede h = buscarHospedePorCpf(cpfStr);
			if (h == null) {
				JOptionPane.showMessageDialog(this, "Hóspede não encontrado com este CPF.", "Erro", JOptionPane.ERROR_MESSAGE);
				return;
			}

			Quarto q = buscarQuartoPorNumero(Integer.parseInt(quartoStr));
			if (q == null) {
				JOptionPane.showMessageDialog(this, "Quarto não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
				return;
			}

			if (reservaConflita(q.getId(), dataEnt, dataSai, -1)) {
				JOptionPane.showMessageDialog(this, "Reserva duplicada para este quarto nas mesmas datas.", "Erro", JOptionPane.ERROR_MESSAGE);
				return;
			}

			Reserva r = new Reserva();
			r.setHospedeId(h.getId());
			r.setQuartoId(q.getId());
			r.setDataEntrada(dataEnt);
			r.setDataSaida(dataSai);

			new ReservaDAO().salvar(r);
			
			q.setStatus("ocupado");
			new dao.QuartoDAO().alterar(q);

			JOptionPane.showMessageDialog(this, "Reserva salva com sucesso!");
			limparCampos();

		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Número do quarto deve ser inteiro.", "Erro", JOptionPane.ERROR_MESSAGE);
		} catch (DateTimeParseException ex) {
			JOptionPane.showMessageDialog(this, "Data inválida! Use DD/MM/AAAA.", "Erro", JOptionPane.ERROR_MESSAGE);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Erro ao salvar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void consultar() {
		String quartoStr = txtQuartoNum.getText().trim();
		String dataStr = txtEntrada.getText().trim();

		if (quartoStr.isEmpty() || dataStr.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Preencha o 'Nº Quarto' e a data de 'Entrada' para verificar a disponibilidade.", "Aviso", JOptionPane.WARNING_MESSAGE);
			return;
		}

		try {
			int numQuarto = Integer.parseInt(quartoStr);
			DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			Date dataAlvo = Date.valueOf(LocalDate.parse(dataStr, fmt));

			Quarto q = buscarQuartoPorNumero(numQuarto);
			if (q == null) {
				JOptionPane.showMessageDialog(this, "Quarto não encontrado no sistema.", "Erro", JOptionPane.ERROR_MESSAGE);
				return;
			}

			List<Reserva> lista = new ReservaDAO().consultar();
			boolean ocupado = false;

			for (Reserva r : lista) {
				if (r.getQuartoId() == q.getId()) {
					if (!dataAlvo.before(r.getDataEntrada()) && dataAlvo.before(r.getDataSaida())) {
						Hospede h = buscarHospedePorId(r.getHospedeId());

						txtId.setText(String.valueOf(r.getId()));
						txtHospedeCpf.setText(h != null ? h.getCpf() : "");
						txtEntrada.setText(r.getDataEntrada().toLocalDate().format(fmt));
						txtSaida.setText(r.getDataSaida().toLocalDate().format(fmt));

						JOptionPane.showMessageDialog(this, "Quarto OCUPADO nesta data pela reserva ID: " + r.getId(), "Disponibilidade", JOptionPane.INFORMATION_MESSAGE);
						ocupado = true;
						break;
					}
				}
			}

			if (!ocupado) {
				txtId.setText("");
				txtHospedeCpf.setText("");
				txtSaida.setText("");
				JOptionPane.showMessageDialog(this, "Quarto LIVRE para a data informada!", "Disponibilidade", JOptionPane.INFORMATION_MESSAGE);
			}

		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Número do quarto deve ser inteiro.", "Erro", JOptionPane.ERROR_MESSAGE);
		} catch (DateTimeParseException ex) {
			JOptionPane.showMessageDialog(this, "Data inválida! Use DD/MM/AAAA.", "Erro", JOptionPane.ERROR_MESSAGE);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Erro na consulta: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void alterar() {
		if (txtId.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Consulte primeiro para alterar.", "Aviso", JOptionPane.WARNING_MESSAGE);
			return;
		}

		String cpfStr = txtHospedeCpf.getText().trim();
		String quartoStr = txtQuartoNum.getText().trim();
		String entradaStr = txtEntrada.getText().trim();
		String saidaStr = txtSaida.getText().trim();

		if (!validarCamposStr(cpfStr, quartoStr, entradaStr, saidaStr)) return;

		try {
			int id = Integer.parseInt(txtId.getText().trim());

			if (!idExiste(id)) {
				JOptionPane.showMessageDialog(this, "ID não encontrado!", "Erro", JOptionPane.ERROR_MESSAGE);
				return;
			}

			DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			Date dataEnt = Date.valueOf(LocalDate.parse(entradaStr, fmt));
			Date dataSai = Date.valueOf(LocalDate.parse(saidaStr, fmt));

			if (!dataSai.after(dataEnt)) {
				JOptionPane.showMessageDialog(this, "A data de saída deve ser posterior à data de entrada!", "Erro", JOptionPane.ERROR_MESSAGE);
				return;
			}

			Hospede h = buscarHospedePorCpf(cpfStr);
			if (h == null) {
				JOptionPane.showMessageDialog(this, "Hóspede não encontrado com este CPF.", "Erro", JOptionPane.ERROR_MESSAGE);
				return;
			}

			Quarto q = buscarQuartoPorNumero(Integer.parseInt(quartoStr));
			if (q == null) {
				JOptionPane.showMessageDialog(this, "Quarto não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
				return;
			}

			if (reservaConflita(q.getId(), dataEnt, dataSai, id)) {
				JOptionPane.showMessageDialog(this, "Reserva duplicada para este quarto nas mesmas datas.", "Erro", JOptionPane.ERROR_MESSAGE);
				return;
			}

			Reserva r = new Reserva();
			r.setId(id);
			r.setHospedeId(h.getId());
			r.setQuartoId(q.getId());
			r.setDataEntrada(dataEnt);
			r.setDataSaida(dataSai);

			new ReservaDAO().alterar(r);
			JOptionPane.showMessageDialog(this, "Reserva alterada com sucesso!");
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "IDs devem ser numéricos.", "Erro", JOptionPane.ERROR_MESSAGE);
		} catch (DateTimeParseException ex) {
			JOptionPane.showMessageDialog(this, "Data inválida! Use DD/MM/AAAA.", "Erro", JOptionPane.ERROR_MESSAGE);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Erro ao alterar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void excluir() {
		if (txtId.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Consulte primeiro para excluir.", "Aviso", JOptionPane.WARNING_MESSAGE);
			return;
		}

		try {
			int id = Integer.parseInt(txtId.getText().trim());

			if (!idExiste(id)) {
				JOptionPane.showMessageDialog(this, "ID não encontrado!", "Erro", JOptionPane.ERROR_MESSAGE);
				return;
			}

			new ReservaDAO().excluir(id);
			JOptionPane.showMessageDialog(this, "Reserva excluída!");
			limparCampos();
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "ID deve ser numérico.", "Erro", JOptionPane.ERROR_MESSAGE);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Erro ao excluir: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
		}
	}
}