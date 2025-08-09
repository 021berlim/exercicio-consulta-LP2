package Interface;

import java.awt.EventQueue;
import java.awt.FontMetrics;

import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import java.awt.Font;

import javax.swing.border.LineBorder;

import Util.Diversos;

import java.awt.Color;

import javax.swing.JButton;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.JTextArea;
import javax.swing.JScrollPane;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JCheckBox;
import javax.swing.border.TitledBorder;
import javax.swing.plaf.FontUIResource;
import javax.swing.plaf.basic.BasicComboBoxRenderer;

import Negocio.Consulta;
import Negocio.NPago;
import Negocio.Pago;
import Persistencia.Consultas;

import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;

import java.awt.Component;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

import java.awt.ComponentOrientation;

@SuppressWarnings("serial")
public class JFrmConsulta extends JFrame {

	private JPanel jContentPane;
	private JTextField jTxtNumero;
	private JTextField jTxtNome;
	private JTextField jTxtValorB;
    private JTextField jTxtMedico;
	private JFormattedTextField jFtdTxtData;
	private JComboBox<String> jCmbEspecial;
	private BasicComboBoxRenderer.UIResource uIResource;
	private JRadioButton jRdbManha;
    private JRadioButton jRdbTarde;	
	private JRadioButton jRdbNoite;
    private JSpinner jSpnDuracao;
    private final ButtonGroup buttonGroup = new ButtonGroup();
	private JLabel jLblValorF;
	private JTextArea jTxtARelatorio;
	private JButton jBtnIncluir;
	private JButton jBtnAlterar;
	private JButton jBtnExcluir;
	private JCheckBox jChkSim;
    private final String titulo;
    private Consultas cS;
       
   	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					JFrmConsulta frame = new JFrmConsulta();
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
	public JFrmConsulta() {
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent e) {
				carregaLista();
				limpar();				
			}
			@Override
			public void windowActivated(WindowEvent arg0) {
				jTxtNome.requestFocusInWindow();
			}
		});
		titulo = "Cadastrar consulta";
		
		cS = new Consultas(); //instanciando o objeto a classe
		
		setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		centralizarTitulo();
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 669, 451);
		jContentPane = new JPanel();
		jContentPane.setBorder(new LineBorder(new Color(0, 0, 0), 2));
		jContentPane.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		setContentPane(jContentPane);
		jContentPane.setLayout(null);
		
		JLabel jLblEspecialidade = new JLabel("Especialidade");
		jLblEspecialidade.setHorizontalAlignment(SwingConstants.RIGHT);
		jLblEspecialidade.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jLblEspecialidade.setBounds(218, 28, 113, 15);
		jContentPane.add(jLblEspecialidade);
		
		JLabel jLblNumero = new JLabel("N�mero");
		jLblNumero.setHorizontalAlignment(SwingConstants.RIGHT);
		jLblNumero.setBounds(33, 28, 70, 15);
		jLblNumero.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jContentPane.add(jLblNumero);
		
		jTxtNumero = new JTextField();
		jTxtNumero.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
			  busca();
			}  
		});
		jTxtNumero.setBounds(121, 20, 91, 27);
		jTxtNumero.setBorder(new LineBorder(new Color(0, 0, 0), 2, true));
		jTxtNumero.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jTxtNumero.setHorizontalAlignment(SwingConstants.CENTER);
		jContentPane.add(jTxtNumero);
		jTxtNumero.setColumns(10);
		
		JLabel jLblNome = new JLabel("Nome");
		jLblNome.setBounds(33, 63, 70, 15);
		jLblNome.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jLblNome.setHorizontalAlignment(SwingConstants.RIGHT);
		jContentPane.add(jLblNome);
		
		jTxtNome = new JTextField();
		jTxtNome.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				jTxtNome.setText(jTxtNome.getText().toUpperCase());
			}
		});
		jTxtNome.setBounds(121, 55, 383, 31);
		jTxtNome.setHorizontalAlignment(SwingConstants.CENTER);
		jTxtNome.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jTxtNome.setColumns(10);
		jTxtNome.setBorder(new LineBorder(new Color(0, 0, 0), 2, true));
		jContentPane.add(jTxtNome);
		
		JLabel jLblValorB = new JLabel("Valor b\u00E1sico R$");
		jLblValorB.setBounds(209, 205, 138, 25);
		jLblValorB.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jLblValorB.setHorizontalAlignment(SwingConstants.CENTER);
		jContentPane.add(jLblValorB);
		
		JLabel jLblValF = new JLabel("Valor final");
		jLblValF.setBounds(436, 205, 94, 25);
		jLblValF.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jLblValF.setHorizontalAlignment(SwingConstants.CENTER);
		jContentPane.add(jLblValF);
		
		jLblValorF = new JLabel("");
		jLblValorF.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jLblValorF.setBounds(535, 205, 94, 25);
		jLblValorF.setHorizontalAlignment(SwingConstants.CENTER);
		jLblValorF.setBorder(new LineBorder(new Color(0, 0, 0), 2, true));
		jContentPane.add(jLblValorF);
		
		JPanel jPnlBotoes = new JPanel();
		jPnlBotoes.setBounds(24, 242, 612, 52);
		jPnlBotoes.setBorder(new LineBorder(new Color(0, 0, 0), 2, true));
		jContentPane.add(jPnlBotoes);
		jPnlBotoes.setLayout(null);
		
		jBtnIncluir = new JButton("Incluir");
		jBtnIncluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cadastrarDados('I');	
			}
		});
		jBtnIncluir.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jBtnIncluir.setBounds(12, 12, 84, 25);
		jPnlBotoes.add(jBtnIncluir);
		
		JButton jBtnLimpar = new JButton("Limpar");
		jBtnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			  limpar();	
			}
		});
		jBtnLimpar.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jBtnLimpar.setBounds(295, 12, 84, 25);
		jPnlBotoes.add(jBtnLimpar);
		JButton jBtnSair = new JButton("Sair");
		jBtnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (Diversos.confirmar("Deseja finalizar", titulo))
					System.exit(0);	 
			}
		});
		jBtnSair.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jBtnSair.setBounds(513, 12, 74, 25);
		jPnlBotoes.add(jBtnSair);
		
		JButton jBtnRelatorio = new JButton("Relat\u00F3rio");
		jBtnRelatorio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				relatorioGeral();
			}
		});
		jBtnRelatorio.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jBtnRelatorio.setBounds(394, 12, 100, 25);
		jPnlBotoes.add(jBtnRelatorio);
		
		jBtnAlterar = new JButton("Alterar");
		jBtnAlterar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cadastrarDados('A');	
			}
		});
		jBtnAlterar.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jBtnAlterar.setBounds(103, 12, 84, 25);
		jPnlBotoes.add(jBtnAlterar);
		
		jBtnExcluir = new JButton("Excluir");
		jBtnExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (Diversos.confirmar("Deseja remover",titulo))
					cadastrarDados('E');	
			}
		});
		jBtnExcluir.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jBtnExcluir.setBounds(199, 12, 82, 25);
		jPnlBotoes.add(jBtnExcluir);
		
		JPanel jPnlPago = new JPanel();
	    jPnlPago.setBorder(new TitledBorder(new LineBorder(new Color(0, 0, 0), 2), 
	 				"Pago", TitledBorder.CENTER, TitledBorder.TOP,
	 				 new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13), null));
		//jPnlPago.setFont(jPnlPago.getFont().deriveFont(jPnlPago.getFont().getSize() + 2f));
		jPnlPago.setBounds(524, 136, 105, 57);
		jContentPane.add(jPnlPago);
		jPnlPago.setLayout(null);
		
		jChkSim = new JCheckBox("Sim");
		jChkSim.setHorizontalTextPosition(SwingConstants.LEFT);
		jChkSim.setBounds(21, 19, 65, 25);
		jChkSim.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jPnlPago.add(jChkSim);
				
		jCmbEspecial = new JComboBox<String>();
		jCmbEspecial.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jCmbEspecial.setBorder(new LineBorder(new Color(0, 0, 0), 2, true));
		jCmbEspecial.setBounds(349, 22, 287, 27);
		uIResource = new BasicComboBoxRenderer.UIResource();
		uIResource.setHorizontalAlignment(SwingConstants.CENTER);
		jCmbEspecial.setRenderer(uIResource);
		jContentPane.add(jCmbEspecial);
		
		JPanel jPnlTurno = new JPanel();
		jPnlTurno.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
	    jPnlTurno.setBorder(new TitledBorder(new LineBorder(new Color(0, 0, 0), 2), 
	 				"Turno", TitledBorder.CENTER, TitledBorder.TOP,
	 				 new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13), null));
		jPnlTurno.setBounds(46, 136, 411, 57);
		jContentPane.add(jPnlTurno);
		jPnlTurno.setLayout(null);
		
		jRdbManha = new JRadioButton("Manh\u00E3");
		buttonGroup.add(jRdbManha);
		jRdbManha.setHorizontalAlignment(SwingConstants.CENTER);
		jRdbManha.setBounds(55, 22, 74, 25);
		jRdbManha.setHorizontalTextPosition(SwingConstants.LEFT);
		jRdbManha.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jPnlTurno.add(jRdbManha);
		
		jRdbTarde = new JRadioButton("Tarde");
		buttonGroup.add(jRdbTarde);
		jRdbTarde.setHorizontalAlignment(SwingConstants.CENTER);
		jRdbTarde.setBounds(173, 22, 67, 25);
		jRdbTarde.setHorizontalTextPosition(SwingConstants.LEFT);
		jRdbTarde.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jPnlTurno.add(jRdbTarde);
		
		jRdbNoite = new JRadioButton("Noite");
		buttonGroup.add(jRdbNoite);
		jRdbNoite.setHorizontalAlignment(SwingConstants.CENTER);
		jRdbNoite.setBounds(306, 22, 88, 25);
		jRdbNoite.setAlignmentX(Component.CENTER_ALIGNMENT);
		jRdbNoite.setHorizontalTextPosition(SwingConstants.LEFT);
		jRdbNoite.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jPnlTurno.add(jRdbNoite);
		
		JScrollPane jScrlPRelatorio = new JScrollPane();
		jScrlPRelatorio.setBounds(24, 306, 612, 89);
		jContentPane.add(jScrlPRelatorio);
		
		jTxtARelatorio = new JTextArea();
		jTxtARelatorio.setLineWrap(true);
		jTxtARelatorio.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jTxtARelatorio.setBorder(new LineBorder(new Color(0, 0, 0), 2, true));
		jScrlPRelatorio.setViewportView(jTxtARelatorio);
		
		jFtdTxtData = new JFormattedTextField();
		jFtdTxtData.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jFtdTxtData.setHorizontalAlignment(SwingConstants.CENTER);
		jFtdTxtData.setBorder(new LineBorder(new Color(0, 0, 0), 2, true));
		jFtdTxtData.setBounds(94, 204, 91, 27);
		jContentPane.add(jFtdTxtData);
		
		JLabel jLblData = new JLabel("Data");
		jLblData.setHorizontalTextPosition(SwingConstants.CENTER);
		jLblData.setHorizontalAlignment(SwingConstants.CENTER);
		jLblData.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jLblData.setBounds(36, 204, 55, 27);
		jContentPane.add(jLblData);
		
		jFtdTxtData.setFormatterFactory(Diversos.FormatoMascara(titulo, 0));
		
		jTxtValorB = new JTextField();
		jTxtValorB.setHorizontalAlignment(SwingConstants.CENTER);
		jTxtValorB.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jTxtValorB.setColumns(10);
		jTxtValorB.setBorder(new LineBorder(new Color(0, 0, 0), 2, true));
		jTxtValorB.setBounds(348, 205, 70, 25);
		jContentPane.add(jTxtValorB);
		
		JLabel jLblMedico = new JLabel("M\u00E9dico");
		jLblMedico.setHorizontalAlignment(SwingConstants.RIGHT);
		jLblMedico.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jLblMedico.setBounds(33, 105, 70, 15);
		jContentPane.add(jLblMedico);
		
		jTxtMedico = new JTextField();
		jTxtMedico.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				jTxtMedico.setText(jTxtMedico.getText().toUpperCase());	
			}
		});
		jTxtMedico.setHorizontalAlignment(SwingConstants.CENTER);
		jTxtMedico.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jTxtMedico.setColumns(10);
		jTxtMedico.setBorder(new LineBorder(new Color(0, 0, 0), 2, true));
		jTxtMedico.setBounds(121, 97, 383, 31);
		jContentPane.add(jTxtMedico);
		
		
		JPanel jPnlDuracao = new JPanel();
		jPnlDuracao.setBorder(new LineBorder(new Color(0, 0, 0), 2));
		jPnlDuracao.setLayout(null);
		jPnlDuracao.setBounds(514, 63, 122, 62);
	    jPnlDuracao.setBorder(new TitledBorder(new LineBorder(new Color(0, 0, 0), 2), 
	 				"Duracao", TitledBorder.CENTER, TitledBorder.TOP,
	 				 new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13), null));
		jContentPane.add(jPnlDuracao);
		
		jSpnDuracao = new JSpinner();
		jSpnDuracao.setFont(new Font("DejaVu Sans", Font.BOLD | Font.ITALIC, 13));
		jSpnDuracao.setBorder(new LineBorder(new Color(0, 0, 0), 2));
		jSpnDuracao.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
		jSpnDuracao.setBounds(34, 24, 49, 27);
		JComponent editorD = jSpnDuracao.getEditor();
		JSpinner.DefaultEditor spinnerEditorD = (JSpinner.DefaultEditor)editorD;
	    spinnerEditorD.getTextField().setHorizontalAlignment(JTextField.CENTER);
		spinnerEditorD.getTextField().setBackground(Color.WHITE);
		jPnlDuracao.add(jSpnDuracao);
		
		setResizable(false);
		setLocationRelativeTo(null); //centraliza o formul�rio
		
		 try {
             UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
             UIManager.put("OptionPane.messageFont", 
                     new FontUIResource(new Font("ARIAL BLACK", Font.BOLD + Font.ITALIC, 13)));
             UIManager.put("OptionPane.messageForeground", Color.BLUE);
         } catch (ClassNotFoundException | InstantiationException | IllegalAccessException |
                 UnsupportedLookAndFeelException ex) {
            Logger.getLogger(JFrmConsulta.class.getName()).log(Level.SEVERE, null, ex);
          } 
	}
	
	private void limpar() {
		JTextField txt[] = {jTxtNumero, jTxtNome, jTxtMedico, jTxtValorB};	
		for (JTextField t : txt)
			t.setText("");
		jLblValorF.setText("");
		jFtdTxtData.setText("");
		jCmbEspecial.setSelectedIndex(-1);
		buttonGroup.clearSelection();
		jChkSim.setSelected(false);
		jSpnDuracao.setValue(1);
		jTxtNumero.setEditable(true);
		jTxtARelatorio.setText("");
		JButton btn[] = {jBtnIncluir, jBtnAlterar, jBtnExcluir}; 
		for (JButton b : btn)
		   b.setEnabled(false);
		jTxtNome.requestFocusInWindow();
	}
	
	private void carregaLista() {
		  String especial [] = {"Cardiologia", "Dermatologia",  "Endocrinologia", "Neurocirurgia", 
                "Otorrinolaringologista", "Pediatria"};

		  for (String e : especial)
			    jCmbEspecial.addItem(e);		   	
	}
	
	private void relatorioGeral()
	{
		limpar();
		jTxtARelatorio.setText(cS.relatorioGeral());
    }
	
	private void carregaObjetos(Consulta c)
	{
		jTxtNumero.setText(String.valueOf(c.getNumero()));
		jTxtNome.setText(c.getNome());
		jCmbEspecial.setSelectedItem(c.getEspecial());
		jTxtMedico.setText(c.getMedico());
		jFtdTxtData.setText(c.getData());
		jSpnDuracao.setValue(c.getDuracao());
		
		switch(c.getTurno())
		{
			case 'M': jRdbManha.setSelected(true); break;
			case 'T': jRdbTarde.setSelected(true); break;
			case 'N': jRdbNoite.setSelected(true); break;
		}
		
		jTxtValorB.setText(Diversos.doisDigitos(0).format(c.getValorB()));
		jLblValorF.setText(Diversos.doisDigitos(1).format(c.valorF()));
		jChkSim.setSelected(c.isPago());
		jTxtARelatorio.setText(c.relatorio());
		
	}
	
	private void cadastrarDados(char opcao) {
		 String resp = jTxtNome.getText();	
			
	     if (jTxtNumero.getText().isEmpty() || jTxtNome.getText().isEmpty() ||
			jCmbEspecial.getSelectedIndex() == -1 || jTxtValorB.getText().isEmpty() ||
			(!jRdbManha.isSelected() && !jRdbTarde.isSelected() && jRdbNoite.isSelected() == false))
			  resp = "Favor digitar todos os dados";
		 else {
		         Consulta c = null; //classe abstrata n�o � instanciada
		         
		         if(jChkSim.isSelected())
		         {
		        	 Pago p = new Pago();
		        	 c = p; // associa��o de consulta com o endere�o de pago
		         }
		         else 
		         {
		        	 NPago nP = new NPago();
		        	 c = nP; // associa��o de consulta com o endere�o de N�o pago
		         }
		         
		         c.setNumero(Integer.parseInt(jTxtNumero.getText()));
		         c.setNome(jTxtNome.getText());
		         c.setMedico(jTxtMedico.getText());
		         c.setTurno(jRdbManha.isSelected()? 'M' : jRdbTarde.isSelected() ? 'T' : 'N' );
		         c.setEspecial((String)jCmbEspecial.getSelectedItem());
		         c.setDuracao((int)jSpnDuracao.getValue());
		         c.setData(jFtdTxtData.getText());
		         c.setValorB(Float.parseFloat(Diversos.converterValor(jTxtValorB.getText()) ));
		         c.setPago(jChkSim.isSelected());
		         
		         jLblValorF.setText(Diversos.doisDigitos(1).format(c.valorF()));
				 jTxtARelatorio.setText(c.relatorio()); //Exibe os dados da consulta
				 cS.setConsulta(c, opcao); //atualiza, remove ou inclui a consulta
				 
				 resp += "A consulta n� " + c.getNumero() + "\nFoi ";
			     switch (opcao) {
			          case 'A' : resp += " atualizada";
			                          break; //altera a consulta no vetor de consultas
    			      case 'E' : resp += " removida";
	    		                     limpar(); 
		    	                     break; //exclui a consulta no vetor de consultas
			    	  case 'I' : resp += " inserida";
				                    jBtnIncluir.setEnabled(false);
				                    jBtnAlterar.setEnabled(true);
				                    jBtnExcluir.setEnabled(true);
				                   //inclui a consulta no vetor de consultas
			     }
			     resp += " com sucesso";				 				  				  
	     }      
		Diversos.mostrarDados(resp, titulo, resp.charAt(0) != 'F');
	}
	
	private void busca() {
		int numero = 0;
		int posi = 0;
		 if (!Diversos.testaNum(jTxtNumero.getText(), titulo))
	            jTxtNumero.setText(""); // converter texto para numero
	        else if (!Diversos.intervalo (Integer.parseInt(jTxtNumero.getText()), 0 ,0 , titulo)) jTxtNumero.setText(""); //testar se � maior que zero
	             	else {
	                	numero = Integer.parseInt(jTxtNumero.getText());
		                posi = cS.pesquisa(numero);
	                    if (posi == cS.getTotal()) 
	                    { //N�o encontrou a consulta
	                    	jBtnIncluir.setEnabled(true);
	       	                Diversos.mostrarDados("Inexist�ncia da consulta\n " +
	       	                "          N� " + numero, titulo, true);
	                    }
	                    else 
	                    { //encontrou a consulta
	                    	Consulta c = cS.getConsulta(posi);
	                    	carregaObjetos(c);
	                    	jBtnAlterar.setEnabled(true);
	                    	jBtnExcluir.setEnabled(true);
	                    }
     	       	  
	       }
		  jTxtNumero.setEditable(false);	
	 }		
	
	private void centralizarTitulo() {
	    FontMetrics fM = getFontMetrics(getFont());
        int sC = (getWidth() / 2 - fM.stringWidth(titulo.trim()) / 2) / fM.stringWidth(" ");
        setTitle(String.format("%" + (sC + 90 ) + "s", "") + titulo.trim());
	}    
}
