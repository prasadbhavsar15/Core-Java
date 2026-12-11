package ioStream;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class IOdemo 
{
	public static void main(String[] args) throws IOException
	{
//		FileOutputStream fos = new FileOutputStream("E:\\streams\\first.txt");
//		String s = "Prasad Bhavsar";
//		byte []b=s.getBytes();
//		fos.write(b);
//		fos.flush();
//		fos.close();
//		
//		FileInputStream fis = new FileInputStream("E:\\streams\\first.txt");
//		int ch ;
//		while((ch=fis.read())!=-1)
//		{
//			System.out.print((char)ch);
//		}
//		fis.close();
		
//		File f = new File("E:\\streams\\abc.pdf");
//		f.createNewFile();
//		File f = new File("E:\\streams");
////		f.mkdir();
//		System.out.println(f.isDirectory());
//		System.out.println(f.exists());
//		System.out.println(f.isDirectory());
//		
//		
//		for(String s : f.list())
//		{
//			if(new File(f, s).isFile())
//			{				
//				System.out.println(s);
//			}
//		}
		FileWriter f = new FileWriter("E:\\streams\\first.txt",true);
		char[] a= {'a','b','c'};
		f.write(a);
		f.write("pravin bhavsar");
		f.close();
		FileReader fr = new FileReader("E:\\streams\\first.txt");
		int ch ;
		while((ch = fr.read())!=-1)
		{
			System.out.print((char)ch);
		}
		
		fr.close();
		
	}

}
