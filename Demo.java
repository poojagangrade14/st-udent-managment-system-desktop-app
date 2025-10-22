import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;
class FDemo extends JFrame implements ActionListener
{
	CardLayout card;
	Container cn=getContentPane();
	HomeDemo home;
	LoginDemo login;
	RegisDemo regis;
	MenuDemo menu;
	FDemo()
	{
		card=new CardLayout();
		setLayout(card);
		
		home=new HomeDemo();
		add("home",home);
		
		login= new LoginDemo();
		add("lg",login);
		
		regis=new RegisDemo();
		add("regis",regis);
		
		menu=new MenuDemo();
		add("menu",menu);
		
		home.b1.addActionListener(this);		
		home.b2.addActionListener(this);
		login.b2.addActionListener(this);
		regis.b2.addActionListener(this);
		login.b1.addActionListener(this);
		
	}
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource()==home.b1)
		{
			card.show(cn,"lg");
		}
		if(e.getSource()==home.b2)
		{
			card.show(cn,"regis");
		}
if(e.getSource()==login.b2||e.getSource()==regis.b2)
{
card.show(cn,"home");
}
if(e.getSource()==login.b1)
{
String s1=login.t1.getText();
String s2=login.t2.getText();

try
{
 Class.forName("com.mysql.jdbc.Driver");
    Connection con=DriverManager.getConnection("jdbc:mysql:///pooja","root","root");
    Statement st=con.createStatement();
    ResultSet rs=st.executeQuery("select * from regis where uname='"+s1+"' AND upass='"+s2+"'");
    if(rs.next())
    {
card.show(cn,"menu");
	}
else
{
JOptionPane.showMessageDialog(null,"invalid use name & pass");
login.t1.setText("");
login.t2.setText("");
}
}
catch(Exception e1)
{
	System.out.println(e1);
}
}
	}

	
}	
class Demo
{
	public static void main (String args[])
	{
		FDemo f1=new FDemo();
		f1.setVisible(true);
		f1.setBounds(100,100,500,500);
	}
}