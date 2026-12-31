
import java.util.ArrayList;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Administrator
 */
public class Sinhvien {
    /**
     * sinh vien co thuoc tinh: ma sinh vien
     * hodem, ten, ngaysinh, lop, chuyennganh
     */
    private String masv;
    private String hodem;
    private String ten;
    private String ngaysinh;
    private String lop;
    private String chuyennganh;

    public void setMasv(String masv) {
        this.masv = masv;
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

    public void setLop(String lop) {
        this.lop = lop;
    }

    public void setChuyennganh(String chuyennganh) {
        this.chuyennganh = chuyennganh;
    }

    public String getMasv() {
        return masv;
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

    public String getLop() {
        return lop;
    }

    public String getChuyennganh() {
        return chuyennganh;
    }
    
    public String layTTSV(){
        return "|"+this.getMasv()+"|"+this.getHodem()+" "+this.getTen()+" "+this.getLop()+" "+this.getNgaysinh()+" "+this.getChuyennganh()+"|";
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        ArrayList<Sinhvien> dsSV = new ArrayList<>();
        String tiepTuc;

        System.out.println("Nhap danh sach sinh vien");
        //Nhập sinh viên
        do {
            Sinhvien sv = new Sinhvien();
            System.out.print("Ma SV: ");       sv.setMasv(sc.nextLine());
            System.out.print("Ho dem: ");       sv.setHodem(sc.nextLine());
            System.out.print("Ten: ");          sv.setTen(sc.nextLine());
            System.out.print("Ngay sinh: ");    sv.setNgaysinh(sc.nextLine());
            System.out.print("Lop: ");          sv.setLop(sc.nextLine());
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
