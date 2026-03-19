package exericse06;

import exericse06.factory.MobileAppFactory;
import exericse06.factory.POSFactory;
import exericse06.factory.SalesChannelFactory;
import exericse06.factory.WebsiteFactory;
import exericse06.order.OrderService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nChọn kênh bán hàng:");
            System.out.println("1. Website");
            System.out.println("2. Mobile App");
            System.out.println("3. POS");
            System.out.println("0. Thoát");
            int choice = sc.nextInt();
            sc.nextLine();

            SalesChannelFactory factory = null;

            switch (choice) {
                case 1:
                    factory = new WebsiteFactory();
                    System.out.println("Bạn đã chọn kênh Website");
                    break;
                case 2:
                    factory = new MobileAppFactory();
                    System.out.println("Bạn đã chọn kênh Mobile App");
                    break;
                case 3:
                    factory = new POSFactory();
                    System.out.println("Bạn đã chọn kênh POS");
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Sai lựa chọn!");
            }

            if (factory != null) {
                OrderService orderService = new OrderService(factory);
                System.out.print("Sản phẩm: ");
                String product = sc.nextLine();
                System.out.print("Giá: ");
                double price = sc.nextDouble();
                System.out.print("Số lượng: ");
                int quantity = sc.nextInt();
                orderService.createOrder(product, price, quantity);
            }
        }
    }
}