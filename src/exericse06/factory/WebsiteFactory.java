package exericse06.factory;

import exericse06.discount.DiscountStrategy;
import exericse06.notification.NotificationService;
import exericse06.payment.PaymentMethod;

public class WebsiteFactory implements SalesChannelFactory {

    @Override
    public DiscountStrategy createDiscountStrategy() {
        return price -> {
            double discount = price * 0.1;
            System.out.println("Áp dụng giảm giá 10%: " + discount);
            return price - discount;
        };
    }

    @Override
    public PaymentMethod createPaymentMethod() {
        return price -> {
            System.out.println("Xử lý thanh toán thẻ tín dụng: " + price);
            return price;
        };
    }

    @Override
    public NotificationService createNotificationService() {
        return message -> System.out.println("Gửi email: " + message);
    }
}