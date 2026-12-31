import java.util.ArrayList;
import java.util.Scanner;

public class SinhVien {
    /**
     * sinh viên có thuộc tính: mã sinh viên, hodem, tên, ngaysinh, lớp, chuyennganh
     */
    private String maSV;
    private String hodem;
    private String ten;
    private String ngaysinh;
    private String lopsv;
    private String chuyennganh;

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public void setHodem(String hodem) {
        this.hodem = hodem;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public void setNgaysinh(String ngaysinh) {
        this.ngaysinh = ngaysinh;
    }

    public void setLopsv(String lopsv) {
        this.lopsv = lopsv;
    }

    public void setChuyennganh(String chuyennganh) {
        this.chuyennganh = chuyennganh;
    }

    public String getMaSV() {
        return maSV;
    }

    public String getHodem() {
        return hodem;
    }

    public String getTen() {
        return ten;
    }

    public String getNgaysinh() {
        return ngaysinh;
    }

    public String getLopsv() {
        return lopsv;
    }

    public String getChuyennganh() {
        return chuyennganh;
    }

    //Hàm lấy thông tin sinh viên
    public String layTTSV() {
        return "|" + this.getMaSV() + "|" + this.getHodem() + "|"
                + this.getTen() + "|" + this.getLopsv() + "|"
                + this.getNgaysinh() + "|" + this.getChuyennganh() + "|";
    }

    //Nhập thông tin cho 10SV
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SinhVien> dsSV = new ArrayList<>();
        String tiepTuc;

        System.out.println("Nhập danh sách sinh viên");
        //Nhập sinh viên
        do {
            SinhVien sv = new SinhVien();
            System.out.print("Ma SV: ");       sv.setMaSV(sc.nextLine());
            System.out.print("Ho dem: ");       sv.setHodem(sc.nextLine());
            System.out.print("Ten: ");          sv.setTen(sc.nextLine());
            System.out.print("Ngay sinh: ");    sv.setNgaysinh(sc.nextLine());
            System.out.print("Lop: ");          sv.setLopsv(sc.nextLine());
            System.out.print("Chuyen nganh: "); sv.setChuyennganh(sc.nextLine());
            dsSV.add(sv);

            System.out.print("Ban co muon nhap tiep khong? (y/n): ");
            tiepTuc = sc.nextLine();
        } while (tiepTuc.equalsIgnoreCase("y") && dsSV.size() < 10);

        //In danh sách 5 sinh viên
        int gioiHanIn = Math.min(5, dsSV.size());
        for (int i = 0; i < gioiHanIn; i++) {
            System.out.println(dsSV.get(i).layTTSV());
        }
    }
}
