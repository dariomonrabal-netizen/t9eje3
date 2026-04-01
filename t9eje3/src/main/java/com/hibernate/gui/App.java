package com.hibernate.gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import com.hibernate.dao.SerieDAO;
import com.hibernate.model.Serie;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JButton;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.List;

public class App {

	private JFrame frame;
	private JTextField textField;
	private JTextField textSerie;
	private JTextField textTemp;
	private JTextField textCap;
	private JTable table;
	SerieDAO sd = new SerieDAO();
	private void mostrarTablaSerie() {
		DefaultTableModel model = new DefaultTableModel();
		model.addColumn("ID");
		model.addColumn("Nombre");
		model.addColumn("Temporadas");
		model.addColumn("Capítulos");
	
		try {
			
			List<Serie> ls = sd.selectAllSerie();;
			
			for (int i = 0; i < ls.size(); i++) {
				Object[] row = new Object[4];
				
				row[0] = ls.get(i).getId();
				row[1] = ls.get(i).getNombre();
				row[2] = ls.get(i).getTemporadas();
				row[3] = ls.get(i).getCapitulos();
				
				model.addRow(row);
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(null, ex.getMessage());
		}
		table.setModel(model);
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					App window = new App();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public App() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 453, 356);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblId = new JLabel("ID:");
		lblId.setBounds(38, 158, 60, 17);
		frame.getContentPane().add(lblId);

		JLabel lblSerie = new JLabel("SERIE:");
		lblSerie.setBounds(38, 187, 60, 17);
		frame.getContentPane().add(lblSerie);

		JLabel lblTemporadas = new JLabel("TEMPORADAS:");
		lblTemporadas.setBounds(38, 216, 124, 17);
		frame.getContentPane().add(lblTemporadas);

		JLabel lblNewLabel = new JLabel("CAPÍTULOS");
		lblNewLabel.setBounds(38, 243, 77, 17);
		frame.getContentPane().add(lblNewLabel);

		textField = new JTextField();
		textField.setEditable(false);
		textField.setBounds(146, 156, 114, 21);
		frame.getContentPane().add(textField);
		textField.setColumns(10);

		textSerie = new JTextField();
		textSerie.setBounds(146, 185, 235, 21);
		frame.getContentPane().add(textSerie);
		textSerie.setColumns(10);

		textTemp = new JTextField();
		textTemp.setBounds(146, 214, 235, 21);
		frame.getContentPane().add(textTemp);
		textTemp.setColumns(10);

		textCap = new JTextField();
		textCap.setBounds(146, 241, 235, 21);
		frame.getContentPane().add(textCap);
		textCap.setColumns(10);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(38, 12, 383, 137);
		frame.getContentPane().add(scrollPane);

		//PARA CLICKAR Y QUE SE TE PONGA EN EL TEXTO
		table = new JTable();
		scrollPane.setViewportView(table);
	table.addMouseListener(new MouseAdapter(){
		
			public void mouseClicked(MouseEvent e) {
				int index = table.getSelectedRow();
				TableModel model = table.getModel();

				textField.setText(model.getValueAt(index, 0).toString());
				textSerie.setText(model.getValueAt(index, 1).toString());
				textTemp.setText(model.getValueAt(index, 2).toString());
				textCap.setText(model.getValueAt(index, 3).toString());
				
			}
	});
		JButton btnAñadir = new JButton("Añadir");
		btnAñadir.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				String nombre = textSerie.getText();
				int temporada = Integer.parseInt(textTemp.getText());
				int capitulo = Integer.parseInt(textCap.getText());
				
					JOptionPane.showMessageDialog(null, "Serie creada");
					Serie serie = new Serie(nombre, temporada,capitulo);
					sd.insertSerie(serie);
				mostrarTablaSerie();
			}
		});
		btnAñadir.setBounds(38, 289, 105, 27);
		frame.getContentPane().add(btnAñadir);

		JButton btnBorrar = new JButton("Borrar");
		btnBorrar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int idBorrar = Integer.parseInt(textField.getText());
				
				sd.deleteSerie(idBorrar);
				mostrarTablaSerie();
				JOptionPane.showMessageDialog(null, "Serie borrada");
			}
		});
		btnBorrar.setBounds(180, 289, 105, 27);
		frame.getContentPane().add(btnBorrar);

		JButton btnAct = new JButton("Actualizar");
		btnAct.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int idAct= Integer.parseInt(textField.getText());
				String nombre = textSerie.getText();
				int temporada = Integer.parseInt(textTemp.getText());
				int capitulo = Integer.parseInt(textCap.getText());
				
				Serie s = sd.selectSerieById(idAct);
				if (s != null) {
					s.setNombre(nombre);
					s.setTemporadas(temporada);
					s.setCapitulos(capitulo);
					sd.updateSerie(s);
					JOptionPane.showMessageDialog(null, "Serie actualizada");
				} else {
					System.out.println("Ciudad no encontrada");
				}
				mostrarTablaSerie();
				
			}
		});
		btnAct.setBounds(316, 289, 105, 27);
		frame.getContentPane().add(btnAct);
		
		mostrarTablaSerie();
	}
}
