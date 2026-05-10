package frameWork;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.*;

public class DiversityInclusionTraining extends JFrame implements ActionListener {
	Container cp;
	JPanel primary, p1, p2, p3,p11, p21, p22, p23, p24;
	JLabel lb1, lb2, lb3, lb4, lb5;
	JTextArea tarea;
	JTextField txt1, txt2, txt3;
	JRadioButton ro1, ro2, ro3, ro4, ro5;
	ButtonGroup bg;
	JButton btn1, btn2, btn3, btn4;

	public DiversityInclusionTraining() {
		setTitle("  DiversityInclusionTraining  ");
		setSize(400, 700);
		setLocation(800, 10);
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		cp = getContentPane();
		cp.setLayout(new GridLayout(1, 1));
		primary = new JPanel(new BorderLayout());

		p1 = new JPanel(new GridLayout(2, 1));
		p11=new JPanel(new FlowLayout());
		p11.setBackground(Color.orange);
		lb1 = new JLabel("Diversity & Inclusion Training");
		p11.add(lb1);
		
		tarea=new JTextArea(5,10);
		p1.add(p11);
		p1.add(tarea);

		p2 = new JPanel(new GridLayout(8, 1));
		lb2 = new JLabel("Name");
		p2.add(lb2);

		txt1 = new JTextField(30);
		p21 = new JPanel(new FlowLayout());
		p21.add(txt1);
		p2.add(p21);

		lb3 = new JLabel("Email address");
		p2.add(lb3);

		txt2 = new JTextField(30);
		p22 = new JPanel(new FlowLayout());
		p22.add(txt2);
		p2.add(p22);

		lb4 = new JLabel("Organization or company");
		p2.add(lb4);

		txt3 = new JTextField(30);
		p23 = new JPanel(new FlowLayout());
		p23.add(txt3);
		p2.add(p23);

		lb5 = new JLabel("Registration type");
		p2.add(lb5);

		ro1 = new JRadioButton("Business");
		ro2 = new JRadioButton("Educator");
		ro3 = new JRadioButton("Parent");
		ro4 = new JRadioButton("Student");
		ro5 = new JRadioButton("Other");
		bg = new ButtonGroup();
		bg.add(ro1);
		bg.add(ro2);
		bg.add(ro3);
		bg.add(ro4);
		bg.add(ro5);
		p24 = new JPanel(new GridLayout(5, 1));
		p24.add(ro1);
		p24.add(ro2);
		p24.add(ro3);
		p24.add(ro4);
		p24.add(ro5);
		p2.add(p24);

		btn1 = new JButton("Submit");
		btn1.setBackground(Color.orange);
		btn2 = new JButton("Show");
		btn2.setBackground(Color.cyan);
		btn2.addActionListener(this);
		btn3 = new JButton("Clear");
		btn3.setBackground(Color.red);
		btn3.addActionListener(this);
		btn4 = new JButton("Exit");
		btn4.setBackground(Color.green);
		btn4.addActionListener(this);
		p3 = new JPanel(new FlowLayout());
		p3.add(btn1);
		p3.add(btn2);
		p3.add(btn3);
		p3.add(btn4);
		primary.add(p1, BorderLayout.NORTH);
		primary.add(p2, BorderLayout.CENTER);
		// p3.setPreferredSize(new Dimension(500, 200));
		// p3.setVisible(true);
		primary.add(p3, BorderLayout.SOUTH);
		// cp.setVisible(true);
		cp.add(primary);

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DiversityInclusionTraining training = new DiversityInclusionTraining();
		training.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource().equals(btn2)) {
			String name=txt1.getText();
			String email=txt2.getText();
			String org_com=txt3.getText();
			String regis_type=null;
			if(ro1.isSelected()) {
				regis_type=ro1.getText();
			}
			if(ro2.isSelected()) {
				regis_type=ro2.getText();
			}
			if(ro3.isSelected()) {
				regis_type=ro3.getText();
			}
			if(ro4.isSelected()) {
				regis_type=ro4.getText();
			}
			if(ro5.isSelected()) {
				regis_type=ro5.getText();
			}			
			tarea.append("Name - "+name+"\n"+"E-mail - "+email+"\n"+"Organization or company - "+org_com+"\n"+"Registration type - "+regis_type);
		}
		
		if(e.getSource().equals(btn3)) {
			txt1.setText("");
			txt2.setText("");
			txt3.setText("");
			tarea.setText("");
		}
		
		if(e.getSource().equals(btn4)) {
			System.exit(0);
		}
			
			
		}
	}

