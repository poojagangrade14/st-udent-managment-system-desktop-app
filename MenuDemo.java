import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;

class MenuDemo extends JPanel
{
	JTabbedPane tab1;
	InsertDemo ins;
	SearchDemo src;
	ShowAllDemo showall;
	UpdateDemo updemo;
	DeleteDemo dedemo;
	JButton b1;
	MenuDemo()
	{
		setLayout(new BorderLayout());
		tab1=new JTabbedPane();
		
		ins=new InsertDemo();
		tab1.addTab("Insert",ins);
		
		src=new SearchDemo();
		tab1.addTab("Search",src);
		
		showall=new ShowAllDemo();
		tab1.addTab("ShowAll",showall);
		
		updemo=new UpdateDemo();
		tab1.addTab("Update",updemo);
		
		dedemo=new DeleteDemo();
		tab1.addTab("Delete",dedemo);
		
		add(tab1);
	}
}
class InsertDemo extends JPanel implements ActionListener
{
	JLabel u1,u2,u3,u4,u5;
	JTextField tx1,tx2,tx3,tx4,tx5;
	JButton b1;
	InsertDemo()
	{
		setLayout(null);
		
		u1=new JLabel("Enter RNO");
		u1.setBounds(100,20,200,50);
		add(u1);
		
		tx1=new JTextField(10);
		tx1.setBounds(250,30,150,30);
		add(tx1);
		
		u2=new JLabel("Enter NAME");
		u2.setBounds(100,80,200,50);
		add(u2);
		
		tx2=new JTextField(10);
		tx2.setBounds(250,80,150,30);
		add(tx2);
		
		u3=new JLabel("Enter PHY");
		u3.setBounds(100,140,200,50);
		add(u3);
		
		tx3=new JTextField(10);
		tx3.setBounds(250,140,150,30);
		add(tx3);
		
		u4=new JLabel("Enter CHE");
		u4.setBounds(100,200,200,50);
		add(u4);
		
		tx4=new JTextField(10);
		tx4.setBounds(250,210,150,30);
		add(tx4);
		
		u5=new JLabel("Enter MATHS");
		u5.setBounds(100,260,200,50);
		add(u5);
		
		tx5=new JTextField(10);
		tx5.setBounds(250,270,150,30);
		add(tx5);
		
		b1=new JButton("Insert...");
		b1.setBounds(150,350,80,50);
		add(b1);
		
		b1.addActionListener(this);
	}
	public void actionPerformed(ActionEvent e)
	{
		String s1=tx1.getText();		
		String s2=tx2.getText();		
		String s3=tx3.getText();
		String s4=tx4.getText();		
		String s5=tx5.getText();
		
		
    try
	{
		
    Class.forName("com.mysql.jdbc.Driver");
    Connection con=DriverManager.getConnection("jdbc:mysql:///pooja","root","root");
    Statement st=con.createStatement();
    st.executeUpdate("insert into insdemo values('"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"')");
    JOptionPane.showMessageDialog(null,"data insert");
	
	tx1.setText("");
	tx2.setText("");
	tx3.setText("");
	tx4.setText("");
	tx5.setText("");
	con.close();
}
catch(Exception e1)
{
    System.out.println(e1);
    
}
	}
}
class SearchDemo extends JPanel implements ActionListener
{
	JLabel u1;
	JTextField tx1,tx2,tx3,tx4,tx5;
	JButton b1;
	SearchDemo()
	{
		setLayout(null);
		u1=new JLabel("Enter RNO");
		u1.setBounds(50,20,200,50);
		add(u1);
		
		tx1=new JTextField(10);
		tx1.setBounds(150,30,150,30);
		add(tx1);
		
		b1=new JButton("Search...");
		b1.setBounds(350,30,85,50);
		add(b1);
		
		tx2=new JTextField(10);
		tx2.setBounds(150,80,150,30);
		add(tx2);
		
		
		tx3=new JTextField(10);
		tx3.setBounds(150,140,150,30);
		add(tx3);
		
		
		tx4=new JTextField(10);
		tx4.setBounds(150,190,150,30);
		add(tx4);
		
		
		tx5=new JTextField(10);
		tx5.setBounds(150,240,150,30);
		add(tx5);
		
		
		
		b1.addActionListener(this);
		
	}
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource()==b1)
		{
		tx2.setText("");
		tx3.setText("");
		tx4.setText("");
		tx5.setText("");
		
		String s1=tx1.getText();
		
		try{
			Class.forName("com.mysql.jdbc.Driver");
    Connection con=DriverManager.getConnection("jdbc:mysql:///pooja","root","root");
    Statement st=con.createStatement();
    ResultSet rs=st.executeQuery("select * from insdemo where RNO='"+s1+"'");
    if(rs.next())
    {
		tx2.setText(rs.getString(2));
		tx3.setText(rs.getString(3));
		tx4.setText(rs.getString(4));
		tx5.setText(rs.getString(5));
	}
	else
	{
		JOptionPane.showMessageDialog(null,"invalid RNO");
	}
	con.close();
		}
		catch(Exception e1)
		{
			System.out.println(e1);
		}
	}
	}
	
	
}
class ShowAllDemo extends JPanel{
	ShowAllDemo()
	{
	}
}
class UpdateDemo extends JPanel implements ActionListener
{
	JLabel u1;
	JTextField tx1,tx2,tx3,tx4,tx5;
	JButton b1,b2;
	UpdateDemo()
	{
		setLayout(null);
		u1=new JLabel("Enter RNO");
		u1.setBounds(50,20,200,50);
		add(u1);
		
		tx1=new JTextField(10);
		tx1.setBounds(150,30,150,30);
		add(tx1);
		
		tx2=new JTextField(10);
		tx2.setBounds(150,80,150,30);
		add(tx2);
		
		
		tx3=new JTextField(10);
		tx3.setBounds(150,140,150,30);
		add(tx3);
		
		
		tx4=new JTextField(10);
		tx4.setBounds(150,190,150,30);
		add(tx4);
		
		
		tx5=new JTextField(10);
		tx5.setBounds(150,240,150,30);
		add(tx5);
		
		
		
		b1=new JButton("search...");
		b1.setBounds(350,30,85,50);
		add(b1);
		
		b2=new JButton("Update...");
		b2.setBounds(180,300,80,50);
		add(b2);
		
		b1.addActionListener(this);
		b2.addActionListener(this);
	}
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource()==b1)
		{
		tx2.setText("");
		tx3.setText("");
		tx4.setText("");
		tx5.setText("");
		
		String s1=tx1.getText();
		
		try{
			Class.forName("com.mysql.jdbc.Driver");
    Connection con=DriverManager.getConnection("jdbc:mysql:///pooja","root","root");
    Statement st=con.createStatement();
    ResultSet rs=st.executeQuery("select * from insdemo where RNO='"+s1+"'");
    if(rs.next())
    {
		tx2.setText(rs.getString(2));
		tx3.setText(rs.getString(3));
		tx4.setText(rs.getString(4));
		tx5.setText(rs.getString(5));
	}
	else
	{
		JOptionPane.showMessageDialog(null,"invalid RNO");
	}
	con.close();
		}
		catch(Exception e1)
		{
			System.out.println(e1);
		}
	}

	if(e.getSource()==b2)
		{
		String s1=tx1.getText();
		String s2=tx2.getText();
		String s3=tx3.getText();
		String s4=tx4.getText();
		String s5=tx5.getText();
		
		try{
			Class.forName("com.mysql.jdbc.Driver");
    Connection con=DriverManager.getConnection("jdbc:mysql:///pooja","root","root");
    Statement st=con.createStatement();
	int x = st.executeUpdate("UPDATE insdemo SET NAME='"+s2+"', PHY='"+s3+"', CHE='"+s4+"', MATHS='"+s5+"' WHERE RNO='"+s1+"'");
                    
	if(x!=0)
	{
		JOptionPane.showMessageDialog(null,"data update");
		tx1.setText("");
		tx2.setText("");
		tx3.setText("");
		tx4.setText("");
		tx5.setText("");
	}
	else{
		JOptionPane.showMessageDialog(null,"data not update");
	}
	con.close();
		}
		catch(Exception e1)
		{
			System.out.println(e1);
		}
		
		}	
	
}
}
class DeleteDemo extends JPanel
{
	JLabel u1;
	JTextField tx1;
	JButton b1;
	DeleteDemo()
	{
		setLayout(null);
		u1=new JLabel("Enter RNO");
		u1.setBounds(50,20,200,50);
		add(u1);
		
		tx1=new JTextField(10);
		tx1.setBounds(150,30,150,30);
		add(tx1);
		
		b1=new JButton("Update...");
		b1.setBounds(350,30,85,50);
		add(b1);
	}
}