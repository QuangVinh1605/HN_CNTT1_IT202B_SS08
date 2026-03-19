package exericse06.order;

import exericse06.discount.DiscountStrategy;
import exericse06.factory.SalesChannelFactory;
import exericse06.notification.NotificationService;
import exericse06.payment.PaymentMethod;

public class OrderService {

    private DiscountStrategy discount;
    private PaymentMethod payment;
    private NotificationService notification;

    public OrderService(SalesChannelFactory factory) {
        this.discount = factory.createDiscountStrategy();
        this.payment = factory.createPaymentMethod();
        this.notification = factory.createNotificationService();
    }

    public void createOrder(String product, double price, int quantity) {
        double total = price * quantity;
        double afterDiscount = discount.applyDiscount(total);
        double paidAmount = payment.pay(afterDiscount);
        notification.notifyCustomer("Đơn hàng thành công");
    }
}