package aula;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TelaArea extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	protected JTextArea taArea;
	private JTable table;
	private JTable tabela;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaArea frame = new TelaArea();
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
	public TelaArea() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		taArea = new JTextArea();
		taArea.setBounds(24, 11, 383, 184);
		contentPane.add(taArea);
		
		JButton btnFinalizarCadastro = new JButton("Finalizar Cadastro");
		btnFinalizarCadastro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//para ir pra tela finalizar 
				TelaCompra telaCompra = new TelaCompra();
				telaCompra.setVisible(true);
					
			}
		});
		btnFinalizarCadastro.setBounds(248, 206, 145, 28);
		contentPane.add(btnFinalizarCadastro);
		
		JButton btnAlterar = new JButton("Alterar");
		btnAlterar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//para voltar para tela 
				TelaCadastro telaCadastro = new TelaCadastro();
				telaCadastro.setVisible(true);
				
				
				
				
				
				
			}
		});
		btnAlterar.setBounds(49, 206, 136, 28);
		contentPane.add(btnAlterar);
		
		


	}
	
	public JTextArea getTaArea() {
		return taArea;
	}
}
