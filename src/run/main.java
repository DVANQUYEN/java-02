package run;

import java.util.Scanner;

import Class.QLCB;

public class main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		QLCB qlcb241 = new QLCB();
		qlcb241.Nhapdscb(sc);
		System.out.println("nhap ten can tim");
		String name241 = sc.nextLine();
		qlcb241.timKiem(name241);
		
	}

}
