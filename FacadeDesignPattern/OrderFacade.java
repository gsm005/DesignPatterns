package DesignPatterns.FacadeDesignPattern;

public class OrderFacade {
    private ProductService productService;
    private PaymentService paymentService;
    private NotificationService notificationService;

    public OrderFacade(ProductService productService, PaymentService paymentService, NotificationService notificationService) {
        this.productService = productService;
        this.paymentService = paymentService;
        this.notificationService = notificationService;
    }
    public void placeOrder() {
        productService.getProductDetails();
        paymentService.processPayment();
        notificationService.sendNotification();
        System.out.println("Order placed successfully!");
    }
}
