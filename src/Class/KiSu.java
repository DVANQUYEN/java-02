package Class;

import java.util.Scanner;

public class KiSu extends CanBo {
    private String nganhDaoTao241;

    public KiSu() {
    }

    public KiSu(String hoTen241, String ngaySinh241, String gioiTinh241, String diaChi241, String nganhDaoTao241) {
    	super(hoTen241, ngaySinh241, gioiTinh241, diaChi241);
    	this.nganhDaoTao241 = nganhDaoTao241;
    }
    public void Nhap(Scanner sc) {
    	super.Nhap(sc);
    	System.out.print("\tnhap nganh: ");
    	nganhDaoTao241 = sc.nextLine();
    }
    public void Hienthi() {
    	super.Hienthi();
    	System.out.println("nganh dao tao "+nganhDaoTao241);
    }
}
