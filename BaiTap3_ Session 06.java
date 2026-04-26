package QuanLyBienSoXe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class BienSoXe {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> list = new ArrayList<>();
    static String regex = "^[0-9]{2}[A-Z]-[0-9]{3}\\.[0-9]{2}$";

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("*************QUẢN LÍ BIỂN SỐ XE*************");
            System.out.println("1.Thêm các biển số xe");
            System.out.println("2.Hiển thị danh sachs biển số xe");
            System.out.println("3.Tìm kiếm biển số xe");
            System.out.println("4.Tìm kiếm xe theo mã tỉnh");
            System.out.println("5.Sắp xếp biển số xe tăng dần");
            System.out.println("6.Thoát");
            System.out.println("Lựa chọn của bạn: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    themBienSo();
                    break;
                case 2:
                    hienThi();
                    break;
                case 3:
                    timKiem();
                    break;
                case 4:
                    timTheoTinh();
                    break;
                case 5:
                    sapXep();
                    break;
                case 6:
                    System.out.println("Thoát");
                    break;
                default:
                    System.out.println("Chọn sai!");
            }
        } while (choice != 6);
    }

    static void themBienSo() {
        System.out.println("Nhập số lượng: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("Nhập biển số" + (i + 1) + ": ");
            String bs = sc.nextLine();
            if (bs.matches(regex)) {
                list.add(bs);
            } else {
                System.out.println("Sai định vị");
                i--;
            }
        }
    }

    static void hienThi() {
        if (list.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        System.out.println("Danh sách biển số: ");
        for (String bs : list) {
            System.out.println(bs);
        }
    }

    static void timKiem() {
        System.out.println("Nhập biển số cần tìm: ");
        String bs = sc.nextLine();
        if (list.contains(bs)) {
            System.out.println("Tìm thấy!");
        } else {
            System.out.println("Không timg thấy!");
        }
    }

    static void timTheoTinh() {
        System.out.println("Nhập mã tỉnh: ");
        String ma = sc.nextLine();
        boolean found = false;
        for (String bs : list) {
            if (bs.startsWith(ma)) {
                System.out.println(bs);
                found = true;
            }
        }
        if (!found){
            System.out.println("Không có biển số nào thuộc tỉnh này!");
        }
    }
    static void sapXep() {
        Collections.sort(list);
        System.out.println("Đã sắp xếp tăng dần!");
    }
}
