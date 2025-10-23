package Final_Folder;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOException;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class Login_System implements FocusListener,ActionListener,MouseListener{
	
	boolean gained_password_field,gained_text_field;
	int result =10,submit_checker;
	JFrame frame;
	JPanel main;
	JPasswordField passtext;
	JTextField text1,text78,answer,userquest,text79;
	JLabel userlabel,passlabel,account,forgot,forget;
	JTextArea questionarea;
	JButton cancelbutton,loginbutton,submitbutton;
	JCheckBox c,submit;
	int counter_password;
	XML obj=new XML();
	
	public static void main(String[] args) {
		
		File file=new File("extract\\xml.ser");
		if(file.exists())
		new Login_System().LoginSystem();
		else
		new Create_Account().CreateAccount();

	}
	
	public void LoginSystem(){
		
		account =new JLabel();
        account.setText("Create a new Account !");
        account.setCursor(new Cursor(Cursor.HAND_CURSOR));
        account.setFont(new Font("Lucida Fax",Font.BOLD,15));
        account.setForeground(Color.green);
        account.setBounds(200,275,300,20);
        account.addMouseListener(this);
		
		
		ImageIcon eye_not=new ImageIcon("extract\\not.png");
		Image eye_img_not=eye_not.getImage();
		Image temp_eye_not=eye_img_not.getScaledInstance(50,32,Image.SCALE_SMOOTH);
		
		eye_not=new ImageIcon(temp_eye_not);
		c=new JCheckBox();
		c.setFocusable(false);
		c.setBounds(480,160,58,32);
		c.setBackground(Color.black);
		c.setCursor(new Cursor(Cursor.HAND_CURSOR));
		c.setIcon(eye_not);
		
		c.setEnabled(false);
		c.addActionListener(this);
	//------------------------rough----------------------//
		
		text78=new JTextField();
        text78.setText("Username here ");
        text78.setFocusable(true);
        text78.setFont(new Font("Lucida Fax",Font.PLAIN,20));
        text78.setForeground(new Color(0,0,0,100));
        text78.addFocusListener(this);
        
        text79=new JTextField();
        text79.setText("Username here ");
        text79.setFocusable(true);
        text79.setFont(new Font("Lucida Fax",Font.PLAIN,20));
        text79.setForeground(new Color(0,0,0,100));
        text79.addFocusListener(this);
        
	//------------------------rough----------------------//
        
        
    //------------------------login panel----------------------//
      //--------------buttons-------------//
        
        loginbutton=new JButton("Login");
        cancelbutton=new JButton("Cancel");
        
        
        loginbutton.setFocusable(false);
        loginbutton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginbutton.setFont(new Font("BankGothic Md BT",Font.BOLD,17));
        loginbutton.setBorder(BorderFactory.createLineBorder(Color.white, 1));
        loginbutton.setForeground(Color.green);
        loginbutton.setBackground(new Color(0,0,0));
        loginbutton.setBounds(100,230,120,35);
        loginbutton.addActionListener(this);
        
        
        
        cancelbutton.setFocusable(false);
        cancelbutton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelbutton.setFont(new Font("BankGothic Md BT",Font.BOLD,17));
        cancelbutton.setBorder(BorderFactory.createLineBorder(Color.white, 1));
        cancelbutton.setForeground(Color.green);
        cancelbutton.setBackground(new Color(0,0,0));
        cancelbutton.setBounds(350,230,120,35);
        cancelbutton.addActionListener(this);
        
      //--------------buttons-------------//
        
        userlabel=new JLabel();
        userlabel.setText("Username -: ");
        userlabel.setBounds(30,60,200,30);
        userlabel.setForeground(Color.green);
        userlabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        userlabel.setFont(new Font("Lucida Console",Font.BOLD,20));
        userlabel.addMouseListener(this);
        
        passlabel=new JLabel();
        passlabel.setBounds(29,163,156,30);
        passlabel.setText("Password -: ");
        passlabel.setForeground(Color.green);
        passlabel.setBackground(new Color(255,255,255,100));
        passlabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        passlabel.setFont(new Font("Lucida Console",Font.BOLD,20));
        passlabel.addMouseListener(this);
		
        
		text1=new JTextField();
        text1.setText("Username here ");
        text1.setBounds(180,50,340,50);
        text1.setBackground(Color.black);
        text1.setFont(new Font("Lucida Fax",Font.PLAIN,20));
        text1.setForeground(new Color(255,255,255,150));
        text1.addFocusListener(this);
        
       // System.out.prin
        passtext=new JPasswordField();
        passtext.setText("Password here ");
        passtext.setBounds(180,150,300,50);
        passtext.setEchoChar((char)0);
        passtext.setBackground(Color.black);
        passtext.setFont(new Font("Lucida Fax",Font.PLAIN,20));
        passtext.setForeground(new Color(255,255,255,150));
        passtext.addFocusListener(this);
		
        
        forgot=new JLabel();
        forgot.setText("Forgot password ?");
		forgot.setFont(new Font("Lucida Fax",Font.BOLD,15));
		forgot.setForeground(Color.red);
		forgot.setLocation(463,269);
		forgot.setSize(156,60);
        forgot.setVisible(false);
        
//-------------------------------------------------------------------------------------------
        
        
        userquest=new JTextField();
        userquest.setText("Username here");
		userquest.setOpaque(false);
        userquest.setBounds(200,215,340,50);
        userquest.setBorder(BorderFactory.createLineBorder(Color.white, 2));
        userquest.setBackground(Color.black);
        userquest.setFont(new Font("Lucida Fax",Font.PLAIN,20));
        userquest.setForeground(new Color(255,255,255,150));
        userquest.addFocusListener(this);
        userquest.setVisible(false);
        
        
        submit=new JCheckBox("Ask Question");
        submit.setBounds(550,225,160,30);
        submit.setForeground(Color.GREEN);
        submit.setFocusable(false);
        submit.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,20));
        submit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        submit.setOpaque(false);
        submit.setEnabled(false);
        submit.addActionListener(this);
        submit.setVisible(false);
        
        
        
        
        
        
        questionarea=new JTextArea();
        questionarea.setEditable(false);
        questionarea.setLineWrap(true);
        questionarea.setFont(new Font("Lucida Fax",Font.BOLD,20));
        questionarea.setBorder(BorderFactory.createLineBorder(Color.green, 1));
        questionarea.setCursor(new Cursor(Cursor.HAND_CURSOR));
        questionarea.setForeground(Color.cyan);
        questionarea.setBackground(Color.black); 
        questionarea.setLocation(130,50);
        questionarea.setOpaque(false);
        questionarea.setSize(550,60);
        questionarea.setVisible(false);//had to be false here
        questionarea.addMouseListener(this);
        
        
        
        answer=new JTextField();
        answer.setText("Answer here");
        answer.setBounds(230,215,340,50);
        answer.setOpaque(false);
        answer.setBackground(Color.black);
        answer.setFont(new Font("Lucida Fax",Font.PLAIN,20));
        answer.setForeground(new Color(255,255,255,150));
        answer.addFocusListener(this);
        answer.setVisible(false);//had to be false here
		
		
		
        submitbutton=new JButton("Submit");
        submitbutton.setFocusable(false);
        submitbutton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        submitbutton.setFont(new Font("BankGothic Md BT",Font.BOLD,17));
        submitbutton.setBorder(BorderFactory.createLineBorder(Color.white, 1));
        submitbutton.setForeground(Color.green);
        submitbutton.setBackground(new Color(0,0,0));
        submitbutton.setBounds(330,290,120,35);
        submitbutton.addActionListener(this);
        submitbutton.setVisible(false);
       
        
        
        
        
        
        
        
        
        
        
//-------------------------------------------------------------------------------------------    
        
        
        forget=new JLabel();
        forget.setBounds(334,202,150,16);
        forget.setVisible(false);
		forget.addMouseListener(this);
		
        
        
		main=new JPanel();
		main.setLayout(null);
		main.setBounds(125,90,550,300);
		main.setBackground(new Color(0,0,0,80));
		main.add(forget);
		main.add(text1);
		main.add(text78);
		main.add(passlabel);
		main.add(cancelbutton);
		main.add(loginbutton);
		main.add(userlabel);
		main.add(c);
		main.add(passtext);
		main.add(account);
		main.setBorder(BorderFactory.createEtchedBorder());
		main.setVisible(true);
		
		
		ImageIcon w=new ImageIcon("extract\\wall.jpg");
		Image img=w.getImage();
		Image temp=img.getScaledInstance(800,500,Image.SCALE_SMOOTH);
		
		w=new ImageIcon(temp);
		
		JLabel wallpaper=new JLabel("",w,JLabel.CENTER);
	
		wallpaper.setBounds(0,0,800,500);
		
	//------------------------login panel----------------------//
		
	
		
		
		frame=new JFrame("Login Page ");
		frame.setResizable(false);
		frame.setLayout(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(800,528);
		frame.add(main);
		frame.add(forgot);
		frame.add(userquest);
		frame.add(submit);
		frame.add(submitbutton);
		frame.add(questionarea);
		frame.add(answer);
		frame.add(text79);
		frame.add(wallpaper);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}

	@Override
	public void focusGained(FocusEvent e) {
		
		if(e.getSource()==answer) {
			if(answer.getText().equals("Answer here")  || answer.getText().equals("Incorrect Answer !")) {
				answer.setText("");
				answer.setForeground(Color.green);
				answer.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.green,2), "Answer", JTextField.TOP, JTextField.LEFT, new Font("Lucida Fax",Font.PLAIN,10), Color.green));
			}
		}
		if(e.getSource()==userquest) {
			submit.setEnabled(true);
			if(userquest.getText().equals("Username here") || userquest.getText().equals("No such username found")) {
				userquest.setText("");
				submit.setSelected(false);
				userquest.setForeground(Color.green);
				userquest.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.green,2), "Username", JTextField.TOP, JTextField.LEFT, new Font("Lucida Fax",Font.PLAIN,10), Color.green));
			}
		}
		
		if(e.getSource()==text1)
        {
			gained_text_field=true;
            if( text1.getText().equals(" No security question bounded !")|| text1.getText().equals("Username here ") ||text1.getText().equals("Username does not exist !"))
            text1.setText("");
            text1.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.green), "Username", JTextField.TOP, JTextField.LEFT, new Font("Lucida Fax",Font.PLAIN,10), Color.green));
            text1.setForeground(Color.green);
            
        }
        if(e.getSource()==passtext)
        {
        	gained_password_field=true;
        	passtext.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.green), "Password", JTextField.TOP, JTextField.LEFT, new Font("Lucida Fax",Font.PLAIN,10), Color.green));
            if(passtext.getText().equals("Type a password !") || passtext.getText().equals("Password here ") ||passtext.getText().equals("Incorrect password ! "))
            passtext.setText("");
            passtext.setEchoChar('•');
            passtext.setFont(null);
            
            passtext.setForeground(Color.green);
            
            c.setEnabled(true);
            
        }
		
	}

	@Override
	public void focusLost(FocusEvent e) {
		if(e.getSource()==passtext) {
			passtext.setBorder(BorderFactory.createLineBorder(Color.gray,2));
		}
		if(e.getSource()==text1) {
			text1.setBorder(BorderFactory.createLineBorder(Color.gray, 2));
		}
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==submitbutton) {
			
			String absolute_question =questionarea.getText();
			String absolute_answer=answer.getText();
			
			boolean result_for_security = false;
			try {
				result_for_security = obj.check_for_question_answer(absolute_question, absolute_answer);
			} catch (ClassNotFoundException e1) {} catch (IOException e1) {}
			if(result_for_security) {
				frame.dispose();
				new AfterLogin();
				
			}
			else {
				
				answer.setText("Incorrect Answer !");
				answer.setForeground(Color.red);
				text79.requestFocus(true);
			}
			submit_checker++;
			if(submit_checker==20) {
				JOptionPane.showMessageDialog(null, "Limit reached ! Try again later ");
				frame.dispose();
			}
		}
		
		if(e.getSource()==submit) {
			
			String username=userquest.getText();
			String result = "";
			try {
				result = obj.security_question_checker(username);
			} catch (ClassNotFoundException | IOException e1) {}
			if(result.equals("no")) 
			{
				userquest.setText("No such username found");
				userquest.setForeground(Color.red);
				text79.requestFocus(true);
			}
			// no security question has bounded ! sorry sir
			else if(result.equals("no security question"))
			{
				text1.setText(" No security question bounded !");
				
				text1.setForeground(Color.red);
				userquest.setVisible(false);
				submit.setVisible(false);
				main.setVisible(true); // has to be true
			}
			else
			{
				userquest.setVisible(false);
				submit.setVisible(false);
				questionarea.setText(result);
				submitbutton.setVisible(true);
				answer.setVisible(true);
				questionarea.setVisible(true);
			}
		}
		
		
		
		if(e.getSource()==loginbutton) {
			

			System.out.println("At the login button ");
			counter_password++;
			if(passtext.getText().equals("Password here ")) {
				
				passtext.setEchoChar((char)0);
				passtext.setFont(new Font("Lucida Fax",Font.PLAIN,20));
		        passtext.setForeground(new Color(255,255,255,150));
				passtext.setText("Type a password !");
				text78.requestFocus();
			}
			
			System.out.println(text1.getText());
			System.out.println(passtext.getText());
			
			if(!text1.getText().equals("Username does not exist !") || !text1.getText().equals("Username here ") && !passtext.getText().equals("Type a password !") || !passtext.getText().equals("Password here "))
			{
				
				try {
					result=obj.check_for_username_password(text1.getText().trim(),passtext.getText());
				} catch (ClassNotFoundException | IOException e1) {}
				System.out.println("Bheji hui :- ");
				System.out.println(text1.getText());
				System.out.println(passtext.getText());
			}
			System.out.println(result);
			if(result==0) {
				
				text1.setForeground(Color.red);
				text1.setText("Username does not exist !");
				if(passtext.getText().equals("Incorrect password ! "))
				passtext.setText("");
				text78.requestFocus();
			}
			//Check password and usename
			
			if(result==1) {
				
					passtext.setEchoChar((char)0);
					passtext.setFont(new Font("Lucida Fax",Font.PLAIN,20));
					passtext.setForeground(Color.red);
					passtext.setText("Incorrect password ! ");
					text78.requestFocus();
				
			}
			if(result==2) 
			new AfterLogin();
			if(counter_password>=10) {

				
				forget.setVisible(true);
				forget.setCursor(new Cursor(Cursor.HAND_CURSOR));
				
				forgot.setVisible(true);
		        
				
			}
		}

		if(e.getSource()==c) {
			
			if(c.isSelected()) {
				ImageIcon eye=new ImageIcon("extract\\showeye.png");
				Image eye_img=eye.getImage();
				Image temp_eye=eye_img.getScaledInstance(50,32,Image.SCALE_SMOOTH);
				
				eye=new ImageIcon(temp_eye);
				c.setIcon(eye);
				
				passtext.setFont(new Font("Lucida Fax",Font.PLAIN,20));
				passtext.setEchoChar((char)0);
				
			}
			else{
				
				ImageIcon eye_not=new ImageIcon("extract\\not.png");
				Image eye_img_not=eye_not.getImage();
				Image temp_eye_not=eye_img_not.getScaledInstance(50,32,Image.SCALE_SMOOTH);
				
				eye_not=new ImageIcon(temp_eye_not);
				c.setIcon(eye_not);
				
			
				passtext.setFont(null);
				passtext.setEchoChar('•');
			}
			
			if(passtext.getText().equals("Type a password !") ||passtext.getText().equals("Incorrect password ! ")) {
				passtext.setText("");
			}
			
		}
		if(e.getSource()==cancelbutton) {
			if(!passtext.getText().equals("Password here ") && !passtext.getText().equals("Type a password !")) {
				passtext.setText("");
				
			}
			if(!text1.getText().equals("Username here ")) {
				text1.setText("");
			}
			
			
		}
		
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		
		
		
		if(e.getSource()==passlabel) 
		passtext.requestFocus();
		
		if(e.getSource()==userlabel) 
		text1.requestFocus();
		
		if(e.getSource()==forget) {
			
			main.setVisible(false);
			forgot.setVisible(false);
			userquest.setVisible(true);
			submit.setVisible(true);
		}
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void mousePressed(MouseEvent e) {
		
		if(e.getSource()==account)
		{
			frame.dispose();
			new Create_Account().CreateAccount();
		}
		
	}
	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
}