package BTT11;
import java.util.ArrayList;

public class DanhSachSach {
    private ArrayList<Sach> danhSach;

    public DanhSachSach() {
        this.danhSach = new ArrayList<Sach>();
    }

    public void themSach(Sach s) {
        this.danhSach.add(s);
    }

    public void xuatDanhSach() {
        if (danhSach.size() == 0) {
            System.out.println("Thu vien hien dang trong!");
            return;
        }
        for (int i = 0; i < danhSach.size(); i++) {
            Sach s = danhSach.get(i);
            System.out.println(s.toString());
        }
    }

    public double tinhTongTienTatCaSach() {
        double tongTien = 0;
        for (int i = 0; i < danhSach.size(); i++) {
            Sach s = danhSach.get(i);
            tongTien = tongTien + s.tinhThanhTien();
        }
        return tongTien;
    }
}