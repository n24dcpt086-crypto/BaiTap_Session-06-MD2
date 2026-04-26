import java.util.*;
class User {
    String name, email, phone, password;
    public User(String name, String email, String phone, String password) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }
}
public class QuanLyNguoiDung {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<User> list = new ArrayList<>();
    static String name = "", email = "", phone = "", password = "";
    static String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
    static String phoneRegex = "^0(3|5|7|8|9)[0-9]{8}$";
    static String passwordRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("*************MENU*************");
            System.out.println("1.Nhập thông tin người dùng");
            System.out.println("2.Chuẩn hoá họ tên");
            System.out.println("3.Kiểm tra email hợp lệ");
            System.out.println("4.Kiểm tra số điện thoại hợp lệ");
            System.out.println("5.Kiểm tra mật khẩu hợp lệ");
            System.out.println("6.Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    nhapThongTin();
                    break;
                case 2:
                    chuanHoaTen();
                    break;
                case 3:
                    kiemtraEmail();
                    break;
                case 4:
                    kiemtraSdt();
                    break;
                case 5:
                    kiemtraPassword();
                    break;
                case 6:
                    System.out.println("Thoát");
                    break;
                default:
                    System.out.println("Chọn sai!");
            }
        } while (choice != 6);
    }
    static void nhapThongTin() {
        System.out.print("Nhập họ và tên: ");
        name = sc.nextLine();

        System.out.print("Nhập email: ");
        email = sc.nextLine();
        System.out.print("Nhập số điện thoại: ");
        phone = sc.nextLine();
        System.out.print("Nhập password: ");
        password = sc.nextLine();
        list.add(new User(name, email, phone, password));
    }
    static void chuanHoaTen() {
        if (name.isEmpty()) {
            System.out.println("Chưa nhập tên!");
            return;
        }
        name = name.trim().toLowerCase();
        String[] words = name.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            sb.append(Character.toUpperCase(w.charAt(0)))
                    .append(w.substring(1))
                    .append(" ");
        }
        name = sb.toString().trim();
        System.out.println("Tên sau chuẩn hóa: " + name);
    }
    static void kiemtraEmail() {
        if (email.isEmpty()) {
            System.out.println("Chưa nhập email.");
            return;
        }
        if (email.matches(emailRegex)) {
            System.out.println("Email hợp lệ");
        } else {
            System.out.println("Email không hợp lệ.");
        }
    }
    static void kiemtraSdt() {
        if (phone.isEmpty()) {
            System.out.println("Chưa nhập số điện thoại");
            return;
        }
        if (phone.matches(phoneRegex)) {
            System.out.println("Số điện thoại hợp lệ.");
        } else {
            System.out.println("Số điện thoại không hợp lệ.");
        }
    }
    static void kiemtraPassword() {
        if (password.isEmpty()) {
            System.out.println("Chưa nhập mật khẩu");
            return;
        }
        if (password.matches(passwordRegex)) {
            System.out.println("Mật khẩu hợp lệ.");
        } else {
            System.out.println("Mật khẩu không hợp lệ.");
        }
    }
}