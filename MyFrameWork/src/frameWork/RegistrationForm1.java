package frameWork;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.ButtonGroup;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class RegistrationForm1 extends JFrame {
	JLabel lb1, lb2, lb3, lb4, lb5, lb6, lb7, lb8, lb9, lb10, lb11, lb12, lb13, lb14, lb15, lb16, lb17, lb18, lb19,
			lb20, lb21, lb22, lb23, lb24, lb25, lb26, lb27, lb28, lb29, lb30, lb31, lb32, lb33, lb34;
	JTextField txt1, txt2, txt3, txt4, txt5, txt6, txt7, txt8, txt9, txt10, txt11, txt12, txt13, txt14, txt15, txt16,
			txt17, txt18, txt19, txt20, txt21, txt22;
	JTextArea tarea1;
	JComboBox cob1, cob2, cob3;
	JRadioButton ro1, ro2, ro3, ro4;
	ButtonGroup bg;
	JPanel primary, p1, p2, p3, p21, p23, p231, p232, p22, p221, p222, p223, p224, p225, p31, p32, p321, p322, p33,
			p331, p332, p2on2;
	Container cp;

	RegistrationForm1() {
		setTitle("REGISTRATION FORM");
		setSize(5000, 3000);
		// setResizable(false);
		setLocation(0, 0);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		lb1 = new JLabel("COMPANY NAME\n EaintChitHmue Foundation");
		lb2 = new JLabel("132 Adams Ave\n Human Developed,ECM 30188\n www.companyname.com");
		p1 = new JPanel(new GridLayout(1, 2));
		p1.add(lb1);
		p1.add(lb2);

		lb3 = new JLabel("REGISTRATION FORM");
		lb3.setFont(new Font("Serif", Font.BOLD, 25));
		p21 = new JPanel(new FlowLayout());
		p21.add(lb3);

		lb4 = new JLabel("DATE");
		String day[] = { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17",
				"18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30" };
		String month[] = { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12" };
		String year[] = { "2020", "2021", "2022", "2023", "2024", "2025", "2026", "2027", "2028", "2029" };
		cob1 = new JComboBox(day);
		cob2 = new JComboBox(month);
		cob3 = new JComboBox(year);
		lb5 = new JLabel("NAME");
		txt1 = new JTextField();
		lb6 = new JLabel("Place of birth");
		txt2 = new JTextField();
		lb7 = new JLabel("Date of birth");
		txt3 = new JTextField();
		lb8 = new JLabel("Address");
		tarea1 = new JTextArea(5, 20);
		lb9 = new JLabel("Martial status");
		txt4 = new JTextField();
		lb10 = new JLabel("Nationality");
		txt5 = new JTextField();
		lb11 = new JLabel("National ID No");
		txt6 = new JTextField();
		p23 = new JPanel(new GridLayout(8, 2));
		p23.add(lb4);
		p231 = new JPanel(new GridLayout(1, 3));
		p231.add(cob1);
		p231.add(cob2);
		p231.add(cob3);
		p23.add(p231);
		p23.add(lb5);
		p23.add(txt1);
		p23.add(lb6);
		p23.add(txt2);
		p23.add(lb7);
		p23.add(txt3);
		p23.add(lb8);
		p23.add(tarea1);
		p23.add(lb9);
		p23.add(txt4);
		p23.add(lb10);
		p23.add(txt5);
		p23.add(lb11);
		p23.add(txt6);

		lb12 = new JLabel("Udam con earumquam rom\nfacilles ea conecae et re pro occusa");
		lb13 = new JLabel("Gender");
		ro1 = new JRadioButton("Male");
		ro2 = new JRadioButton("Female");
		bg = new ButtonGroup();
		bg.add(ro1);
		bg.add(ro2);
		p221 = new JPanel(new FlowLayout());
		p221.add(ro1);
		p221.add(ro2);
		lb14 = new JLabel("Residance status");
		ro3 = new JRadioButton("residance");
		ro4 = new JRadioButton("No residance");
		bg.add(ro3);
		bg.add(ro4);
		p222 = new JPanel(new FlowLayout());
		p222.add(ro3);
		p222.add(ro4);
		lb15 = new JLabel("Region");
		txt7 = new JTextField(20);
		lb16 = new JLabel("TIN NO");
		txt8 = new JTextField(20);
		lb17 = new JLabel("ID NO");
		txt9 = new JTextField(20);
		p223 = new JPanel(new FlowLayout());
		p223.add(lb15);
		p223.add(txt7);
		p224 = new JPanel(new FlowLayout());
		p224.add(lb16);
		p224.add(txt8);
		p225 = new JPanel(new FlowLayout());
		p225.add(lb17);
		p225.add(txt9);
		p22 = new JPanel(new GridLayout(8, 1));//
		p22.add(lb12);
		p22.add(lb13);
		p22.add(p221);
		p22.add(lb14);
		p22.add(p222);
		p22.add(p223);
		p22.add(p224);
		p22.add(p225);
		p2 = new JPanel(new BorderLayout());
		p2.add(p21, BorderLayout.CENTER);
		p2on2 = new JPanel(new GridLayout(1, 2));
		p2on2.add(p23);
		p2on2.add(p22);
		p2.add(p2on2, BorderLayout.SOUTH);

		lb18 = new JLabel("Other ID type(in case national ID/ is not available)");
		lb18.setBackground(Color.red);
		txt10 = new JTextField(20);
		txt10.setBackground(Color.orange);
		p31 = new JPanel(new FlowLayout());//
		p31.add(lb18);
		p31.add(txt10);

		p32 = new JPanel(new BorderLayout());//
		p321 = new JPanel(new BorderLayout());
		lb19 = new JLabel("PRESENT ADDRESS(RESIDENCE)");
		p321.add(lb19, BorderLayout.NORTH);
		p32.add(p321, BorderLayout.NORTH);
		p322 = new JPanel(new GridLayout(2, 8));
		lb20 = new JLabel("State");
		txt11 = new JTextField();
		lb21 = new JLabel("Country");
		txt12 = new JTextField();
		lb22 = new JLabel("City");
		txt13 = new JTextField();
		lb23 = new JLabel("Country");
		txt14 = new JTextField();
		lb24 = new JLabel("Phone");
		txt15 = new JTextField();
		lb25 = new JLabel("E-mail");
		txt16 = new JTextField();
		p322.add(lb20);
		p322.add(txt11);
		p322.add(lb21);
		p322.add(txt12);
		p322.add(lb22);
		p322.add(txt13);
		p322.add(lb23);
		p322.add(txt14);
		p322.add(lb24);
		p322.add(txt15);
		p322.add(lb25);
		p322.add(txt16);
		p32.add(p322, BorderLayout.SOUTH);

		p33 = new JPanel(new BorderLayout());//
		p331 = new JPanel(new BorderLayout());
		lb26 = new JLabel("PRESENT ADDRESS(RESIDENCE)");
		p331.add(lb19, BorderLayout.NORTH);
		p33.add(p331, BorderLayout.NORTH);
		p332 = new JPanel(new GridLayout(2, 8));
		lb27 = new JLabel("State");
		txt17 = new JTextField();
		lb28 = new JLabel("Country");
		txt18 = new JTextField();
		lb29 = new JLabel("City");
		txt19 = new JTextField();
		lb30 = new JLabel("Country");
		txt20 = new JTextField();
		lb31 = new JLabel("Phone");
		txt21 = new JTextField();
		lb32 = new JLabel("E-mail");
		txt22 = new JTextField();
		p332.add(lb27);
		p332.add(txt17);
		p332.add(lb28);
		p332.add(txt18);
		p332.add(lb29);
		p332.add(txt19);
		p332.add(lb30);
		p332.add(txt20);
		p332.add(lb31);
		p332.add(txt21);
		p332.add(lb32);
		p332.add(txt22);
		p33.add(p332, BorderLayout.SOUTH);
		p3 = new JPanel(new BorderLayout());
		p3.add(p31, BorderLayout.NORTH);
		p3.add(p32, BorderLayout.CENTER);
		p3.add(p33, BorderLayout.SOUTH);

		cp = getContentPane();
		cp.setLayout(new GridLayout(1, 1));
		primary = new JPanel(new BorderLayout());
		primary.add(p1, BorderLayout.NORTH);
		primary.add(p2, BorderLayout.CENTER);
		primary.add(p3, BorderLayout.SOUTH);

		cp.add(primary);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RegistrationForm1 rf = new RegistrationForm1();
		rf.setVisible(true);
	}

}
