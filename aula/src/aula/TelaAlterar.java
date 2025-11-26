package aula;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class TelaAlterar extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField tfCodigo;
	private JTextField tfDescricao;
	private JTextField tfPreco;
	private JTextField tfQuantidade;
	private JTextField tfValorTotal;

	private TelaArea telaArea;
	private JComboBox comboBox;
	private JFrame telaAnterior;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaAlterar frame = new TelaAlterar();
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
	public TelaAlterar() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 448, 303);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		tfCodigo = new JTextField();
		tfCodigo.setBounds(62, 26, 120, 20);
		contentPane.add(tfCodigo);
		tfCodigo.setColumns(10);
		
		JLabel lbCodigo = new JLabel("Codigo");
		lbCodigo.setBounds(10, 29, 33, 14);
		contentPane.add(lbCodigo);
		
		JLabel lbDescricao = new JLabel("Descriçao");
		lbDescricao.setBounds(6, 66, 56, 14);
		contentPane.add(lbDescricao);
		
		tfDescricao = new JTextField();
		tfDescricao.setBounds(62, 63, 120, 20);
		contentPane.add(tfDescricao);
		tfDescricao.setColumns(10);
		
		JLabel lbPreco = new JLabel("Preço");
		lbPreco.setBounds(240, 29, 27, 14);
		contentPane.add(lbPreco);
		
		tfPreco = new JTextField();
		tfPreco.setBounds(275, 26, 86, 20);
		contentPane.add(tfPreco);
		tfPreco.setColumns(10);
		
		JLabel lbQuantidade = new JLabel("Quantidade");
		lbQuantidade.setBounds(240, 66, 56, 14);
		contentPane.add(lbQuantidade);
		
		JLabel lblNewLabel = new JLabel("Forma de Pagamento");
		lblNewLabel.setBounds(37, 168, 102, 14);
		contentPane.add(lblNewLabel);
		
		tfQuantidade = new JTextField();
		tfQuantidade.setBounds(299, 63, 86, 20);
		contentPane.add(tfQuantidade);
		tfQuantidade.setColumns(10);
		
		JLabel lbValorTotal = new JLabel("Valor Total");
		lbValorTotal.setBounds(170, 105, 51, 14);
		contentPane.add(lbValorTotal);
		
		tfValorTotal = new JTextField();
		tfValorTotal.setBounds(157, 130, 86, 20);
		contentPane.add(tfValorTotal);
		tfValorTotal.setColumns(10);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"á vista", "cartão de credito", "cartão de debito"}));
		comboBox.setBounds(37, 186, 108, 20);
		contentPane.add(comboBox);
		
		JRadioButton rdbtnEstoqueSIM = new JRadioButton("Sim");
		rdbtnEstoqueSIM.setBounds(272, 185, 41, 23);
		contentPane.add(rdbtnEstoqueSIM);
		
		JRadioButton rdbtnEstoqueNAO = new JRadioButton("Não");
		rdbtnEstoqueNAO.setBounds(333, 185, 45, 23);
		contentPane.add(rdbtnEstoqueNAO);
		
		//cria os grupos para os RadioButtons
		ButtonGroup grupo = new ButtonGroup();
		grupo.add(rdbtnEstoqueSIM);
		grupo.add(rdbtnEstoqueNAO);
		
		JLabel lblEstoque = new JLabel("Produto em estoque?");
		lblEstoque.setBounds(275, 153, 127, 29);
		contentPane.add(lblEstoque);
		
		telaArea = new TelaArea();
		
		JButton btnCadastrar = new JButton("Cadastrar");
		btnCadastrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				//passar os textfild para a tela area 
				if(!tfCodigo.getText().isEmpty()) {
				   telaArea.taArea.append("Codigo: " + tfCodigo.getText() + "\n" );
				}
				
			    if(!tfDescricao.getText().isEmpty()) {
				   telaArea.taArea.append("Descrição: " + tfDescricao.getText() + "\n" );
				}
				
				if(!tfPreco.getText().isEmpty()) {
				   telaArea.taArea.append("Preço: " + tfPreco.getText() + "\n" );
				}
				
				if(!tfQuantidade.getText().isEmpty()) {
				   telaArea.taArea.append("Quantidade: " + tfQuantidade.getText() + "\n" );
			    }
			
				if(!tfValorTotal.getText().isEmpty()) {
					   telaArea.taArea.append("Valor Total: " + tfValorTotal.getText() + "\n" );
				}
				
				//passar os commboBox 
				//comboBox.isCursorSet("forma de pagamento" + comboBox.getToolTipText()+ "\n");
				
				
			
				//passar os radio button 
				if(!rdbtnEstoqueSIM.isSelected()) {
					   telaArea.taArea.append("Produto em estoque? : " + rdbtnEstoqueSIM.getText() + "\n" );
			    }
				
				if(!rdbtnEstoqueNAO.isSelected()) {
					   telaArea.taArea.append("Produto em estoque? : " + rdbtnEstoqueNAO.getText() + "\n" );
				}
				
				telaArea.setVisible(true);
				
				
				
				
				//se o TextField do codigo  estiver vazio mostrar uma mensagem pedindo para inserir o codigo do produto 
				if(tfCodigo.getText().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Favor inserir o codigo do produto.");
				}
				
				
				//se o TextField da descriçao estiver vazio mostrar uma mensagem pedindo para inserir o descriçao do produto
				if(tfDescricao.getText().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Favor inserira a descriçao do produto.");
				}
				
				
				//se o TextField do preço   estiver vazio mostrar uma mensagem pedindo para inserir o preco  do produto
				if(tfPreco.getText().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Favor inserir o preço do produto.");
				}
				
				
				//se o TextField do quantidade  estiver vazio mostrar uma mensagem pedindo para inserir a quantidade  do produto
				if(tfQuantidade.getText().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Favor inserir a quantidade do produto.");
				}
				
				
				//se o TextField do valor  estiver vazio mostrar uma mensagem pedindo para inserir o valor total 
				if(tfValorTotal.getText().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Favor inserir o valor total.");
				}
				
				
				

			}
		});

	}

}
