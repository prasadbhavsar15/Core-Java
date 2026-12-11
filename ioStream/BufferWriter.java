package ioStream;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.Buffer;

public class BufferWriter 
{
	public static void main(String[] args) throws IOException 
	{
		File f = new File("E:\\streams\\first.txt");
		FileWriter fw = new FileWriter(f, true);
		BufferedWriter bw = new BufferedWriter(fw);
		bw.newLine();
		bw.write("Rohit Sharma");
		bw.close();
		
	}

}
