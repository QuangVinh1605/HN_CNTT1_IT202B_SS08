package exericse06.factory;

import exericse06.discount.DiscountStrategy;
import exericse06.notification.NotificationService;
import exericse06.payment.PaymentMethod;

public class POSFactory implements SalesChannelFactory {

    @Override
    public DiscountStrategy createDiscountStrategy() {
        return price -> {
            double discount = price * 0.05;
            System.out.println("Áp dụng giảm giá 5% cho thành viên: " + discount);
            return price - discount;
        };
    }

    @Override
    public PaymentMethod createPaymentMethod() {
        return price -> {
            System.out.println("Thanh toán COD: " + price);
            return price;
        };
    }

    @Override
    public NotificationService createNotificationService() {
        return message -> System.out.println("In biên lai: " + message);
    }
}