package aula;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public class TelaCompra extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private DefaultTableModel modeloTabela;
	private JTable table_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaCompra frame = new TelaCompra();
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
	public TelaCompra() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 11, 414, 116);
		contentPane.add(scrollPane);
		
		table = new JTable();
		scrollPane.setRowHeaderView(table);
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(10, 138, 414, 112);
		contentPane.add(scrollPane_1);
		
		table_1 = new JTable();
		scrollPane_1.setRowHeaderView(table_1);
		
		//escrever as variáveis para q ela apareça tabela de cima 
		modeloTabela = new DefaultTableModel(new Object[] {"codigo", "descriçao","preço","quantidade","valor und","pagamento",""}, 0 );
        
		table = new JTable(modeloTabela);//Modelo tabela
		
		//tabela2 
		modeloTabela = new DefaultTableModel(new Object[] {"valor und","pagamento",""}, 0 );
        
		table_1 = new JTable(modeloTabela);//Modelo tabela
		
		

	}

}
