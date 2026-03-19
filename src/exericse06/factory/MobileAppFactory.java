package exericse06.factory;

import exericse06.discount.DiscountStrategy;
import exericse06.notification.NotificationService;
import exericse06.payment.PaymentMethod;

public class MobileAppFactory implements SalesChannelFactory {

    @Override
    public DiscountStrategy createDiscountStrategy() {
        return price -> {
            double discount = price * 0.15;
            System.out.println("Áp dụng giảm giá 15% (lần đầu): " + discount);
            return price - discount;
        };
    }

    @Override
    public PaymentMethod createPaymentMethod() {
        return price -> {
            System.out.println("Xử lý thanh toán MoMo: " + price);
            return price;
        };
    }

    @Override
    public NotificationService createNotificationService() {
        return message -> System.out.println("Gửi push notification: " + message);
    }
}