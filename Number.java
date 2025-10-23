package Final_Folder;

import java.io.Serializable;

public class Number implements Serializable{

	String path="",name="";
	int number;
	
	void save_the_state(int number,String path,String name)
	{
		this.number=number;
		this.path=path;
		this.name=name;
	}
}
