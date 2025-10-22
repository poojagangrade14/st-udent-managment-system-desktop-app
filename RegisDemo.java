import javax.swing.*;

import java.awt.event.*;

import java.sql.*;

class RegisDemo extends JPanel implements ActionListener

{

	JTextField t1,t2,t3;

	JButton b1,b2;

	RegisDemo()

	{

		t1=new JTextField(10);

		add(t1);

		

		t2=new JTextField(10);

		add(t2);

		

		t3=new JTextField(10);

		add(t3);

		

		b1=new JButton("Registration");

		add(b1);

		

		b1.addActionListener(this);

		

		b2=new JButton("back");

		add(b2);

	}

	public void actionPerformed(ActionEvent e)

	{

		

	String s1=t1.getText();

	String s2=t2.getText();

	String s3=t3.getText();

	

	try

	{

	 Class.forName("com.mysql.jdbc.Driver");

    Connection con=DriverManager.getConnection("jdbc:mysql:///pooja","root","root");

    Statement st=con.createStatement();

	st.executeUpdate("insert into regis values('"+s1+"','"+s2+"','"+s3+"')");

	System.out.println("Data insert");

	con.close();

	}

	catch(Exception e1)

	{

		System.out.println("e1");

}

}

}



	

