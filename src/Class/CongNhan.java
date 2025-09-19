package Class;

import java.util.Scanner;

public class CongNhan extends CanBo {
	private String bac241;
	
	public CongNhan() {
		
	}
	public CongNhan(String hoTen241, String ngaySinh241, String gioiTinh241, String diaChi241,String bac241) {
		super(hoTen241, ngaySinh241, gioiTinh241, diaChi241);
		this.bac241 = bac241;
	}	
	public void Nhap(Scanner sc) {
		super.Nhap(sc);
		System.out.println("nhap bac");
		bac241=sc.nextLine();
	}
	public void Hienthi() {
		super.Hienthi();
		System.out.println("bac la "+bac241);
	}
}
