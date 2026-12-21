import java.lang.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.io.*;

public class FrameSample extends JFrame implements MouseListener, ActionListener
{
	private Font f1, f2;
	private Color c1, c2, c3, c4, c5, c6;
	private JPanel panel;
	private JLabel label1, label2, label3, label4, label5, label6, label7;
	private JTextField tf1;
	private JPasswordField pf1;
	private JButton bt1, bt2, bt3;
	private JRadioButton rb1, rb2;
	private ButtonGroup bg1;
	private JCheckBox cb1, cb2, cb3, cb4;
	private JComboBox jb;
	private JTextArea ta;
	private JTable table;
	private DefaultTableModel model;
	private ImageIcon img;
	
	public FrameSample()
	{
		super("Restaurant Management System");
		super.setBounds(240, 70, 750, 750);
		super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		panel = new JPanel();
		panel.setLayout(null);
		c2 = new Color(255, 218, 229);
		panel.setBackground(c2);
		
		f1 = new Font("Cambria", Font.BOLD, 26);
		f2 = new Font("Cambria", Font.BOLD, 16);
		c1 = new Color(110, 35, 62);
		c3 = new Color(62, 44, 52);
		c4 = new Color(255, 250, 252);
		c5 = new Color(199, 92, 132);
		c6 = new Color(242, 178, 198);
		
		label1 = new JLabel("Welcome to Our Restaurant");
		label1.setBounds(25, 14, 700, 38);
		label1.setHorizontalAlignment(SwingConstants.CENTER);
		label1.setFont(f1);
		label1.setForeground(c1);
		label1.addMouseListener(this);
		panel.add(label1);
		
		label3 = new JLabel("Customer Name");
		label3.setBounds(25, 70, 140, 30);
		label3.setFont(f2);
		label3.setForeground(c3);
		panel.add(label3);
		
		tf1 = new JTextField();
		tf1.setBounds(170, 70, 255, 30);
		tf1.setFont(f2);
		tf1.setBackground(c4);
		tf1.setForeground(c3);
		panel.add(tf1);
		
		label4 = new JLabel("Staff PIN");
		label4.setBounds(25, 112, 140, 30);
		label4.setFont(f2);
		label4.setForeground(c3);
		panel.add(label4);
		
		pf1 = new JPasswordField();
		pf1.setBounds(170, 112, 155, 30);
		pf1.setFont(f2);
		pf1.setEchoChar('*');
		pf1.setBackground(c4);
		pf1.setForeground(c3);
		pf1.addActionListener(this);
		panel.add(pf1);
		
		bt3 = new JButton("Show");
		bt3.setBounds(335, 112, 90, 30);
		bt3.setFont(f2);
		bt3.setBackground(c6);
		bt3.setForeground(c1);
		bt3.addActionListener(this);
		panel.add(bt3);
		
		label2 = new JLabel("Order Type");
		label2.setBounds(25, 154, 140, 30);
		label2.setFont(f2);
		label2.setForeground(c3);
		panel.add(label2);
		
		rb1 = new JRadioButton("Dine-In");
		rb1.setBounds(170, 154, 115, 30);
		rb1.setFont(f2);
		rb1.setBackground(c2);
		rb1.setForeground(c3);
		panel.add(rb1);
		
		rb2 = new JRadioButton("Takeaway");
		rb2.setBounds(295, 154, 130, 30);
		rb2.setFont(f2);
		rb2.setBackground(c2);
		rb2.setForeground(c3);
		panel.add(rb2);
		
		bg1 = new ButtonGroup();
		bg1.add(rb1);
		bg1.add(rb2);
		
		label4 = new JLabel("Food Items");
		label4.setBounds(25, 198, 140, 30);
		label4.setFont(f2);
		label4.setForeground(c3);
		panel.add(label4);
		
		cb1 = new JCheckBox("Burger");
		cb1.setBounds(170, 198, 120, 30);
		cb1.setFont(f2);
		cb1.setBackground(c2);
		cb1.setForeground(c3);
		panel.add(cb1);
		
		cb2 = new JCheckBox("Pizza");
		cb2.setBounds(300, 198, 125, 30);
		cb2.setFont(f2);
		cb2.setBackground(c2);
		cb2.setForeground(c3);
		panel.add(cb2);
		
		cb3 = new JCheckBox("Pasta");
		cb3.setBounds(170, 236, 120, 30);
		cb3.setFont(f2);
		cb3.setBackground(c2);
		cb3.setForeground(c3);
		panel.add(cb3);
		
		cb4 = new JCheckBox("Cold Drinks");
		cb4.setBounds(300, 236, 140, 30);
		cb4.setFont(f2);
		cb4.setBackground(c2);
		cb4.setForeground(c3);
		panel.add(cb4);
		
		label5 = new JLabel("Table No");
		label5.setBounds(25, 282, 140, 30);
		label5.setFont(f2);
		label5.setForeground(c3);
		panel.add(label5);
		
		String items[] = new String[] 
		{"", "Table 1", "Table 2", "Table 3", "VIP Table"};
		jb = new JComboBox(items);
		jb.setBounds(170, 282, 255, 30);
		jb.setFont(f2);
		jb.setBackground(c4);
		jb.setForeground(c3);
		panel.add(jb);
		
		img = new ImageIcon("img.jpg");
		label7 = new JLabel(img);
		label7.setBounds(455, 70, 270, 242);
		label7.setHorizontalAlignment(SwingConstants.CENTER);
		label7.setOpaque(true);
		label7.setBackground(c4);
		panel.add(label7);
		
		label6 = new JLabel("Special Note");
		label6.setBounds(25, 336, 200, 30);
		label6.setHorizontalAlignment(SwingConstants.CENTER);
		label6.setFont(f2);
		label6.setBackground(c5);
		label6.setForeground(Color.WHITE);
		label6.setOpaque(true);
		label6.addMouseListener(this);
		panel.add(label6);
		
		ta = new JTextArea();
		ta.setBounds(25, 374, 200, 225);
		ta.setFont(f2);
		ta.setBackground(c4);
		ta.setForeground(c3);
		ta.setLineWrap(true);
		ta.setWrapStyleWord(true);
		panel.add(ta);
		
		String columns[] = {"Customer", "PIN", "Type", "Items", "Table", "Note"};
		model = new DefaultTableModel(columns, 0);
		table = new JTable(model);
		table.setFont(new Font("Cambria", Font.PLAIN, 14));
		table.setRowHeight(24);
		table.setBackground(c4);
		table.setForeground(c3);
		table.setSelectionBackground(c6);
		table.setSelectionForeground(c1);
		table.getTableHeader().setBackground(c5);
		table.getTableHeader().setForeground(Color.WHITE);
		table.getTableHeader().setFont(new Font("Cambria", Font.BOLD, 14));
		
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(240, 336, 485, 263);
		scrollPane.getViewport().setBackground(c4);
		panel.add(scrollPane);
		
		check();
		
		bt1 = new JButton("Confirm Order");
		bt1.setBounds(345, 635, 200, 42);
		bt1.setFont(f2);
		bt1.setBackground(c5);
		bt1.setForeground(Color.WHITE);
		bt1.addMouseListener(this);
		bt1.addActionListener(this);
		panel.add(bt1);
		
		bt2 = new JButton("Exit");
		bt2.setBounds(565, 635, 160, 42);
		bt2.setFont(f2);
		bt2.setBackground(c6);
		bt2.setForeground(c1);
		bt2.addActionListener(this);
		panel.add(bt2);
		
		super.add(panel);
	}
	
	public void mouseClicked(MouseEvent me) 
	{	
		if(me.getSource() == label1)
		{
			label1.setText("Fresh Food & Fast Service");
		}
		else { }
	}
	
	public void mousePressed(MouseEvent me) 
	{ 
		if(me.getSource() == label6)
		{
			label6.setText("Extra Spicy / Less Sugar");
		}
		else { }
	}
	
	public void mouseReleased(MouseEvent me) 
	{ 
		if(me.getSource() == label6)
		{
			label6.setText("Special Note");
		}
		else { }
	}
	
	public void mouseEntered(MouseEvent me) 
	{ 
		if(me.getSource() == bt1)
		{
			bt1.setBackground(new Color(145, 42, 86));
			bt1.setForeground(Color.WHITE);
		}
		else { }
	}
	
	public void mouseExited(MouseEvent me) 
	{ 
		if(me.getSource() == bt1)
		{
			bt1.setBackground(c5);
			bt1.setForeground(Color.WHITE);
		}
		else { }
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource() == bt2)
		{
			System.exit(0);
		}
		if(ae.getSource() == bt3)
		{
			pf1.setEchoChar((char)0);
		}
		if(ae.getSource() == bt1)
		{
			String s1, s2, s3, s4, s5, s6;
			
			s1 = tf1.getText();
			s2 = pf1.getText();
			if(rb1.isSelected()) { s3 = rb1.getText(); }
			else if(rb2.isSelected()) { s3 = rb2.getText(); }
			else { s3 = ""; }
			
			if(cb1.isSelected() && cb2.isSelected() && cb3.isSelected() && cb4.isSelected())
			{
				s4 = cb1.getText()+" "+cb2.getText()+" "+cb3.getText()+" "+cb4.getText();
			}
			else if(cb1.isSelected()) { s4 = cb1.getText(); }
			else if(cb2.isSelected()) { s4 = cb2.getText(); }
			else if(cb3.isSelected()) { s4 = cb3.getText(); }
			else if(cb4.isSelected()) { s4 = cb4.getText(); }
			else { s4 = ""; }
			
			s5 = jb.getSelectedItem().toString();
			s6 = ta.getText();
			
			if(s1.isEmpty() || s2.isEmpty() || s3.isEmpty() || s4.isEmpty() || s5.isEmpty() || s6.isEmpty())
			{
				JOptionPane.showMessageDialog(this, "Please fill up all order details!");
			}
			else 
			{
				Customer obj1 = new Customer(s1, s2, s3, s4, s5, s6);
				obj1.insertInfo();
				JOptionPane.showMessageDialog(this, "Order saved!");
				check();
			}
		}
	}
	
	private void check() 
	{
		try 
		{
			File file = new File("userdata.txt");
			if (file.exists()) 
			{
				model.setRowCount(0);
				FileReader fr = new FileReader(file);
				BufferedReader br = new BufferedReader(fr);
				String line;
				String cName = "", pin = "", type = "", items = "", tableNo = "", note = "";
				while ((line = br.readLine()) != null) 
				{
					if(line.startsWith("Customer Name : ")) cName = line.substring(16);
					else if(line.startsWith("Staff PIN     : ")) pin = line.substring(16);
					else if(line.startsWith("Order Type    : ")) type = line.substring(16);
					else if(line.startsWith("Food Items    : ")) items = line.substring(16);
					else if(line.startsWith("Table No      : ")) tableNo = line.substring(16);
					else if(line.startsWith("Special Note  : "))
					{
						note = line.substring(16);
						model.addRow(new Object[]{cName, pin, type, items, tableNo, note});
					}
				}
				br.close();
			}
		}
		catch(IOException ioe) 
		{
			ioe.printStackTrace();
			JOptionPane.showMessageDialog(this, "Error!");
		}
	}
}