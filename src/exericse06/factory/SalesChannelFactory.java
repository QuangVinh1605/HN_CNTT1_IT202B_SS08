package exericse06.factory;

import exericse06.discount.DiscountStrategy;
import exericse06.notification.NotificationService;
import exericse06.payment.PaymentMethod;

public interface SalesChannelFactory {
    DiscountStrategy createDiscountStrategy();
    PaymentMethod createPaymentMethod();
    NotificationService createNotificationService();
}