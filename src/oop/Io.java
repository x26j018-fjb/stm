package oop;

import java.util.Scanner;

public class Io {
	private static Scanner sysin = new Scanner(System.in);
	
	//表示省略用メソッド
	public static void msg(String msg){System.out.print(msg);}
	public static void msgln(String msg){System.out.println(msg);}
	
	//入力省略用メソッド
	public static String inS(String msg) {
		msg(msg);
		return sysin.next();
	}
	public static int inI(String msg) {
		msg(msg);
		return sysin.nextInt();
	}
	public static double inD(String msg) {
		msg(msg);
		return sysin.nextDouble();
	}

}
