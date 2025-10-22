import javax.swing.*;
import java.awt.event.*;
class HomeDemo extends JPanel
{
	JButton b1,b2;
	HomeDemo()
	{
		b1=new JButton("login");
		add(b1);
		
		b2=new JButton("Registartion");
		add(b2);
	}
}