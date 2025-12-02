import java.util.Scanner;

public class bt6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập vận tốc: ");
        int v = sc.nextInt();
        v = v < 0 ? 0 : v;
        System.out.print("Nhập thời gian: ");
        double h = sc.nextDouble();
        h = h < 0 ? 0 : h;
        double s = v*h;
        System.out.println("Quãng đường: " + s);
    }
}
