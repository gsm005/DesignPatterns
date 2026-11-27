package DesignPatterns.FacadeDesignPattern;

public class Main {
    public static void main(String[] args) {
        OrderFacade orderFacade = new OrderFacade(new ProductService(), new PaymentService(), new NotificationService());
        orderFacade.placeOrder();
    }
}
