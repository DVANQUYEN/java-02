package Class;

import java.util.Scanner;

public class CanBo {
	private String hoTen241;
	private String ngaySinh241;
	private String diaChi241;
	private String gioiTinh241;

	
	public CanBo() {
		
	}
	public CanBo(String hoTen241, String ngaySinh241, String gioiTinh241, String diaChi241) {
	    this.hoTen241 = hoTen241;
	    this.ngaySinh241 = ngaySinh241;
	    this.gioiTinh241 = gioiTinh241;
	    this.diaChi241 = diaChi241;
	}

	
	public void Nhap(Scanner sc) {
	    System.out.println("\tnhap ho ten ");
	    hoTen241 = sc.nextLine();

	    System.out.println("\tnhap ngay sinh ");
	    ngaySinh241 = sc.nextLine();

	    System.out.println("\tnhap gioi tinh ");
	    gioiTinh241 = sc.nextLine();

	    System.out.println("\tnhap dia chi ");
	    diaChi241 = sc.nextLine();
	}
	public void Hienthi() {
	    System.out.println("\tHo ten " + hoTen241);
	    System.out.println("\tNgay sinh " + ngaySinh241);
	    System.out.println("\tGioi tinh " + gioiTinh241);
	    System.out.println("\tDia chi " + diaChi241);
	}
	public String gethoTen() {
		return this.hoTen241;
	}
}

