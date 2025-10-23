package Final_Folder;

import java.io.Serializable;

public class Data implements Serializable{
	
	String firstName,lastName,userName,Password,Phone,Birth,Quest,Ans;
	
	void userData(String first_name,String last_name,String username,String password,String phone,String birth,String quest,String ans)
	{
		
		firstName=first_name;
		lastName=last_name;
		userName=username;
		Password=password;
		Phone=phone;
		Birth=birth;
		Quest=quest;
		Ans=ans;
	}
}