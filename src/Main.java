import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double velocity = -1;
        double time = -1;

        while (true) {
            System.out.print("Vận tốc (km/h) là: ");
            velocity = Double.parseDouble(sc.nextLine());
            if (velocity >= 0) {
                break;
            }
            System.out.println("lỗi: vận tốcc không được nhỏ hơn 0. Vui lòng nhập lại!");
        }

        while (true) {
            System.out.print("Thời gian (h) là: ");
            time = Double.parseDouble(sc.nextLine());
            if (time >= 0) {
                break;
            }
            System.out.println("lỗi: Thời gian không được nhỏ hơn 0. Vui lòng nhập lại!");
        }

        System.out.printf("Quãng đường đi được là: %.2f km", velocity * time);

        sc.close();
    }
}