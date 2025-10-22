import javax.swing.*;
import java.awt.event.*;
class LoginDemo extends JPanel
{
	JTextField t1,t2;
	JButton b1,b2;
	LoginDemo()
	{
		t1=new JTextField(10);
		add(t1);
		
		t2=new JTextField(10);
		add(t2);
		
		b1=new JButton("Login");
		add(b1);
		
		
		b2=new JButton("back");
		add(b2);
	}
}