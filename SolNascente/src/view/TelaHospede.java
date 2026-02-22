package view;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import dao.HospedeDAO;
import model.Hospede;

public class TelaHospede extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtId;
	private JTextField txtNome;
	private JTextField txtCpf;
	private JTextField txtTelefone;
	private JButton btnSalvar;
	private JButton btnAlterar;
	private JButton btnExcluir;
	private JButton btnConsultar;
	private JButton btnLimpar;
	private JButton btnVoltar;

	public TelaHospede() {
		setTitle("Pousada Sol Nascente - Cadastro de Hóspedes");
		setIconImage(new ImageIcon(getClass().getResource("/images/logo.png")).getImage());
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 600, 280);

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
		txtId.setBounds(80, 20, 50, 25);
		contentPane.add(txtId);
		txtId.setColumns(10);

		JLabel lblNome = new JLabel("Nome:");
		lblNome.setBounds(20, 60, 50, 25);
		contentPane.add(lblNome);

		txtNome = new JTextField();
		txtNome.setBounds(80, 60, 250, 25);
		contentPane.add(txtNome);
		txtNome.setColumns(10);

		JLabel lblCpf = new JLabel("CPF:");
		lblCpf.setBounds(20, 100, 50, 25);
		contentPane.add(lblCpf);

		txtCpf = new JTextField();
		txtCpf.setBounds(80, 100, 150, 25);
		contentPane.add(txtCpf);
		txtCpf.setColumns(10);

		JLabel lblTelefone = new JLabel("Telefone:");
		lblTelefone.setBounds(20, 140, 60, 25);
		contentPane.add(lblTelefone);

		txtTelefone = new JTextField();
		txtTelefone.setBounds(80, 140, 150, 25);
		contentPane.add(txtTelefone);
		txtTelefone.setColumns(10);

		btnSalvar = new JButton("Salvar");
		btnSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				salvar();
			}
		});
		btnSalvar.setBounds(20, 190, 80, 25);
		contentPane.add(btnSalvar);

		btnAlterar = new JButton("Alterar");
		btnAlterar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				alterar();
			}
		});
		btnAlterar.setBounds(110, 190, 80, 25);
		contentPane.add(btnAlterar);

		btnExcluir = new JButton("Excluir");
		btnExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				excluir();
			}
		});
		btnExcluir.setBounds(200, 190, 80, 25);
		contentPane.add(btnExcluir);

		btnConsultar = new JButton("Consultar");
		btnConsultar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				consultar();
			}
		});
		btnConsultar.setBounds(290, 190, 90, 25);
		contentPane.add(btnConsultar);

		btnLimpar = new JButton("Limpar");
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limparCampos();
			}
		});
		btnLimpar.setBounds(390, 190, 80, 25);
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
		btnVoltar.setBounds(480, 190, 80, 25);
		contentPane.add(btnVoltar);
	}

	private void limparCampos() {
		txtId.setText("");
		txtNome.setText("");
		txtCpf.setText("");
		txtTelefone.setText("");
	}

	private boolean validarCampos(String nome, String cpf, String telefone) {
		if (nome.isEmpty() || cpf.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Nome e CPF são obrigatórios!", "Erro", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if (nome.length() > 100 || cpf.length() > 14 || telefone.length() > 20) {
			JOptionPane.showMessageDialog(this, "Tamanho máximo excedido.\nNome: 100\nCPF: 14\nTelefone: 20", "Erro",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		return true;
	}

	private boolean idExiste(int id) {
		for (Hospede h : new HospedeDAO().consultar()) {
			if (h.getId() == id) {
				return true;
			}
		}
		return false;
	}

	private boolean cpfExiste(String cpf, int idIgnorado) {
		for (Hospede h : new HospedeDAO().consultar()) {
			if (h.getCpf().equals(cpf) && h.getId() != idIgnorado) {
				return true;
			}
		}
		return false;
	}

	private void salvar() {
		String nome = txtNome.getText().trim();
		String cpf = txtCpf.getText().trim();
		String telefone = txtTelefone.getText().trim();

		if (!validarCampos(nome, cpf, telefone))
			return;

		try {
			if (cpfExiste(cpf, -1)) {
				JOptionPane.showMessageDialog(this, "CPF já cadastrado no sistema!", "Erro", JOptionPane.ERROR_MESSAGE);
				return;
			}

			Hospede h = new Hospede();
			h.setNome(nome);
			h.setCpf(cpf);
			h.setTelefone(telefone);

			new HospedeDAO().salvar(h);
			JOptionPane.showMessageDialog(this, "Hóspede salvo!");
			limparCampos();
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Erro ao salvar: " + ex.getMessage(), "Erro",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void consultar() {
		if (txtCpf.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Informe o CPF para consultar.", "Aviso", JOptionPane.WARNING_MESSAGE);
			return;
		}

		try {
			String cpfBusca = txtCpf.getText().trim();
			List<Hospede> lista = new HospedeDAO().consultar();
			boolean encontrado = false;

			for (Hospede h : lista) {
				if (h.getCpf().equals(cpfBusca)) {
					txtId.setText(String.valueOf(h.getId()));
					txtNome.setText(h.getNome());
					txtTelefone.setText(h.getTelefone());
					encontrado = true;
					break;
				}
			}

			if (!encontrado) {
				JOptionPane.showMessageDialog(this, "Hóspede não encontrado.", "Aviso",
						JOptionPane.INFORMATION_MESSAGE);
			}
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

		String nome = txtNome.getText().trim();
		String cpf = txtCpf.getText().trim();
		String telefone = txtTelefone.getText().trim();

		if (!validarCampos(nome, cpf, telefone))
			return;

		try {
			int id = Integer.parseInt(txtId.getText().trim());

			if (!idExiste(id)) {
				JOptionPane.showMessageDialog(this, "ID não encontrado!", "Erro", JOptionPane.ERROR_MESSAGE);
				return;
			}

			if (cpfExiste(cpf, id)) {
				JOptionPane.showMessageDialog(this, "CPF já cadastrado no sistema!", "Erro", JOptionPane.ERROR_MESSAGE);
				return;
			}

			Hospede h = new Hospede();
			h.setId(id);
			h.setNome(nome);
			h.setCpf(cpf);
			h.setTelefone(telefone);

			new HospedeDAO().alterar(h);
			JOptionPane.showMessageDialog(this, "Hóspede alterado com sucesso!");
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "ID deve ser numérico.", "Erro", JOptionPane.ERROR_MESSAGE);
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

			new HospedeDAO().excluir(id);
			JOptionPane.showMessageDialog(this, "Hóspede excluído!");
			limparCampos();
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "ID deve ser numérico.", "Erro", JOptionPane.ERROR_MESSAGE);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Erro ao excluir: " + ex.getMessage(), "Erro",
					JOptionPane.ERROR_MESSAGE);
		}
	}
}