import java.util.Scanner;

public class kha2 {
    public static void main(String[] args) {
        System.out.println("nhập số thứ nhât");
        Scanner sc = new Scanner(System.in);
        int s1=sc.nextInt();
        System.out.println("nhập số thứ 2");
        int s2 = sc.nextInt();
        int sum = s1 + s2;
        int diff = s1 - s2;
        int prod = s1 * s2;
        int quotient = s1 / s2;
        int remainder = s1 % s2;
        System.out.println("---kết quả---");
        System.out.println("firstnumber = " +s1);
        System.out.println("secondnumber = " +s2);
        System.out.println("tổng = " +sum);
        System.out.println("hiệu = " +diff);
        System.out.println("tích = " +prod);
        System.out.println("thuơng = " +quotient);
        System.out.println("phần dư = " +remainder);
    }
}
