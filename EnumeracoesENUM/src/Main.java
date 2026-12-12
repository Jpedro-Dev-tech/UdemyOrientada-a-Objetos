import entities.enums.Order;
import entities.enums.OrderStatus;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Order order = new  Order(1080, new Date(), OrderStatus.PENDING_PAYMENT);

        System.out.println(order.toString());

        OrderStatus os1 = OrderStatus.DELIVERED;
        OrderStatus os2 = OrderStatus.PROCESSING;
        OrderStatus os3 = OrderStatus.PENDING_PAYMENT;
        OrderStatus os4 = OrderStatus.SHIPPED;
        OrderStatus va1 = OrderStatus.valueOf("DELIVERED");
        OrderStatus va2 = OrderStatus.valueOf("PENDING_PAYMENT");
        OrderStatus va3 = OrderStatus.valueOf("PROCESSING");
        OrderStatus va4 = OrderStatus.valueOf("SHIPPED");
        System.out.println(os1);
        System.out.println(os2);
        System.out.println(os3);
        System.out.println(os4);
        IO.println("--------------------");
        System.out.println(va1);
        System.out.println(va2);
        System.out.println(va3);
        System.out.println(va4);
    }
}