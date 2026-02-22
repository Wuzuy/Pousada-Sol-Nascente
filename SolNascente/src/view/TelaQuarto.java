package view;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import dao.QuartoDAO;
import model.Quarto;

public class TelaQuarto extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtId;
	private JTextField txtNumero;
	private JTextField txtTipo;
	private JTextField txtValor;
	private JComboBox<String> cbStatus;
	private JButton btnSalvar;
	private JButton btnAlterar;
	private JButton btnExcluir;
	private JButton btnConsultar;
	private JButton btnLimpar;
	private JButton btnVoltar;

	public TelaQuarto() {
		setTitle("Pousada Sol Nascente - Cadastro de Quartos");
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
		txtId.setEnabled(false);
		txtId.setEditable(false);
		txtId.setBounds(90, 20, 50, 25);
		contentPane.add(txtId);
		txtId.setColumns(10);

		JLabel lblNumero = new JLabel("Número:");
		lblNumero.setBounds(20, 60, 60, 25);
		contentPane.add(lblNumero);

		txtNumero = new JTextField();
		txtNumero.setBounds(90, 60, 100, 25);
		contentPane.add(txtNumero);
		txtNumero.setColumns(10);

		JLabel lblTipo = new JLabel("Tipo:");
		lblTipo.setBounds(20, 100, 50, 25);
		contentPane.add(lblTipo);

		txtTipo = new JTextField();
		txtTipo.setBounds(90, 100, 200, 25);
		contentPane.add(txtTipo);
		txtTipo.setColumns(10);

		JLabel lblValor = new JLabel("Valor:");
		lblValor.setBounds(20, 140, 50, 25);
		contentPane.add(lblValor);

		txtValor = new JTextField();
		txtValor.setBounds(90, 140, 100, 25);
		contentPane.add(txtValor);
		txtValor.setColumns(10);

		JLabel lblStatus = new JLabel("Status:");
		lblStatus.setBounds(20, 180, 50, 25);
		contentPane.add(lblStatus);

		cbStatus = new JComboBox<>(new String[] { "disponível", "ocupado", "manutenção" });
		cbStatus.setBounds(90, 180, 150, 25);
		contentPane.add(cbStatus);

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
		txtNumero.setText("");
		txtTipo.setText("");
		txtValor.setText("");
		cbStatus.setSelectedIndex(0);
	}

	private boolean validarCampos(String numeroStr, String tipo, String valorStr) {
		if (numeroStr.isEmpty() || valorStr.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Número e Valor são obrigatórios!", "Erro", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if (tipo.length() > 50) {
			JOptionPane.showMessageDialog(this, "Tamanho máximo do Tipo é 50 caracteres.", "Erro",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		return true;
	}

	private boolean idExiste(int id) {
		for (Quarto q : new QuartoDAO().consultar()) {
			if (q.getId() == id) {
				return true;
			}
		}
		return false;
	}

	private boolean numeroExiste(int numero, int idIgnorado) {
		for (Quarto q : new QuartoDAO().consultar()) {
			if (q.getNumero() == numero && q.getId() != idIgnorado) {
				return true;
			}
		}
		return false;
	}

	private void salvar() {
		String numStr = txtNumero.getText().trim();
		String tipo = txtTipo.getText().trim();
		String valorStr = txtValor.getText().trim();

		if (!validarCampos(numStr, tipo, valorStr))
			return;

		try {
			int num = Integer.parseInt(numStr);

			if (numeroExiste(num, -1)) {
				JOptionPane.showMessageDialog(this, "Número de quarto já cadastrado!", "Erro",
						JOptionPane.ERROR_MESSAGE);
				return;
			}

			Quarto q = new Quarto();
			q.setNumero(num);
			q.setTipo(tipo);
			q.setValorDiaria(Double.parseDouble(valorStr.replace(",", ".")));
			q.setStatus(cbStatus.getSelectedItem().toString());

			new QuartoDAO().salvar(q);
			JOptionPane.showMessageDialog(this, "Quarto salvo!");
			limparCampos();
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Número e Valor devem ser numéricos.", "Erro",
					JOptionPane.ERROR_MESSAGE);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Erro ao salvar: " + ex.getMessage(), "Erro",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void consultar() {
		if (txtNumero.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Informe o Número do quarto para consultar.", "Aviso",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		try {
			int numBusca = Integer.parseInt(txtNumero.getText().trim());
			List<Quarto> lista = new QuartoDAO().consultar();
			boolean encontrado = false;

			for (Quarto q : lista) {
				if (q.getNumero() == numBusca) {
					txtId.setText(String.valueOf(q.getId()));
					txtTipo.setText(q.getTipo());
					txtValor.setText(String.valueOf(q.getValorDiaria()));
					cbStatus.setSelectedItem(q.getStatus());
					encontrado = true;
					break;
				}
			}

			if (!encontrado) {
				JOptionPane.showMessageDialog(this, "Quarto não encontrado.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Número do quarto deve ser numérico.", "Erro",
					JOptionPane.ERROR_MESSAGE);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Erro na consulta: " + ex.getMessage(), "Erro",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void alterar() {
		if (txtId.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Consulte primeiro para alterar.", "Aviso",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		String numStr = txtNumero.getText().trim();
		String tipo = txtTipo.getText().trim();
		String valorStr = txtValor.getText().trim();

		if (!validarCampos(numStr, tipo, valorStr))
			return;

		try {
			int id = Integer.parseInt(txtId.getText().trim());

			if (!idExiste(id)) {
				JOptionPane.showMessageDialog(this, "ID não encontrado!", "Erro", JOptionPane.ERROR_MESSAGE);
				return;
			}

			int num = Integer.parseInt(numStr);

			if (numeroExiste(num, id)) {
				JOptionPane.showMessageDialog(this, "Número de quarto já cadastrado!", "Erro",
						JOptionPane.ERROR_MESSAGE);
				return;
			}

			Quarto q = new Quarto();
			q.setId(id);
			q.setNumero(num);
			q.setTipo(tipo);
			q.setValorDiaria(Double.parseDouble(valorStr.replace(",", ".")));
			q.setStatus(cbStatus.getSelectedItem().toString());

			new QuartoDAO().alterar(q);
			JOptionPane.showMessageDialog(this, "Quarto alterado com sucesso!");
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "ID, Número e Valor devem ser numéricos.", "Erro",
					JOptionPane.ERROR_MESSAGE);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Erro ao alterar: " + ex.getMessage(), "Erro",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void excluir() {
		if (txtId.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Consulte primeiro para excluir.", "Aviso",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		try {
			int id = Integer.parseInt(txtId.getText().trim());

			if (!idExiste(id)) {
				JOptionPane.showMessageDialog(this, "ID não encontrado!", "Erro", JOptionPane.ERROR_MESSAGE);
				return;
			}

			new QuartoDAO().excluir(id);
			JOptionPane.showMessageDialog(this, "Quarto excluído!");
			limparCampos();
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "ID deve ser numérico.", "Erro", JOptionPane.ERROR_MESSAGE);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Erro ao excluir: " + ex.getMessage(), "Erro",
					JOptionPane.ERROR_MESSAGE);
		}
	}
}