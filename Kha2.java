import  java.util.Scanner;
public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int month;
    System.out.print("Nhap thang: ");
    month = input.nextInt();
    switch(month) {
        case 1,3,5,7,8,10,12:
            System.out.print("Thang co 31 ngay");
            break;
        case 2:
            System.out.print("Thang co 28 hoac 29 ngay");
            break;
        case 4,6,9,11:
            System.out.print("Thang co 30 ngay");
            break;
        default:
            System.out.print("Thang nhap khong hop le!");
    }
}


