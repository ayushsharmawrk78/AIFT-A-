package Lec43;

import java.io.File;

public class Filehandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
File f = new File( "/Users/ayushsharma/Desktop/untitled folder/demo3.txt");

System.out.println(f.getName());
System.out.println(f.exists());

//System.out.println(f.delete());
try {
	if(f.createNewFile()) {
		System.out.println("hello file is created");
	}
	else {
		System.out.println("file already exist");
	}
	System.out.println(f.getAbsolutePath());
} catch (Exception e) {
	// TODO: handle exception
e.printStackTrace();
}
//System.out.println(f.delete());
	}

}
