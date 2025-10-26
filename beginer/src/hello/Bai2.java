package hello;

import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args){
        System.setProperty("file.encoding", "UTD-8");
        try{
            Scanner sc = new Scanner(System.in);
            System.out.print("Nhập số tiền: ");
            double p = sc.nextDouble();
            System.out.print("Nhập số thời gian: ");
            int t = sc.nextInt();
            System.out.print("Nhập lãi suất(%): ");
            float r = sc.nextFloat();
            double I = (p * t * r) / 100;
            System.out.println("Lãi xuất cơ bản là: " + I);
            System.out.flush(); 
            sc.close();
        } catch(Exception e){
            System.out.println("Đã có lỗi xảy ra vui lòng nhập đúng dấu (,) thay vì là (.)" + e);
        }
    }
}
