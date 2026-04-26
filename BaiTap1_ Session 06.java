package QuanLySinhVien;

import java.util.Scanner;
import java.util.Arrays;
public class DiemSinhVien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] diem = new double[100];
        int n = 0;
        int choice;
        do {
            System.out.println("************QUẢN LÝ ĐIỂM SV************");
            System.out.println("1. Nhập danh sách điểm");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình");
            System.out.println("4. Tìm điểm cao nhất & thấp nhất");
            System.out.println("5. Đếm SV đậu & rớt");
            System.out.println("6. Sắp xếp tăng dần");
            System.out.println("7. Thống kê SV giỏi & xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Chọn: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Nhập số sinh viên: ");
                    n = sc.nextInt();
                    for (int i = 0; i < n; i++) {
                        System.out.print("Điểm Sinh Viên" + (i + 1) + ": ");
                        diem[i] = sc.nextDouble();
                    }
                    break;
                case 2:
                    System.out.println("Danh sách điểm: ");
                    for (int i = 0; i < n; i++) {
                        System.out.print("Sinh Viên" + (i + 1) + ": " + diem[i]);
                    }
                    break;
                case 3:
                    double sum = 0;
                    for (int i = 0; i < n; i++) {
                        sum += diem[i];
                    }
                    System.out.println("Điểm Trung Bình là: " + (sum / n));
                    break;
                case 4:
                    double min = diem[0];
                    double max = diem[0];
                    for (int i = 1; i < n; i++) {
                        if (diem[i] > max) max = diem[i];
                        if (diem[i] < min) min = diem[i];
                    }
                    System.out.println("Điểm cao nhất là: " + max);
                    System.out.println("Điểm thấp nhất là: " + min);
                    break;
                case 5:
                    int dau = 0, rot = 0;
                    for (int i = 0; i < n; i++) {
                        if (diem[i] >= 5) dau++;
                        else rot++;
                    }
                    System.out.println("Đậu: " + dau);
                    System.out.println("Rớt: " + rot);
                    break;
                case 6:
                    Arrays.sort(diem, 0, n);
                    System.out.println("Đã sắp xếp!");
                    break;
                case 7:
                    int gioi = 0;
                    for (int i = 0; i < n; i++) {
                        if (diem[i] >= 8) gioi++;
                    }
                    System.out.println("SV giỏi/xuất sắc: " + gioi);
                    break;
                case 8:
                    System.out.println("Thoát...");
                    break;
                default:
                    System.out.println("Chọn sai!");
            }

        } while (choice != 8);
    }
}

