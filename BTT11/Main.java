package BTT11;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DanhSachSach thuVien = new DanhSachSach();

        Sach s1 = new SachGiaoKhoa("SGK01", "11/12/2026", 20000, 10, "NXB Giao Duc", "moi");
        Sach s2 = new SachGiaoKhoa("SGK02", "11/12/2026", 20000, 10, "NXB Giao Duc", "cu");
        Sach s3 = new SachThamKhao("STK01", "11/12/2026", 50000, 4, "NXB Tre", 10000);

        thuVien.themSach(s1);
        thuVien.themSach(s2);
        thuVien.themSach(s3);

        System.out.println("--- NHAP THEM SACH MOI ---");
        System.out.print("Chon loai sach (1 - Sach giao khoa, 2 - Sach tham khao): ");
        int loai = Integer.parseInt(sc.nextLine());

        if (loai == 1) {
            SachGiaoKhoa sgk = new SachGiaoKhoa();
            sgk.nhap(sc);
            thuVien.themSach(sgk);
        } else {
            SachThamKhao stk = new SachThamKhao();
            stk.nhap(sc);
            thuVien.themSach(stk);
        }

        System.out.println("\n--- DANH SACH SACH TRONG THU VIEN ---");
        thuVien.xuatDanhSach();

        double tongTien = thuVien.tinhTongTienTatCaSach();
        System.out.println("\n=> TONG TIEN TAT CA SACH TRONG THU VIEN: " + tongTien);

        sc.close();
    }
}