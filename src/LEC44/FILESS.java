package LEC44;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class FILESS {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		File f = new File("demo3.txt");
		
		try {
			
			if(f.createNewFile()) {
				System.out.println("file created");
			}else {
				System.out.println("file already exist");
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		
try {
	
	FileWriter fw = new FileWriter(f);
	
	fw.write("hello world");
	
	fw.close();
} catch (Exception e) {
	// TODO: handle exception
}


try {
	FileReader fr = new FileReader(f);
	
	int ch ;
	
	while((ch=fr.read())!=-1) {
		System.out.println((char)(ch));
	}
	
	System.out.println("file read success");
	
	
	
} catch (Exception e) {
	// TODO: handle exception
}


try {
	
	
	FileReader fr = new FileReader(f);
	BufferedReader br = new BufferedReader(fr);
	
	String line ;
	
	while((line = br.readLine())!=null) {
		System.out.println(line);
	}
	System.out.println("file read success");
	
	
} catch (Exception e) {
	// TODO: handle exception
}
	}

}
