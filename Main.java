package Final_Folder;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;

public class Main implements ActionListener{

	
	File file;
	FileWriter writer;
    FileReader reader;
    ArrayList<Character> List,shuffledList;
    int ran=1;
    char[] letters;
    String encryptedvar="",decryptedvar="";
    String cryptedvar;
    static boolean first;
    
    JButton button;
    JFrame frame;
    
    
    static Main m=new Main();
	String filevar="";
	public static void main(String[] args) throws Exception {

		
		File f=new File("extract\\key.ser");
		if(!f.exists()) {
			System.out.println("At the exist block");
			first=true;
		}
		m.defaultkey();
		if(first) {
			
			m.keyMaking();
			m.fileChooser();
		}
		
		else if(!first)
		m.keyGetter();
		
		System.out.println("Done ! ");
	}
	void defaultkey() {
		List=new ArrayList<Character>();
        for(int i=32;i<127;i++)
        List.add((char)i);
	}
	void fileChooser() {
		
		
		
		
		button =new JButton("Choose a File !");
		button.setBounds(130,200,200,40);
		button.setFocusable(false);
		button.addActionListener(this);
		
		frame=new JFrame("Larry's Frame");
		frame.add(button);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(500,450);
		frame.setLayout(null);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		
		
		System.out.println("End !");
		
	}
	
	
    
    void fileReader() throws IOException {
	
    	
    	FileInputStream FileIn=new FileInputStream("extract\\location.ser");
    	ObjectInputStream in =new ObjectInputStream(FileIn);
    	try {
			file=(File)in.readObject();
		} catch (ClassNotFoundException e) {

			System.out.println("File Not Found !");
//			e.printStackTrace();
		}
    	FileIn.close();
    	in.close();
    	
    	reader=new FileReader(file);	
		int r=reader.read();
		while(r!=-1) {
			filevar+=(char)r;
			r=reader.read();
		}
		System.out.println(filevar);
		if(first)
		m.fileEncrypt();
		else
		m.fileDecrypt();
		
	}
    void keyGetter() throws IOException, ClassNotFoundException {
    	
    	System.out.println("At key getter");
    	shuffledList =new ArrayList<Character>();
    	
    	
    	FileInputStream FileIn=new FileInputStream("extract\\key.ser");
    	ObjectInputStream in =new ObjectInputStream(FileIn);
    	System.out.println("Before");
    	shuffledList=(ArrayList<Character>)in.readObject();
    	FileIn.close();
    	in.close();
    	
    	
    	
    	/*for(int i=0;i<keygetter.size();i++) {
    		shuffledList.set(i,keygetter.get(i));
    	}*/
    	
    	
    	System.out.println(shuffledList);
    	System.out.println("This is the key");
    	m.fileReader();
    }
    void keyMaking() throws IOException {
    	
        shuffledList =new ArrayList<Character>(List);
        Collections.shuffle(shuffledList);
        
        
        
        FileOutputStream fileOut= new FileOutputStream("extract\\key.ser");
        ObjectOutputStream out=new ObjectOutputStream(fileOut);
        out.writeObject(shuffledList);
        out.close();
        fileOut.close();
        
        
    }
	void fileEncrypt() {
	
		System.out.println("At the file encrypt ! ");
		letters=filevar.toCharArray();
        for(int i=0;i<letters.length;i++)
        {
            for(int j=0;j<List.size();j++)
            {
                if(letters[i]==List.get(j))
                {
                    letters[i]=shuffledList.get(j);
                    break;
                }
            }
        }
        System.out.println(shuffledList);
        System.out.println(List);
        /*for(int i=0;i<name.length();i++)
        name=name.replace(name.charAt(i),shuffledList.get(List.indexOf(name.charAt(i))));*/
        for(int i=0;i<letters.length;i++)
        encryptedvar+=letters[i];
 
        // encryptedvar is the Encrypted file
        cryptedvar=encryptedvar;
        m.fileSaver();
	}
	void fileDecrypt() {


		System.out.println("At File Decrypt");
		letters=filevar.toCharArray();
        for(int i=0;i<letters.length;i++)
        {
            for(int j=0;j<shuffledList.size();j++)
            {
                if(letters[i]==shuffledList.get(j))
                {
                    letters[i]=List.get(j);
                    break;
                }
            }
        }
        /*encryptedvar=name;
        for(int i=0;i<encryptedvar.length();i++)
        encryptedvar=encryptedvar.replace(encryptedvar.charAt(i),List.get(shuffledList.indexOf(encryptedvar.charAt(i))));*/
        
        for(int i=0;i<letters.length;i++)
        decryptedvar+=letters[i];
		cryptedvar=decryptedvar;
        System.out.println(decryptedvar);
		
        //decryptedvar is the Decrypted File
        m.fileSaver();
	}
	void fileSaver() {
		
		try {
			writer =new FileWriter(file);
			writer.write(cryptedvar);
			writer.close();
			System.out.println("File Saved ! :)");
		} catch (IOException e) {

			System.out.println("Writer Error !");
		}
	}
	@Override
	public void actionPerformed(ActionEvent arg0) {
		
		if(arg0.getSource()==button) {
			JFileChooser chooser=new JFileChooser();
			//chooser.setCurrentDirectory(any location);
			int response=chooser.showOpenDialog(null);
			if(response==JFileChooser.APPROVE_OPTION)
			file=chooser.getSelectedFile();
			System.out.println(file);
			
			try {
				
				FileOutputStream fileOut= new FileOutputStream("extract\\location.ser");
		        ObjectOutputStream out=new ObjectOutputStream(fileOut);
		        System.out.println(file);
		        System.out.println("Just before writing ");
		        out.writeObject(file);
		        out.close();
		        fileOut.close();
		        m.fileReader();
			} catch (IOException e) {
				
				e.printStackTrace();
			}
		}
		
	}
}