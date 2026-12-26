import service.OrderService;
import service.PaymentService;

public class Main {
    public static void main(String[] args) {
        OrderService os = new OrderService();
        PaymentService ps = new PaymentService();

        os.createOrder();
        ps.payment();
    }
}