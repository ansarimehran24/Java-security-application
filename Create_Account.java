package Final_Folder;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;
import java.util.Date;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import com.toedter.calendar.JDateChooser;


public class Create_Account implements FocusListener,MouseListener,KeyListener,ActionListener{
	
	
	boolean from_pass_2,focuslostofpass2;
	JFrame frame5;
	JPanel main;
	JTextField firstname,lastname,user,text78,phone,question,answer;
	JPasswordField pass,pass2;
	
	JLabel namelabel,userlabel,passlabel,birthlabel,personallabel,securitylabel;
	JCheckBox c;
	JButton create,cancelb;
	JDateChooser birth;
	

	public void CreateAccount() {
		//----------------------------buttons-------------------------------//
		
		create=new JButton("Create");
        cancelb=new JButton("Cancel");
        
        
        create.setFocusable(false);
        create.setCursor(new Cursor(Cursor.HAND_CURSOR));
        create.setFont(new Font("BankGothic Md BT",Font.BOLD,17));
        create.setBorder(BorderFactory.createRaisedSoftBevelBorder());
        create.setForeground(Color.black);
       // create.setBackground(new Color(0,0,0));
        create.setBounds(200,550,120,35);
        create.addActionListener(this);
        
        
        
        cancelb.setFocusable(false);
        cancelb.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelb.setFont(new Font("BankGothic Md BT",Font.BOLD,17));
        cancelb.setBorder(BorderFactory.createRaisedSoftBevelBorder());
        cancelb.setForeground(Color.black);
       // cancbel.setBackground(new Color(0,0,0));
        //Bounds(530,450,250,45);
        cancelb.setBounds(600,550,120,35);
        cancelb.addActionListener(this);
		
	//----------------------------buttons-------------------------------//
		
		
		//----------------------------labels-------------------------------//
		
				namelabel=new JLabel("Name -: ");
				namelabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
				namelabel.setFont(new Font("Century Schoolbook",Font.BOLD,25));
				namelabel.setForeground(Color.black);
				namelabel.setBounds(87,60,120,25);
				namelabel.addMouseListener(this);
				
				
				
				userlabel=new JLabel("Username -: ");
				userlabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
				userlabel.setFont(new Font("Century Schoolbook",Font.BOLD,25));
				userlabel.setForeground(Color.black);
				userlabel.setBounds(65,160,172,25);
				userlabel.addMouseListener(this);
				
				
				
				passlabel=new JLabel("Password -: ");
				passlabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
				passlabel.setFont(new Font("Century Schoolbook",Font.BOLD,25));
				passlabel.setForeground(Color.black);
				passlabel.setBounds(65,260,172,25);
				passlabel.addMouseListener(this);
				
				
				personallabel=new JLabel("Personal Info -: ");
				personallabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
				personallabel.setFont(new Font("Century Schoolbook",Font.BOLD,23));
				personallabel.setForeground(Color.black);
				personallabel.setBounds(50,360,200,25);
				personallabel.addMouseListener(this);
				
				
				securitylabel=new JLabel("Set question -: ");
				securitylabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
				securitylabel.setFont(new Font("Century Schoolbook",Font.BOLD,23));
				securitylabel.setForeground(Color.black);
				securitylabel.setBounds(50,460,300,25);
				securitylabel.addMouseListener(this);
				
			//----------------------------labels-------------------------------//
			
  //------------------------------------Checkbox-----------------------------//
		
		
		c=new JCheckBox("Show password");
		c.setFocusable(false);
		c.setBounds(642,295,138,20);
		c.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,15));
		c.setCursor(new Cursor(Cursor.HAND_CURSOR));
		c.setBackground(Color.cyan);
		c.setEnabled(false);
		c.addActionListener(this);
		
		
		 //------------------------------------Checkbox-----------------------------//
		//----------------------------TextFilelds-------------------------------//	
		
				firstname=new JTextField();
				firstname.setText("First name here ");
				firstname.setBounds(250,50,250,45);
				firstname.setBackground(Color.LIGHT_GRAY);
				firstname.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,23));
				firstname.setBorder(BorderFactory.createEtchedBorder(0));
				firstname.setForeground(new Color(0,0,0,150));
				firstname.addFocusListener(this);
				
				lastname=new JTextField();
				lastname.setText("Last name here ");
				lastname.setBounds(530,50,250,45);
				lastname.setBackground(Color.LIGHT_GRAY);
				lastname.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,23));
				lastname.setBorder(BorderFactory.createEtchedBorder(0));
				lastname.setForeground(new Color(0,0,0,150));
				lastname.addFocusListener(this);
				
				
				
				user=new JTextField();
				user.setText("Username here ");
				user.setBounds(250,150,530,45);
				user.setBackground(Color.LIGHT_GRAY);
				user.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,23));
				user.setForeground(new Color(0,0,0,150));
				user.addFocusListener(this);


				pass=new JPasswordField();
				pass.setText("Password here ");
				pass.setBounds(250,250,250,45);
				pass.setEchoChar((char)0);
				pass.setBackground(Color.LIGHT_GRAY);
				pass.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,23));
				pass.setForeground(new Color(0,0,0,150));
				pass.addFocusListener(this);
				
		        
				pass2=new JPasswordField();
				pass2.setText("Re-type password");
				pass2.setBounds(530,250,250,45);
				pass2.setEchoChar((char)0);
				pass2.setBackground(Color.LIGHT_GRAY);
				pass2.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,23));
				pass2.setForeground(new Color(0,0,0,150));
				pass2.addFocusListener(this);
				
				
				
				
				phone=new JTextField();
				phone.setText("Phone no. (Optional)");
				phone.setBounds(250,350,250,45);
				phone.setBackground(Color.LIGHT_GRAY);
				phone.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,23));
				phone.setForeground(new Color(0,0,0,150));
				phone.addFocusListener(this);
				phone.addKeyListener(this);
				
				
				question=new JTextField();
				question.setText("Question here (Optional)");
				question.setBounds(250,450,250,45);
				question.setBackground(Color.LIGHT_GRAY);
				question.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,20));
				question.setBorder(BorderFactory.createEtchedBorder(0));
				question.setForeground(new Color(0,0,0,150));
				question.addFocusListener(this);
				
				answer=new JTextField();
				answer.setText("Answer here (Optional)");
				answer.setBounds(530,450,250,45);
				answer.setBackground(Color.LIGHT_GRAY);
				answer.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,20));
				answer.setBorder(BorderFactory.createEtchedBorder(0));
				answer.setForeground(new Color(0,0,0,150));
				answer.addFocusListener(this);
				
				
				
				
				birth=new JDateChooser();
				
				//birth.setDateFormatString("Birthdate here ");
				//birth.setText("Birthdate here ");
				
				birth.setBounds(530,350,250,45);
				Date date=new Date();
				date.setDate(1);
				date.setYear(0);
				date.setMonth(0);
				
				Date date2=new Date();
				date2.setDate(date.getDate());

				
				
				//birth.setDate(date);
				birth.setMaxSelectableDate(date2);
				birth.setMinSelectableDate(date);
				birth.setBackground(Color.LIGHT_GRAY);
				birth.setForeground(new Color(0,0,0,150));
				((JTextField)birth.getDateEditor().getUiComponent()).setText("Birthdate (Optional)");
				((JTextField)birth.getDateEditor().getUiComponent()).setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,23));
				((JTextField)birth.getDateEditor().getUiComponent()).setBackground(Color.LIGHT_GRAY);
				((JTextField)birth.getDateEditor().getUiComponent()).setForeground(new Color(0,0,0,150));
				((JTextField)birth.getDateEditor().getUiComponent()).addFocusListener(this);
				((JTextField)birth.getDateEditor().getUiComponent()).addKeyListener(this);
				
				birth.setCursor(new Cursor(Cursor.HAND_CURSOR));
						
		
	
		
//------------------------rough----------------------//

		text78=new JTextField();
        text78.setText("Username here ");
        text78.setFocusable(true);
        text78.setFont(new Font("Lucida Fax",Font.PLAIN,20));
        text78.setForeground(new Color(0,0,0,100));
        text78.addFocusListener(this);
        
	//------------------------rough----------------------//
	
	//----------------------------TextFilelds-------------------------------//
		
	//---------------------wallpaper and panel---------------------------------//
		
		ImageIcon wall=new ImageIcon("extract\\back.jpg");
		Image wall2=wall.getImage();
	    Image temp=wall2.getScaledInstance(1400,900,Image.SCALE_SMOOTH);
		
		wall=new ImageIcon(temp);
		
		JLabel wallpaper=new JLabel("",wall,JLabel.CENTER);
		wallpaper.setLocation(0,0);
		wallpaper.setSize(1400,900);
		
		
		
		main=new JPanel();
		main.setLayout(null);
		main.setLocation(220,40);
		main.setSize(900,630);//1365,705);
		main.setBackground(new Color(0,0,0,50));
		main.add(create);
		main.add(cancelb);
		main.add(text78);
		main.add(namelabel);
		main.add(firstname);
		main.add(lastname);
		main.add(userlabel);
		main.add(user);
		main.add(pass);
		main.add(pass2);
		main.add(passlabel);
		main.add(phone);
		main.add(birth);
		main.add(personallabel);
		main.add(c);
		main.add(question);
		main.add(answer);
		main.add(securitylabel);
		main.setBorder(BorderFactory.createEtchedBorder());
		
		
		
	//---------------------wallpaper and panel---------------------------------//
		
		
		
		

		frame5=new JFrame("Create New Account");
		
		
		frame5.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame5.setSize(2000,740);
		frame5.setResizable(true);
		frame5.setExtendedState(JFrame.MAXIMIZED_BOTH);
		frame5.setLayout(null);
		frame5.setLocationRelativeTo(null);
		frame5.add(main);
		frame5.add(wallpaper);
		
		frame5.setVisible(true);
	}




	@Override
	public void focusGained(FocusEvent e) {
		
		if(e.getSource()==firstname ) {
			
			if(firstname.getText().equals("First name here ") || firstname.getText().equals("Necessary"))
			firstname.setText("");
			firstname.setFont((new Font("Lucida Fax",Font.PLAIN,18)));
			firstname.setBorder(BorderFactory.createTitledBorder(BorderFactory.createRaisedSoftBevelBorder(), "First name", JTextField.RIGHT, JTextField.LEFT, new Font("Lucida Fax",Font.HANGING_BASELINE,12), Color.black));
			firstname.setForeground(Color.black);
			
		}
		
        if(e.getSource()==lastname) {
			
        	if(lastname.getText().equals("Last name here ")  || lastname.getText().equals("Necessary"))
        	lastname.setText("");
        	lastname.setFont((new Font("Lucida Fax",Font.PLAIN,18)));
        	lastname.setBorder(BorderFactory.createTitledBorder(BorderFactory.createRaisedSoftBevelBorder(), "Last name", JTextField.RIGHT, JTextField.LEFT, new Font("Lucida Fax",Font.HANGING_BASELINE,12), Color.black));
			lastname.setForeground(Color.black);
			
		}
        if(e.getSource()==user) {
			
        	if(user.getText().equals("Username here ")  || user.getText().equals("Necessary"))
    		user.setText("");
			user.setFont((new Font("Lucida Fax",Font.PLAIN,18)));
			user.setBorder(BorderFactory.createTitledBorder(BorderFactory.createRaisedSoftBevelBorder(), "Username", JTextField.RIGHT, JTextField.LEFT, new Font("Lucida Fax",Font.HANGING_BASELINE,12), Color.black));
			user.setForeground(Color.black);
			
			
		}
		
        if(e.getSource()==pass) {
			
			if(pass.getText().equals("Password here ") || pass.getText().equals("Password doesn't match")  || pass.getText().equals("Necessary")) {
				pass.setText("");
	        	
			}	
				pass.setEchoChar('•');
				pass.setFont(null);
				pass.setBorder(BorderFactory.createTitledBorder(BorderFactory.createRaisedSoftBevelBorder(), "Password", JTextField.RIGHT, JTextField.LEFT, new Font("Lucida Fax",Font.HANGING_BASELINE,12), Color.black));
				pass.setForeground(Color.black);
			
		}
        if(e.getSource()==pass2){
			
        	
			
        	if(pass2.getText().equals("Re-type password")  || pass2.getText().equals("Password doesn't match")  || pass2.getText().equals("Necessary")) {
        		
        		pass2.setText("");
        	    pass2.setEchoChar('•');
        	}
        	    c.setEnabled(true);
        	    
    			pass2.setFont(null);
    			
    			pass2.setBorder(BorderFactory.createTitledBorder(BorderFactory.createRaisedSoftBevelBorder(), "Confirm password", JTextField.RIGHT, JTextField.LEFT, new Font("Lucida Fax",Font.HANGING_BASELINE,12), Color.black));
    			pass2.setForeground(Color.black);
		}
        if(e.getSource()==phone) {
        	
        	if(phone.getText().equals("Phone no. (Optional)"))
            	phone.setText("");
    			phone.setFont((new Font("Lucida Fax",Font.PLAIN,18)));
    			phone.setBorder(BorderFactory.createTitledBorder(BorderFactory.createRaisedSoftBevelBorder(),"Phone no.", JTextField.RIGHT, JTextField.LEFT, new Font("Lucida Fax",Font.HANGING_BASELINE,12), Color.black));
    			phone.setForeground(Color.black);
        }
        
        if(e.getSource()==((JTextField)birth.getDateEditor().getUiComponent())) {
        	
        	Color c=((JTextField)birth.getDateEditor().getUiComponent()).getForeground();
        	if(c==Color.green) {
				((JTextField)birth.getDateEditor().getUiComponent()).setBorder(BorderFactory.createEtchedBorder(0));
				
			}
        	if(((JTextField)birth.getDateEditor().getUiComponent()).getText().equals("Birthdate (Optional)"))
        		((JTextField)birth.getDateEditor().getUiComponent()).setText("");
        		
        		((JTextField)birth.getDateEditor().getUiComponent()).setForeground(Color.black);
        }
        if(e.getSource()==question ) {
			
			if(question.getText().equals("Question here (Optional)"))
				question.setText("");
				question.setFont((new Font("Lucida Fax",Font.PLAIN,18)));
				question.setBorder(BorderFactory.createTitledBorder(BorderFactory.createRaisedSoftBevelBorder(), "Question", JTextField.RIGHT, JTextField.LEFT, new Font("Lucida Fax",Font.HANGING_BASELINE,12), Color.black));
				question.setForeground(Color.black);
			
		}
        if(e.getSource()==answer ) {
			
			if(answer.getText().equals("Answer here (Optional)"))
				answer.setText("");
				answer.setFont((new Font("Lucida Fax",Font.PLAIN,18)));
				answer.setBorder(BorderFactory.createTitledBorder(BorderFactory.createRaisedSoftBevelBorder(), "Answer", JTextField.RIGHT, JTextField.LEFT, new Font("Lucida Fax",Font.HANGING_BASELINE,12), Color.black));
				answer.setForeground(Color.black);
			
		}
		
	}




	@Override
	public void focusLost(FocusEvent e) {
		

		if(e.getSource()==firstname) {

			firstname.setBorder(BorderFactory.createEtchedBorder(0));
			if(firstname.getText().equals("")) {
				
				firstname.setText("First name here ");
        		firstname.setForeground(new Color(0,0,0,150));
        		firstname.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,23));
			}
			else
			firstname.setFont(new Font("Lucida Fax",Font.PLAIN,23));
		}
		
        if(e.getSource()==lastname) {

        	lastname.setBorder(BorderFactory.createEtchedBorder(0));
        	if(lastname.getText().equals("")) {
        		
        		lastname.setText("Last name here ");
        		lastname.setForeground(new Color(0,0,0,150));
        		lastname.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,23));
        	}
        	else {
        		
        		
        		lastname.setFont(new Font("Lucida Fax",Font.PLAIN,23));
        	}
        	
			
		}
        if(e.getSource()==user) {
			
        	user.setBorder(BorderFactory.createEtchedBorder(0));
        	if(user.getText().equals("")) {
        		
        		
        		user.setText("Username here ");
        		user.setForeground(new Color(0,0,0,150));
        		user.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,23));
        		
        	}
    		
        	else
        	user.setFont(new Font("Lucida Fax",Font.PLAIN,23));
			
		}
		
        if(e.getSource()==pass) {
        	pass.setBorder(BorderFactory.createEtchedBorder(0));
        	if(pass.getText().equals("")) {
        		pass.setEchoChar((char)0);
        		pass.setText("Password here ");
        		pass.setForeground(new Color(0,0,0,150));
        		pass.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,23));
        	}
        	
        	else if(pass.getText().equals("Password doesn't match")) {
        		
        		pass.setEchoChar((char)0);
    			pass.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,20));
    			pass.setBorder(BorderFactory.createLineBorder(Color.RED, 3));
    			pass.setForeground(Color.red);
        	}
        }
        if(e.getSource()==pass2) {
        	
        	pass2.setBorder(BorderFactory.createEtchedBorder(0));
        	c.setEnabled(false);
        	if(pass2.getText().equals("")) {
        		 pass2.setText("Re-type password");
        		 pass2.setEchoChar((char)0);
         		 pass2.setForeground(new Color(0,0,0,150));
         		 pass2.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,23));
        	}
           
        	
        	else {
        		c.setSelected(false);
    			pass2.setFont(null);
    			if(!pass2.getText().equals("Password doesn't match"))
    			pass2.setEchoChar('•');
    			else {
    				pass2.setEchoChar((char)0);
    				pass2.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,20));
    				pass2.setBorder(BorderFactory.createLineBorder(Color.RED, 3));
    				pass2.setForeground(Color.red);
    			}
    				
        	}
			
        	
			
		}
        if(e.getSource()==phone) {
        	phone.setBorder(BorderFactory.createEtchedBorder(0));
			
        	if(phone.getText().equals("")) {
        		
        		phone.setText("Phone no. (Optional)");
        		phone.setForeground(new Color(0,0,0,150));
        		phone.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,23));
        	}
            
        	
        	else {
        		
        		phone.setFont(new Font("Lucida Fax",Font.PLAIN,23));
        	}
        	
			
		}
        
        if(e.getSource()==((JTextField)birth.getDateEditor().getUiComponent())) {
        	
        	((JTextField)birth.getDateEditor().getUiComponent()).setBorder(BorderFactory.createEtchedBorder(0));
			
        	if(((JTextField)birth.getDateEditor().getUiComponent()).getText().equals("")) {
        		((JTextField)birth.getDateEditor().getUiComponent()).setText("Birthdate (Optional)");
        		((JTextField)birth.getDateEditor().getUiComponent()).setForeground(new Color(0,0,0,150));
        		((JTextField)birth.getDateEditor().getUiComponent()).setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,23));
        	}
            
        	
        	else {
        		
        		((JTextField)birth.getDateEditor().getUiComponent()).setFont(new Font("Lucida Fax",Font.PLAIN,23));
        	}
        
			
		}
        if(e.getSource()==question) {

			question.setBorder(BorderFactory.createEtchedBorder(0));
			if(question.getText().equals("")) {
				
				question.setText("Question here (Optional)");
				question.setForeground(new Color(0,0,0,150));
				question.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,20));
			}
			else
				question.setFont(new Font("Lucida Fax",Font.PLAIN,23));
		}
        if(e.getSource()==answer) {

        	answer.setBorder(BorderFactory.createEtchedBorder(0));
			if(answer.getText().equals("")) {
				
				answer.setText("Answer here (Optional)");
				answer.setForeground(new Color(0,0,0,150));
				answer.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,20));
			}
			else
				answer.setFont(new Font("Lucida Fax",Font.PLAIN,23));
		}
		
	}
	@Override
	public void mouseClicked(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}




	@Override
	public void mouseEntered(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}




	@Override
	public void mouseExited(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}




	@Override
	public void mousePressed(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}




	@Override
	public void mouseReleased(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}




	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
			

	}




	@Override
	public void keyReleased(KeyEvent arg0) {
		// TODO Auto-generated method stub
		
	}




	@Override
	public void keyTyped(KeyEvent e) {
		
		if(e.getSource()==phone) {
			
			if(!Character.isDigit(e.getKeyChar()))
			e.consume();

		}
	}




	@Override
	public void actionPerformed(ActionEvent e) {

		if(e.getSource()==c) {
			
			if(c.isSelected()) {
				
				pass2.setFont((new Font("Lucida Fax",Font.PLAIN,18)));
				pass2.setEchoChar((char)0);
				
			}
			else{

				pass2.setFont(null);
				pass2.setEchoChar('•');
			}
		}
		
		if(e.getSource()==cancelb) {
			
			if( !firstname.getText().equals("First name here ")) {
				firstname.setText("");
			}
			if( !lastname.getText().equals("Last name here ")) {
	        	lastname.setText("");
			}
			if(!user.getText().equals("Username here ")) {
	    		user.setText("");
			}
			if( !pass.getText().equals("Password here ")) {
				pass.setText("");
			}
			if( !pass2.getText().equals("Re-type password")) {
				pass2.setText("");
			}
			if( !phone.getText().equals("Phone no. (Optional)")) {
            	phone.setText("");
			}
			if( !question.getText().equals("Question here (Optional)")) {
            	question.setText("");
			}
			if( !answer.getText().equals("Answer here (Optional)")) {
            	answer.setText("");
			}
		
			
		}
		if(e.getSource()==create) {


			
			if(firstname.getText().equals("First name here ") || firstname.getText().equals("") ) {
				
					firstname.setText("Necessary");
					firstname.setBorder(BorderFactory.createLineBorder(Color.RED, 3));
					firstname.setForeground(Color.red);
			}
			if(lastname.getText().equals("Last name here ") || lastname.getText().equals("") ) {
				
				lastname.setText("Necessary");
				lastname.setBorder(BorderFactory.createLineBorder(Color.RED, 3));
				lastname.setForeground(Color.red);
			}
			if(user.getText().equals("Username here ") || user.getText().equals("") ) {
				
				user.setText("Necessary");
				user.setBorder(BorderFactory.createLineBorder(Color.RED, 3));
				user.setForeground(Color.red);
			}
			if(pass.getText().equals("Password here ") || pass.getText().equals("") ) {
				
				pass.setText("Necessary");
				pass.setBorder(BorderFactory.createLineBorder(Color.RED, 3));
				pass.setForeground(Color.red);
			}
			if(pass2.getText().equals("Re-type password") || pass2.getText().equals("") ) {
				
				pass2.setText("Necessary");
				pass2.setBorder(BorderFactory.createLineBorder(Color.RED, 3));
				pass2.setForeground(Color.red);
			}
			text78.requestFocus(true);
			if(pass.getText().equals(pass2.getText())) {
				
				if(pass.getText().length()>=8) {
					
					
					String new_username=user.getText();
					XML obj=new XML();
					boolean exist_username = false;
					try {
						exist_username = obj.check_for_useraname(new_username);
					} catch (ClassNotFoundException | IOException e2) {}
					
					
						
						System.out.println("At the bhejne wala block of code");
						
						String first_name=firstname.getText();
						String last_name=lastname.getText();
						
						String new_password=pass.getText();
						if(! first_name.equals("Necessary") && ! last_name.equals("Necessary") && !new_username.equals("Necessary") && !new_password.equals("Necessary") && !pass2.getText().equals("Necessary"))
						{
							
							
							if(!exist_username)
							{
								String phone_number=phone.getText();
								if(phone_number.equals("Phone no. (Optional)"))
								phone_number="No Phone";
								
								String birth_date=((JTextField)birth.getDateEditor().getUiComponent()).getText();
								if(birth_date.equals("Birthdate (Optional)"))
								birth_date="No Birth";
								
								String security_question=question.getText();
								if(security_question.equals("Question here (Optional)"))
								security_question="No Question";
								
								String security_answer=answer.getText();
								if(security_answer.equals("Answer here (Optional)"))
								security_answer="No Answer";

								XML xml=new XML();
								try {
									xml.CreateNewAccout(first_name, last_name, new_username, new_password,phone_number,birth_date,security_question,security_answer);
								} catch (ClassNotFoundException | IOException e1) {}
								JOptionPane.showMessageDialog(null, "Account Created !");
								frame5.dispose();
								new Login_System().LoginSystem();
							}
							else if(!new_username.equals("Necessary"))
							JOptionPane.showMessageDialog(null, "Username   -:  \""+user.getText()+"\" is not available");
							
							
						}
					
					
				}
				else 
				JOptionPane.showMessageDialog(null, "Password must be longer than 7 digits !");	
				
				
			}
			else if( !pass.getText().equals("Password here ") && !pass2.getText().equals("Re-type password")){
				
				pass.setText("Password doesn't match");
				pass.setEchoChar((char)0);
    			pass.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,20));
    			pass.setBorder(BorderFactory.createLineBorder(Color.RED, 3));
    			pass.setForeground(Color.red);
				
				pass2.setText("Password doesn't match");
				pass2.setEchoChar((char)0);
				pass2.setFont(new Font("Lucida Fax",Font.HANGING_BASELINE,20));
				pass2.setBorder(BorderFactory.createLineBorder(Color.RED, 3));
				pass2.setForeground(Color.red);
				
			}
			
			
		}
		
		
			//.ln(((JTextField)birth.getDateEditor().getUiComponent()).getText());
			
		
	}

}