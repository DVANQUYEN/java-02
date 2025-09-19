package Class;

import java.util.Scanner;

public class NhanVien extends CanBo {
	private String congViec241;

	public NhanVien() {

	}

	public NhanVien(String hoTen241, String ngaySinh241, String gioiTinh241, String diaChi241,String congViec241) {
		super(hoTen241, ngaySinh241, gioiTinh241, diaChi241);
		this.congViec241 = congViec241;
	}

	public void Nhap(Scanner sc) {
		super.Nhap(sc);
		System.out.println("\tnhap cong viec");
		congViec241 = sc.nextLine();
	}

	public void Hienthi() {	
		super.Hienthi();
		System.out.println("Cong viec" + congViec241);
	}
}
