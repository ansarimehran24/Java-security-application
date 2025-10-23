package Final_Folder;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ScrollPaneConstants;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.filechooser.FileNameExtensionFilter;

import com.sun.speech.freetts.Voice;
import com.sun.speech.freetts.VoiceManager;

public class TextEditor implements ActionListener ,FocusListener{

	
	String one;
	boolean has_file,area_is_full,filenamefocus,f2;
	File area_file;
	JFileChooser chooser;
	JButton impor,back,colorbutton,read,saveb,focus;
	JFrame frame3;
	JTextArea area;
	JScrollPane scrollpane,scrollpane2;
	JSpinner spinner;
	JComboBox box;
	JMenuBar menu;
	JMenu File,quit,help;
	JMenuItem Save,Import,Exit,Quit,About,Complaints;
	JLabel fontlabel,textlabel,colorlabel,current;
	JTextField filename;

	
	
	public void textArea(File file)
	{
		if(file!=null)
		{
			has_file=true;
			area_file=file;
		}
		String display="";
		if(file!=null)
		{
			try {
				FileReader reader=new FileReader(file);
				int cont=reader.read();
				while(cont!=-1)
				{
					display+=(char)cont;
					cont=reader.read();
				}
				reader.close();
				System.out.println(display);
			} catch ( IOException e1) {}
		}
		
		
		
		focus=new JButton();
		focus.setFocusable(true);
		focus.setBounds(20000,20000,1,1);
		
		
		
		
		
		colorlabel=new JLabel("Text Color :-");
		colorlabel.setBounds(150,1,200,40);
		colorlabel.setFocusable(false);
		colorlabel.setFont(new Font("Maiandra GD",Font.BOLD,25));
		colorlabel.setForeground(Color.black);
		
		textlabel=new JLabel("Text Font :-");
		textlabel.setBounds(450,1,200,40);
		textlabel.setFocusable(false);
		textlabel.setFont(new Font("Maiandra GD",Font.BOLD,25));
		textlabel.setForeground(Color.black);
		
		
		
		
		textlabel.setBounds(450,1,200,40);
		textlabel.setFocusable(false);
		textlabel.setFont(new Font("Maiandra GD",Font.BOLD,25));
		textlabel.setForeground(Color.black);
		
		
		//--------------------------menu-----------------------//
		
		Import =new JMenuItem("Import");
		Import.addActionListener(this);
		Save=new JMenuItem("Save");
		Save.setFocusable(true);
		Save.addActionListener(this);
		Exit=new JMenuItem("Exit");
		Exit.addActionListener(this);
		
		Quit=new JMenuItem("Exit");
		Quit.addActionListener(this);
		
		About=new JMenuItem("About");
		About.addActionListener(this);
		Complaints=new JMenuItem("Complaints");
		Complaints.addActionListener(this);
		
		
		help=new JMenu("Help");
		help.add(About);
		help.add(Complaints);
		quit=new JMenu("Quit");
		quit.add(Quit);
		
		File=new JMenu("File");
		File.add(Import);
		File.add(Save);
		File.add(Exit);
		
		
		
		menu=new JMenuBar();
		menu.setBorder(BorderFactory.createRaisedBevelBorder());
		menu.add(File);
		menu.add(quit);
		menu.add(help);
    
		//--------------------------menu-----------------------//
		
		area=new JTextArea();
		if(file!=null)
		{
			area.setText(display);
		}
		area.setFont(new Font("MV Boli",Font.PLAIN,30));
		area.setLineWrap(true);
		area.addFocusListener(this);
		
		spinner =new JSpinner();
		spinner.setBounds(1000,10,60,30);
		spinner.setFont(new Font("MV Boli",Font.BOLD,17));
		spinner.setValue(30);
		spinner.setCursor(new Cursor(Cursor.HAND_CURSOR));
		spinner.setFocusable(false);
		
		spinner.addChangeListener( e-> area.setFont(new Font(area.getFont().getFamily(),Font.PLAIN,(int)spinner.getValue())));
		
		scrollpane=new JScrollPane(area);
		scrollpane.setBounds(10,50,1350,570);
		scrollpane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
		scrollpane.addFocusListener(this);
		
		fontlabel=new JLabel("Text Size :-");
		fontlabel.setBounds(855,1,200,40);
		fontlabel.setFocusable(false);
		fontlabel.setFont(new Font("Maiandra GD",Font.BOLD,25));
		fontlabel.setForeground(Color.black);
		
		filename =new JTextField();
		if(file!=null)
		{
			filename.setEnabled(false);
		}
		filename.setText("     Set File name here");
		filename.setBounds(50,630,250,40);
		filename.setFont(new Font("Maiandra GD",Font.BOLD,20));
		filename.setForeground(new Color(0,0,0,80));
		filename.setEnabled(false);
		filename.addFocusListener(this);
		if(area_file!=null)
		filename.setVisible(false);
		
        
    
		
		
		
		read =new JButton("Read");
		read.setBounds(1250,10,100,30);
		read.setBorder(BorderFactory.createRaisedBevelBorder());
		read.setFont(new Font("BankGothic Md BT",Font.BOLD,15));
		read.setFocusable(false);
		read.setCursor(new Cursor(Cursor.HAND_CURSOR));
		read.addActionListener(this);
		
		saveb =new JButton("Save");
		saveb.setBounds(1100,10,100,30);
		saveb.setBorder(BorderFactory.createRaisedBevelBorder());
		saveb.setFont(new Font("BankGothic Md BT",Font.BOLD,15));
		saveb.setFocusable(true);
		saveb.setCursor(new Cursor(Cursor.HAND_CURSOR));
		saveb.addActionListener(this);
		
		
		
	    impor =new JButton("Import");
		impor.setBounds(20,10,100,30);
		impor.setBorder(BorderFactory.createRaisedBevelBorder());
		impor.setFont(new Font("BankGothic Md BT",Font.BOLD,15));
		impor.setFocusable(false);
		impor.setCursor(new Cursor(Cursor.HAND_CURSOR));
		impor.addActionListener(this);
		
		
		
		colorbutton =new JButton("Color");
		colorbutton.setBounds(320,10,70,30);
		colorbutton.setBorder(BorderFactory.createRaisedBevelBorder());
		colorbutton.setFont(new Font("BankGothic Md BT",Font.BOLD,15));
		colorbutton.setFocusable(false);
		colorbutton.setCursor(new Cursor(Cursor.HAND_CURSOR));
		colorbutton.addActionListener(new ActionListener() {

		@Override
		public void actionPerformed(ActionEvent e) {
				if(e.getSource()==colorbutton) {
					JColorChooser cc=new JColorChooser();
					area.setForeground(cc.showDialog(null,"Choose a Font Color",Color.black));
				}
			}
			
		});

		String font[]= GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
		box=new JComboBox(font);
		box.setBounds(600,10,200,30);
		box.setSelectedItem("MV Boli");
		box.setFocusable(false);
		box.setCursor(new Cursor(Cursor.HAND_CURSOR));
		box.addActionListener( e -> area.setFont(new Font((String)box.getSelectedItem(),Font.PLAIN,(int)spinner.getValue())));
		
		
		
		back =new JButton("Back");
		back.setBounds(1230,630,100,30);
		back.setBorder(BorderFactory.createRaisedBevelBorder());
		back.setFont(new Font("BankGothic Md BT",Font.BOLD,15));
		back.setFocusable(false);
		back.setCursor(new Cursor(Cursor.HAND_CURSOR));
		back.addActionListener(this);
		
		
		
		current=new JLabel();
		if(file==null)
		{
			current.setText("                      Currently no working File ");
			current.setBounds(350,630,850,40);
		}
		
		else
		{
			current.setText("Current working File :- "+file.getAbsolutePath());
			current.setBounds(20,630,1150,40);
		}
		
		
		current.setFocusable(false);
		current.setFont(new Font("Maiandra GD",Font.BOLD,25));
		current.setForeground(Color.black);
		
		
		
		frame3=new JFrame("File Editor");
		
		
		frame3.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame3.setSize(2000,740);
		frame3.setResizable(true);
		frame3.setExtendedState(JFrame.MAXIMIZED_BOTH);
		frame3.setLayout(null);
		frame3.add(impor);
		frame3.add(back);
		frame3.add(read);
		frame3.add(saveb);
		frame3.add(colorbutton);
		frame3.add(scrollpane);
		frame3.add(spinner);
		frame3.add(box);
		frame3.add(focus);
		frame3.add(filename);
		frame3.add(fontlabel);
		frame3.add(textlabel);
		frame3.add(colorlabel);
		frame3.add(current);
		frame3.setJMenuBar(menu);
		frame3.setLocationRelativeTo(null);
		frame3.setVisible(true);
		
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(e.getSource()==read)
		{
			Voice voice;
			VoiceManager vm=VoiceManager.getInstance();
			voice=vm.getVoice("kevin16");
			voice.allocate();
			
			//voice.setPitch(100f);
			voice.setDurationStretch(1.05f);
			voice.speak(area.getText());
			
			
		}
		
		if(e.getSource()==impor ||e.getSource()==Import)
		{
			chooser=new JFileChooser();
			chooser.setCursor(new Cursor(Cursor.HAND_CURSOR));
			chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
			chooser.setDialogTitle("Import");
			chooser.setAcceptAllFileFilterUsed(false);
			chooser.setFileFilter(new FileNameExtensionFilter("TEXT FILES", "txt", "text"));
			int choice=chooser.showDialog(null,"Import");
			
			if(choice==JFileChooser.APPROVE_OPTION)
			{
				
				area_file=chooser.getSelectedFile();
				current.setText("Current working File :- "+area_file);
				current.setBounds(20,630,1150,40);
				try
				{
					FileReader reader=new FileReader(area_file);
					int cont=reader.read();
					String content="";
					while(cont!=-1)
					{
						content+=(char)cont;
						cont=reader.read();
					}
					area.setText(content);
					has_file=true;
					filename.setVisible(false);
				} 
				catch (FileNotFoundException e1){
					
					JOptionPane.showMessageDialog(null, "         File Not Found");
				}
				catch(IOException e1) {}
				}
		}
		if(e.getSource()==Exit && has_file|| e.getSource()==Quit && has_file)
		{
			String option[]= {"Exit","Save & Exit","Cancel"};
			int response=JOptionPane.showOptionDialog(null,"Exit Without Saving ?","EXIT ?",JOptionPane.WARNING_MESSAGE,JOptionPane.OK_CANCEL_OPTION,null,option,0);
			if(response==0) {
				System.exit(0);
			}
			else if(response==1) {
				try {
					
					FileWriter writer=new FileWriter(area_file);
					writer.write(area.getText());
					writer.close();
					System.exit(0);
				} catch (IOException e1) {

					e1.printStackTrace();
				}
			}
			
		}
		if(e.getSource()==Exit && has_file==false && area.getText().isEmpty() || e.getSource()==Quit && has_file==false && area.getText().isEmpty())
		{
			int response=JOptionPane.showConfirmDialog(null,"Exit ?");
			if(response==0)
			System.exit(0);
		}
		if(e.getSource()==saveb || e.getSource()==Save) 
		{
			if(has_file)
			{
			    try 
				{
					FileWriter writer=new FileWriter(area_file);
					if(area.getText().isEmpty())
					writer.write("");
					else
					writer.write(area.getText());
					writer.close();
					JOptionPane.showMessageDialog(null, "File Updated !");
				}
			    catch (IOException e1){}
		    }
			else
			{
				if(area.getText().isEmpty())
				{
					JOptionPane.showMessageDialog(null, "Please choose a file !");
				}
				else
				{
					if(filenamefocus)
					{
					    JFileChooser saver=new JFileChooser();
						saver.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
					    saver.setCursor(new Cursor(Cursor.HAND_CURSOR));
						int response=saver.showSaveDialog(null);

						if(response==JFileChooser.APPROVE_OPTION)
						{
						    try
							{
						        File making=new File(saver.getSelectedFile()+"\\"+one+".txt");
								boolean has=making.createNewFile();

								if(has)
								{
									JOptionPane.showMessageDialog(null, "File Created !");
									FileWriter writer=new FileWriter(making);
									writer.write(area.getText());
									writer.close();
								    area.setText("");
								    filename.setText("");
								    one="";
								    filenamefocus=false;
								}
								else
							    JOptionPane.showMessageDialog(null, "File already exist ! Please choose a different name .");
							}     
						    catch (IOException e1) {}
						}
					}
					else
					{
						
						if(f2)
						{
							JOptionPane.showMessageDialog(null,"Invalid name !");
						}
						else
						{
							JOptionPane.showMessageDialog(null,"Write a name for this new file below");
						}
							
					}
				}
			}
		}
		if(e.getSource()==back)
		{
			new AfterLogin().frameOpener();
			frame3.dispose();
		}
	}
	@Override
	public void focusGained(FocusEvent e)
	{
		
		if(e.getSource()==area && area_file==null)
		{
			filename.setEnabled(true);
		}
		
		
		if(e.getSource()==filename)
		{
			
			filename.setText(one);
			filename.setForeground(new Color(0,0,0));
			filename.setFont(new Font("Maiandra GD",Font.PLAIN,25));
		}
		
	}
	@Override
	public void focusLost(FocusEvent e)
	{
		if(e.getSource()==filename)
		{
			one=filename.getText();
			f2=true;
			if(!one.isEmpty() && one!=null )
			{
				filenamefocus=true;
			}
			
		}
			
		
	}
}