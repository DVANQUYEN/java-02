package Class;
import java.util.ArrayList;
import java.util.Scanner;
public class QLCB {
	private ArrayList <CanBo> dscb241;
	public QLCB () {
		dscb241 = new ArrayList <CanBo>(10);
		
	}
	public void ThemCB(CanBo cb241) {
		dscb241.add(cb241);
		
	}
	public void Nhapdscb(Scanner sc) {
		CanBo cb241;
		System.out.println("so luong can bo: ");
		int n = sc.nextInt();
		System.out.println("nhap thong tin: ");
		for (int i=0;i<n;i++) {
			System.out.print("\tcan bo thu " + (i+1));
			System.out.println("\tChon : 1-KS, 2-NV, 2-CN");
			int luachon = sc.nextInt(); sc.nextLine();
			cb241=new CanBo();
			switch (luachon) {
			case 1:
				cb241=new KiSu();
				break;
			case 2:
				cb241= new NhanVien();
				break;
			case 3:
				cb241 = new CongNhan();
				break;
			default:
				cb241=new KiSu();
				break;
			}
			cb241.Nhap(sc);
			ThemCB(cb241); 
		}
	}
	public void timKiem(String hoTen) {
		for (CanBo cb241:dscb241) {
			if (hoTen.equals(cb241.gethoTen())){
				cb241.Hienthi();
			}
		}
	}
}
