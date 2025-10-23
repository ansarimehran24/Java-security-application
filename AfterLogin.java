package Final_Folder;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTextArea;
import javax.swing.ScrollPaneConstants;
import javax.swing.filechooser.FileNameExtensionFilter;

public class AfterLogin implements MouseListener,ActionListener//To do Accounts and encryption
{

	
	int counter,location,x,y,c,change[];
	String[] names,file_path;
	JFrame frame4;
	JButton impor2,export,openEditor,logout;
	JPanel panel;
	JScrollPane scrollpane2;
	JLabel label1,innerlabel[],prelabel,rough;
	JPopupMenu pop;
	JMenuItem popi,popi2,popi3,popi4,popi5,popi6,popi7;
	
	File selected_file;
	
	JMenuBar menu;
	JMenu File,quit,help;
	JMenuItem Save,Import,Exit,Quit,About,Complaints;
	
	
	
	JTextArea preview;
	JScrollPane scrollpane;
	
	File file;
	XML xml=new XML();
	static AfterLogin obj=new AfterLogin();
	
	public static void main(String[] args)
	{
		obj.frameOpener();
	}

	public void frameOpener() {
		
		//--------------------------menu-----------------------//
		
				Import =new JMenuItem("Import");
				Import.addActionListener(this);
				Save=new JMenuItem("Export");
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
		
		logout =new JButton("Log Out");
		logout.setBounds(1200,630,100,30);
		logout.setBorder(BorderFactory.createRaisedBevelBorder());
		logout.setFont(new Font("BankGothic Md BT",Font.BOLD,13));
		logout.setFocusable(false);
		logout.setCursor(new Cursor(Cursor.HAND_CURSOR));
		logout.addActionListener(this);
		
				
				
				
		openEditor =new JButton("Text Editor");
		openEditor.setBounds(900,10,100,30);
		openEditor.setBorder(BorderFactory.createRaisedBevelBorder());
		openEditor.setFont(new Font("BankGothic Md BT",Font.BOLD,13));
		openEditor.setFocusable(false);
		openEditor.setCursor(new Cursor(Cursor.HAND_CURSOR));
		openEditor.addActionListener(this);
				
				
				
				
		export =new JButton("Export");
		export.setBounds(1200,10,100,30);
		export.setBorder(BorderFactory.createRaisedBevelBorder());
		export.setFont(new Font("BankGothic Md BT",Font.BOLD,15));
		export.setFocusable(false);
		export.setCursor(new Cursor(Cursor.HAND_CURSOR));
		export.addActionListener(this);
				
				
		impor2 =new JButton("Import");
		impor2.setBounds(20,10,100,30);
		impor2.setBorder(BorderFactory.createRaisedBevelBorder());
		impor2.setFont(new Font("BankGothic Md BT",Font.BOLD,15));
		impor2.setFocusable(false);
		impor2.setCursor(new Cursor(Cursor.HAND_CURSOR));
		impor2.addActionListener(this);
		
		
		prelabel=new JLabel("Preview :- ");
		prelabel.setBounds(600,45,200,40);
		prelabel.setFocusable(false);
		prelabel.setOpaque(true);
		prelabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
		prelabel.setFont(new Font("Maiandra GD",Font.BOLD,30));
		prelabel.setForeground(Color.black);
		prelabel.addMouseListener(this);		
		
		preview=new JTextArea();
		preview.setFont(new Font("Dutch801 Rm BT",Font.PLAIN,20));
		preview.setEditable(false);
		preview.setLineWrap(true);
		
		scrollpane=new JScrollPane(preview);
		scrollpane.setBounds(600,90,600,500);
		scrollpane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
		
		
		
		
	//-----------------------------menu-------------------------//
		JSeparator s=new JSeparator();
		
		popi=new JMenuItem("Preview");
		popi2=new JMenuItem("Open in Editor");
		popi3=new JMenuItem("Remove");
		popi4=new JMenuItem("Rename");
		popi5=new JMenuItem("Show file location");
		popi6=new JMenuItem("Delete");
		popi7=new JMenuItem("Export ");
		
		popi.addActionListener(this);
		popi2.addActionListener(this);
		popi3.addActionListener(this);
		popi4.addActionListener(this);
		popi5.addActionListener(this);
		popi6.addActionListener(this);
		popi7.addActionListener(this);
		
		
		pop=new JPopupMenu();
		pop.addMouseListener(this);
		pop.add(popi);
		pop.add(popi2);
		pop.add(popi3);
		pop.add(popi4);
		pop.add(popi5);
		pop.add(popi6);
		pop.add(s);
		pop.add(popi7);
	
//-----------------------------menu-------------------------//
		
		
		int j=0,kla=0,carAt2=0,carAt=0;
		String temp ="",name1="",path1="";
		
		
		
		FileInputStream foo;
		ObjectInputStream ooo;
		Number n=new Number();
		
		try
		{
			foo = new FileInputStream("extract\\com.ser");
			ooo=new ObjectInputStream(foo);
			n=(Number)ooo.readObject();
			foo.close();
			ooo.close();
			
		}
		
		catch (IOException | ClassNotFoundException e1) {}
		
		counter=n.number;
		
		names=new String[counter];
		file_path=new String[counter];
		
		//System.out.println("Absolute  Counter -: "+counter);
		
		if(counter!=0)
		{
			
			
			for(int i=0;i<n.name.length();i++)
			{
				name1+=n.name.charAt(i);
				if(i>=13) {
					
					temp=n.name.substring(j,i);
					j++;
				}
				if(temp.equals("fhkjhhkpubhgd")) {

					carAt=i;
					names[kla]=n.name.substring(carAt2,(carAt-13));
					carAt2=i;
					kla++;
					name1="";
				}
				names[names.length-1]=n.name.substring(carAt);
			}
			
			j=0;
			kla=0;
			carAt2=0;
			carAt=0;
			temp="";
			
			for(int i=0;i<n.path.length();i++)
			{
				path1+=n.path.charAt(i);
				if(i>=13) {
					
					temp=n.path.substring(j,i);
					j++;
				}
				if(temp.equals("fhkjhhkpubhgd")) {

					carAt=i;
					file_path[kla]=n.path.substring(carAt2,(carAt-13));
					carAt2=i;
					kla++;
					path1="";
				}
				file_path[file_path.length-1]=n.path.substring(carAt);
			}
		}
		
		innerlabel=new JLabel[counter];
		//System.out.println("Counter ="+counter);
		x=10;
		y=10;
		c=0;
		if(counter!=0)
		{
			for(int i=0;i<counter;i++)
			{
				c++;
				innerlabel[i]=new JLabel();
				String tn="";
				for(int j1=0;j1<=names[i].length()-5;j1++)
				tn+=names[i].charAt(j1);
				innerlabel[i].setText(tn);
				innerlabel[i].setLocation(x,y);
				innerlabel[i].setName(file_path[i]);
				innerlabel[i].setPreferredSize(new Dimension(120,40));
			    innerlabel[i].setFocusable(false);
			    innerlabel[i].setBackground(Color.lightGray);
			    innerlabel[i].setOpaque(true);
			    innerlabel[i].setCursor(new Cursor(Cursor.HAND_CURSOR));
				innerlabel[i].setFont(new Font("Maiandra GD",Font.BOLD,25));
				innerlabel[i].setForeground(Color.black);
				innerlabel[i].setBorder(BorderFactory.createRaisedBevelBorder());
				innerlabel[i].addMouseListener(this);
				y+=25;
				
			}
		}
		
		
		label1=new JLabel("Total File(s) :- "+counter);
		label1.setBounds(200,10,400,30);
		label1.setFocusable(false);
		label1.setOpaque(true);
		label1.setCursor(new Cursor(Cursor.HAND_CURSOR));
		label1.setFont(new Font("Maiandra GD",Font.BOLD,25));
		label1.setForeground(Color.black);
		label1.addMouseListener(this);
		
	//--------------------------------Rough------------------------//
		
		rough=new JLabel("Rough");
		rough.setBounds(20000,0,0,0);
		rough.setFocusable(true);
		rough.setOpaque(true);
		rough.setCursor(new Cursor(Cursor.HAND_CURSOR));
		rough.setFont(new Font("Maiandra GD",Font.BOLD,25));
		rough.setForeground(Color.black);
		rough.addMouseListener(this);
		
		
	//------------------------------Rough------------------------//
        panel=new JPanel();
        if(counter!=0)
		panel.setPreferredSize(new Dimension(0,innerlabel[innerlabel.length-1].getY()));
        else
        panel.setPreferredSize(new Dimension(0,0));
		//System.out.println(innerlabel[innerlabel.length-1].getY());
		panel.setLayout(new FlowLayout(FlowLayout.LEADING,30,30));
		for(int i=0;i<innerlabel.length;i++) {
			
			panel.add(innerlabel[i]);
		}
		
		panel.setBackground(Color.cyan);
		

		scrollpane2=new JScrollPane(panel);
		scrollpane2.setBounds(20,50,500,600);
		scrollpane2.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
		
		
		
		/*ImageIcon w=new ImageIcon("extract\\wall.jpg");
		Image img=w.getImage();
		Image temp=img.getScaledInstance(1200,600,Image.SCALE_SMOOTH);
		
		w=new ImageIcon(temp);
		
		JLabel wallpaper=new JLabel("",w,JLabel.CENTER);
	
		wallpaper.setBounds(0,0,1200,600);
		
		*/
        frame4=new JFrame("File Chooser !");
		
		
		frame4.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame4.setSize(2000,740);
		frame4.setResizable(true);
		frame4.setExtendedState(JFrame.MAXIMIZED_BOTH);
		frame4.setLayout(null);
		//frame4.add(wallpaper);
		frame4.add(scrollpane2);
		frame4.add(impor2);
		frame4.add(label1);
		frame4.add(prelabel);
		frame4.add(scrollpane);
		frame4.add(export);
		frame4.add(logout);
		frame4.add(rough);
		frame4.add(openEditor);
		frame4.setJMenuBar(menu);
		frame4.setLocationRelativeTo(null);
		frame4.setVisible(true);
	}

	
	@Override
	public void mouseClicked(MouseEvent e)
	{
		
		String file_location;
		for(int i=0;i<innerlabel.length;i++)
		{
			
			if(e.getSource()==innerlabel[i])
			{
				
				innerlabel[i].setBorder(BorderFactory.createLoweredBevelBorder());
				innerlabel[i].setBackground(Color.GRAY);
				file_location=innerlabel[i].getName();
				file=new File(file_location);
				location=i;
				
				if(e.getClickCount()==2 && e.getButton()==1)
				{
					new TextEditor().textArea(file);
					frame4.dispose();
				}
			}
			
			if(e.getButton()==3)
			{
				for(int j=0;j<innerlabel.length;j++)
				if(e.getSource()==innerlabel[j])
				pop.show(innerlabel[j],e.getX(),e.getY());
			}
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
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e)
	{
		innerlabel[location].setBorder(BorderFactory.createRaisedBevelBorder());
		innerlabel[location].setBackground(Color.lightGray);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(e.getSource()==impor2 ||e.getSource()==Import)
		{
			
			
			
			FileNameExtensionFilter filter = new FileNameExtensionFilter("TEXT FILES", "txt", "text");
			
			JFileChooser chooser=new JFileChooser();
			chooser.setFocusable(false);
			chooser.setDialogTitle("Import");
			chooser.setCursor(new Cursor(Cursor.HAND_CURSOR));
			chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
			chooser.setAcceptAllFileFilterUsed(false);
			chooser.setFileFilter(filter);
			int choice=chooser.showDialog(null,"Import");
			
			if(choice==JFileChooser.APPROVE_OPTION)
			{
				selected_file=chooser.getSelectedFile();
				
				counter++;
				
				xml.saver(counter,selected_file.getAbsolutePath(),selected_file.getName());
				
				
				frame4.dispose();
				obj.frameOpener();
			}
		}
		
		if(e.getSource()==openEditor || e.getSource()==popi2)
		{
			new TextEditor().textArea(file);
			frame4.dispose();
		}
		
		if(e.getSource()==popi)
		{
			String d="";
			FileReader reader;
			try {
				reader = new FileReader(file);
				int cont=reader.read();
				while(cont!=-1)
				{
					d+=(char)cont;
					cont=reader.read();
				}
				
			} catch ( IOException e1) {
				
				e1.printStackTrace();
			}
			
			preview.setText(d);
		}
		if(e.getSource()==popi3)
		{
			counter--;
			xml.delete(counter,location,names,file_path);
			frame4.dispose();
			obj.frameOpener();
		}
		if(e.getSource()==popi4)
		{
			
		
			String newname=JOptionPane.showInputDialog(null, "Enter new name -: ");
			if(newname.equals(""))
			newname="(No name :( )";
		
			
			ArrayList<Integer> rename=new ArrayList<>();
			
			for(int i=0;i<innerlabel.length;i++)
			{
				if(innerlabel[i].getName().equals(file.getAbsolutePath()))
				{
					innerlabel[i].setText(newname);
					rename.add(i);
				}
			}
			
			int temp_length=file.getName().length();
			String temp_name=file.getName();
			String tl="";
			String temp_location=file.getAbsolutePath(); 
			int temp_location_length=file.getAbsolutePath().length(); 
			
			
			for(int i=0;i<temp_location_length-temp_length;i++)
			{
				tl+=temp_location.charAt(i);
			}
			if( !newname.equals(null))
			{
				file.renameTo(new File(tl+newname+".txt"));
				xml.change(rename,file_path,tl+newname+".txt",names,newname+".txt");
				
				frame4.dispose();
				obj.frameOpener();
			}
		}
		if(e.getSource()==popi5)
		{
			JFileChooser chooser=new JFileChooser(file);
			chooser.setDialogTitle("Location  -:  "+file);
			chooser.setControlButtonsAreShown(false);
			chooser.setFocusable(false);
			chooser.setAcceptAllFileFilterUsed(false);
			chooser.showDialog(null,null);
		}
		if(e.getSource()==popi6)
		{
			counter--;
			file.delete();
			xml.delete(counter,location,names,file_path);
			frame4.dispose();
			obj.frameOpener();
		}
		if(e.getSource()==popi7 || e.getSource()==Save || e.getSource()==export)
		{
			String t="";
			JFileChooser saver=new JFileChooser();
			saver.setFocusable(false);
			saver.setCursor(new Cursor(Cursor.HAND_CURSOR));
			saver.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
			int response=saver.showDialog(null,"Export");
			ArrayList<Integer> new_fil_path =new ArrayList<>();
			if(response==JFileChooser.APPROVE_OPTION)
			{
				t+=saver.getSelectedFile()+"\\"+innerlabel[location].getText()+".txt";
				for(int i=0;i<innerlabel.length;i++)
				{
					if(innerlabel[i].getName().equals(file.getAbsolutePath()))
					{
						innerlabel[i].setName(t);
						new_fil_path.add(i);
					}
				}
				file.renameTo(new File(t));
				xml.file_path_changer(new_fil_path,names, file_path, t);
			}
		}
		if(e.getSource()==logout)
		System.exit(0);
	}
}