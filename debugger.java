package Final_Folder;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class debugger {

	public static void main(String[] args) throws IOException, ClassNotFoundException
	{
		Data r=new Data();
		FileInputStream fi=new FileInputStream("extract\\xml.ser");
		ObjectInputStream oi=new ObjectInputStream(fi);
		r=(Data)oi.readObject();
		fi.close();
		oi.close();
		
		System.out.println(r.firstName);
		System.out.println(r.lastName);
		System.out.println(r.userName);
		System.out.println(r.Password);
		System.out.println(r.Phone);
		System.out.println(r.Birth);
		System.out.println(r.Quest);
		System.out.println(r.Ans);
	}

	
}
