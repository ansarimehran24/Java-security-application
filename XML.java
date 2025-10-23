package Final_Folder;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;

public class XML implements Serializable{
	
	Integer number_of_username,number_of_question;
	int i=0;
	FileOutputStream fi,fi5;
	FileInputStream fi1,fi4,fi2;
	ObjectOutputStream oi,oi5;
	ObjectInputStream oi4,oi1,oi2;
	String absolute_question;
	int updated_number;
	
	void CreateNewAccout(String first_name,String last_name,String username,String password,String phone,String birthdate,String question,String answer) throws IOException, ClassNotFoundException 
	{
		Data d2 = null;
		
		try
		{
			System.out.println("Zoo");
			File temp_file=new File("extract\\number.ser");
			fi4=new FileInputStream("extract\\number.ser");
			oi4=new ObjectInputStream(fi4);
			number_of_username=oi4.readInt();
			oi4.close();
			fi4.close();
			if(temp_file.exists())
			{
				temp_file.delete();
			}
			
			fi1=new FileInputStream("extract\\xml.ser");
			temp_file=new File("extract\\number.ser");
			oi1=new ObjectInputStream(fi1);
			d2=(Data)oi1.readObject();
			fi1.close();
			oi1.close();
			
			if(temp_file.exists())
			{
				temp_file.delete();
			}
			first_name=d2.firstName+"fhkjhhkpubhgd"+first_name;
			last_name=d2.lastName+"fhkjhhkpubhgd"+last_name;
			username=d2.userName+"fhkjhhkpubhgd"+username;
			password=d2.Password+"fhkjhhkpubhgd"+password;
			phone=d2.Phone+"fhkjhhkpubhgd"+phone;
			birthdate=d2.Birth+"fhkjhhkpubhgd"+birthdate;
			question=d2.Quest+"fhkjhhkpubhgd"+question;
			answer=d2.Ans+"fhkjhhkpubhgd"+answer;
		
			
			
			
			
		}
		catch(FileNotFoundException e)
		{
			new Create_Account();
		}
		
		
			
			
			
			
			
		Data dat=new Data();
		dat.userData(first_name, last_name, username, password, phone, birthdate, question, answer);
		
		fi=new FileOutputStream("extract\\xml.ser");
		oi=new ObjectOutputStream(fi);
		oi.writeObject(dat);
		fi.close();
		oi.close();
			
			
		i=i+1;
		fi5=new FileOutputStream("extract\\number.ser");
		oi5=new ObjectOutputStream(fi5);
		oi5.write(i);
		fi5.close();
		oi5.close();
		
	}
	
	public int check_for_username_password(String username,String password) throws IOException, ClassNotFoundException
	{
		int result_for_correct=100;
		
		fi4=new FileInputStream("extract\\number.ser");
		oi4=new ObjectInputStream(fi4);
		number_of_username=oi4.readInt();
		oi4.close();
		fi4.close();
		
		String users[]=new String[number_of_username];
		String pass[]=new String[number_of_username];

		int j=0,kla=0,carAt2=0,carAt=0;
		String temp ="",user1="",pass1="";
		
		
		fi2=new FileInputStream("extract\\xml.ser");
		oi2=new ObjectInputStream(fi2);
		Data d=(Data)oi2.readObject();
		fi2.close();
		oi2.close();

		for(int i=0;i<d.userName.length();i++)
		{
			user1+=d.userName.charAt(i);
			if(i>=13) {
				
				temp=d.userName.substring(j,i);
				j++;
			}
			if(temp.equals("fhkjhhkpubhgd")) {

				carAt=i;
				users[kla]=d.userName.substring(carAt2,(carAt-13));
				carAt2=i;
				kla++;
				user1="";
			}
			users[users.length-1]=d.userName.substring(carAt);
		}
		j=0;
		kla=0;
		carAt2=0;
		carAt=0;
		temp="";
		
		for(int i=0;i<d.Password.length();i++)
		{
			pass1+=d.Password.charAt(i);
			if(i>=13) {
				
				temp=d.Password.substring(j,i);
				j++;
			}
			if(temp.equals("fhkjhhkpubhgd")) {

				carAt=i;
				pass[kla]=d.Password.substring(carAt2,(carAt-13));
				carAt2=i;
				kla++;
				pass1="";
			}
			pass[pass.length-1]=d.Password.substring(carAt);
		}
		//All usernames has been saved in users array
		//All passwords  has been saved in pass array
		for(int i=0;i<number_of_username;i++)
		{
			if(username.equals(users[i]) && password.equals(pass[i]))
			{
				result_for_correct=2;
			}
			else if(username.equals(users[i]) && !password.equals(pass[i]))
			{
				result_for_correct=1;
			}
			else
				result_for_correct=0;
		}
		return result_for_correct;
	}
	public String security_question_checker(String username) throws IOException, ClassNotFoundException
	{
		String result="";
		fi4=new FileInputStream("extract\\number.ser");
		oi4=new ObjectInputStream(fi4);
		number_of_username=oi4.readInt();
		oi4.close();
		fi4.close();
		
		String users[]=new String[number_of_username];
		String quests[]=new String[number_of_username];
		
		int j=0,kla=0,carAt2=0,carAt=0;
		String temp ="",user1="",ques1="";
		
		
		fi2=new FileInputStream("extract\\xml.ser");
		oi2=new ObjectInputStream(fi2);
		Data d=(Data)oi2.readObject();
		fi2.close();
		oi2.close();

		for(int i=0;i<d.userName.length();i++)
		{
			user1+=d.userName.charAt(i);
			if(i>=13) {
				
				temp=d.userName.substring(j,i);
				j++;
			}
			if(temp.equals("fhkjhhkpubhgd")) {

				carAt=i;
				users[kla]=d.userName.substring(carAt2,(carAt-13));
				carAt2=i;
				kla++;
				user1="";
			}
			users[users.length-1]=d.userName.substring(carAt);
		}

		j=0;
		kla=0;
		carAt2=0;
		carAt=0;
		temp="";
		
		for(int i=0;i<d.Quest.length();i++)
		{
			ques1+=d.Quest.charAt(i);
			if(i>=13) {
				
				temp=d.Quest.substring(j,i);
				j++;
			}
			if(temp.equals("fhkjhhkpubhgd")) {

				carAt=i;
				quests[kla]=d.Quest.substring(carAt2,(carAt-13));
				carAt2=i;
				kla++;
				ques1="";
			}
			quests[quests.length-1]=d.Quest.substring(carAt);
		}
		int check=0;
		for(int i=0;i<number_of_username;i++)
		{
			if(username.equals(users[i]))
			{
				check=99;
				absolute_question=quests[i];
			}
			
		}
		if(absolute_question.equals("No Question"))
		{
			result="no security question";
		}
		if(check==0)
		{
			result="no";
		}
		
		return result;	
	}
	public boolean check_for_question_answer(String question,String answer) throws IOException, ClassNotFoundException
	{
		question=absolute_question;
		boolean r;
		{

			fi4=new FileInputStream("extract\\number.ser");
			oi4=new ObjectInputStream(fi4);
			number_of_username=oi4.readInt();
			oi4.close();
			fi4.close();
			
			String quests[]=new String[number_of_username];
			String ans[]=new String[number_of_username];
			
			int j=0,kla=0,carAt2=0,carAt=0;
			String temp ="",ques1="",ans1="";
			
			
			fi2=new FileInputStream("extract\\xml.ser");
			oi2=new ObjectInputStream(fi2);
			Data d=(Data)oi2.readObject();
			fi2.close();
			oi2.close();

			for(int i=0;i<d.Quest.length();i++)
			{
				ques1+=d.Quest.charAt(i);
				if(i>=13) {
					
					temp=d.Quest.substring(j,i);
					j++;
				}
				if(temp.equals("fhkjhhkpubhgd")) {

					carAt=i;
					quests[kla]=d.Quest.substring(carAt2,(carAt-13));
					carAt2=i;
					kla++;
					ques1="";
				}
				quests[quests.length-1]=d.Quest.substring(carAt);
			}

			j=0;
			kla=0;
			carAt2=0;
			carAt=0;
			temp="";
			
			for(int i=0;i<d.Ans.length();i++)
			{
				ans1+=d.Ans.charAt(i);
				if(i>=13) {
					
					temp=d.Ans.substring(j,i);
					j++;
				}
				if(temp.equals("fhkjhhkpubhgd")) {

					carAt=i;
					ans[kla]=d.Ans.substring(carAt2,(carAt-13));
					carAt2=i;
					kla++;
					ans1="";
				}
				ans[ans.length-1]=d.Ans.substring(carAt);
			}
			
			String absolute_answer ="";
			for(int i=0;i<number_of_username;i++)
			{
				if(question.equals(quests[i]))
				{
					absolute_answer=ans[i];
				}
				
			}
			if(answer.equals(absolute_answer))
			{
				r=true;
			}
			else
				r=false;
			
		}
		
		return r;
	}
	public boolean check_for_useraname(String username) throws IOException, ClassNotFoundException
	{
		boolean result=false;
		fi4=new FileInputStream("extract\\number.ser");
		oi4=new ObjectInputStream(fi4);
		number_of_username=oi4.readInt();
		oi4.close();
		fi4.close();
		
		String users[]=new String[number_of_username];
		
		int j=0,kla=0,carAt2=0,carAt=0;
		String temp ="",user1="";
		
		
		fi2=new FileInputStream("extract\\xml.ser");
		oi2=new ObjectInputStream(fi2);
		Data d=(Data)oi2.readObject();
		fi2.close();
		oi2.close();

		for(int i=0;i<d.userName.length();i++)
		{
			user1+=d.userName.charAt(i);
			if(i>=13) {
				
				temp=d.userName.substring(j,i);
				j++;
			}
			if(temp.equals("fhkjhhkpubhgd")) {

				carAt=i;
				users[kla]=d.userName.substring(carAt2,(carAt-13));
				carAt2=i;
				kla++;
				user1="";
			}
			users[users.length-1]=d.userName.substring(carAt);
		}

		
		for(int i=0;i<number_of_username;i++)
		{
			if(username.equals(users[i]))
			{
				result=true;
			}
		}
		return result;	
	}
	public void saver(int number_of_file,String file_path,String file_name)
	{
		
		FileOutputStream fo;
		ObjectOutputStream oo;
		
		Number saver=new Number();
		Number d2=new Number();
		
		if(number_of_file==1)
		{
			saver.save_the_state(number_of_file, file_path, file_name);
		}
		
		else
		{

			try
			{
				fi1=new FileInputStream("extract\\com.ser");
				oi1=new ObjectInputStream(fi1);
				d2=(Number)oi1.readObject();
				fi1.close();
				oi1.close();
			}
			catch(Exception e) {}
			
			file_path=d2.path+"fhkjhhkpubhgd"+file_path;
			file_name=d2.name+"fhkjhhkpubhgd"+file_name;
			
			saver.save_the_state(number_of_file, file_path, file_name);
		}
		
		try 
		{	
			fo = new FileOutputStream("extract\\com.ser");
			oo=new ObjectOutputStream(fo);
			oo.writeObject(saver);
			fo.close();
		}
		catch(Exception e ) {
			System.out.println("An exception at "+e);
		}
	}
	public void delete(int counter,int location,String names[],String file_path[])
	{
		
		for(int i=location;i<names.length-1;i++)
		{
			names[i]=names[i+1];
			file_path[i]=file_path[i+1];
			
		}
		
		String[] u_names=new String[counter];
		String[] u_file_path=new String[counter];
		
		String updated_name="";
		String updated_file_path="";
		
		for(int i=0;i<counter;i++)
		{
			u_names[i]=names[i];
			u_file_path[i]=file_path[i];
		}
		for(int i=0;i<counter;i++)
		{
			if(i==(counter-1))
			{
				updated_name+=u_names[i];
				updated_file_path+=u_file_path[i];
			}
			else
			{
				updated_name+=u_names[i]+"fhkjhhkpubhgd";
				updated_file_path+=u_file_path[i]+"fhkjhhkpubhgd";
			}
		}
		
		
		
		Number saver=new Number();
		saver.save_the_state(counter, updated_file_path, updated_name);
		
		
		
		FileOutputStream fo;
		ObjectOutputStream oo;
		try 
		{	
			fo = new FileOutputStream("extract\\com.ser");
			oo=new ObjectOutputStream(fo);
			oo.writeObject(saver);
			fo.close();
		}
		catch(Exception e ) {
			System.out.println("An exception at "+e);
		}
		
	}
	void change(ArrayList<Integer> indices,String[] change_file_path,String new_path,String[] change_name,String new_name)
	{
		int counter=change_file_path.length;
		for(int i=0;i<counter;i++)
		{
			for(int i1=0;i1<indices.size();i1++)
			{
				if(indices.get(i1)==i)
				{
					change_file_path[i]=new_path;
					change_name[i]=new_name;
				}
			}		
		}
		String updatedName="";
		String UpdatedFilepath="";
		
		
		
		for(int i=0;i<counter;i++)
		{
			if(i==(counter-1))
			{
				updatedName+=change_name[i];
				UpdatedFilepath+=change_file_path[i];
			}
			else
			{
				updatedName+=change_name[i]+"fhkjhhkpubhgd";
				UpdatedFilepath+=change_file_path[i]+"fhkjhhkpubhgd";
			}
		}
		
		Number saver=new Number();
		saver.save_the_state(counter, UpdatedFilepath, updatedName);
		FileOutputStream fo;
		ObjectOutputStream oo;
		try 
		{	
			fo = new FileOutputStream("extract\\com.ser");
			oo=new ObjectOutputStream(fo);
			oo.writeObject(saver);
			fo.close();
		}
		catch(Exception e )
		{
			System.out.println("An exception at "+e);
		}
	}
	void file_path_changer(ArrayList<Integer> newLocation,String names[],String[] files_path,String new_path)
	{
		int counter=files_path.length;
		for(int i=0;i<counter;i++)
		{
			for(int i1=0;i1<newLocation.size();i1++)
			{
				if(newLocation.get(i1)==i)
				{
					files_path[i]=new_path;
				}
			}		
		}
		String n="";
		String UpdatedFilepath="";
		
		
		
		for(int i=0;i<counter;i++)
		{
			
			if(i==(counter-1))
			{
				n+=names[i];
				UpdatedFilepath+=files_path[i];
			}
			else
			{
				n+=names[i]+"fhkjhhkpubhgd";
				UpdatedFilepath+=files_path[i]+"fhkjhhkpubhgd";
			}
		}
		
		Number saver=new Number();
		saver.save_the_state(counter, UpdatedFilepath,n);
		FileOutputStream fo;
		ObjectOutputStream oo;
		try 
		{	
			fo = new FileOutputStream("extract\\com.ser");
			oo=new ObjectOutputStream(fo);
			oo.writeObject(saver);
			fo.close();
		}
		catch(Exception e ) {
			System.out.println("An exception at "+e);
		}
	}
}