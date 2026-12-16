package entities;

import entities.enums.OrderStatus;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order {
    private static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    private Date momento;
    private OrderStatus status;
    //Acossiações👇
    private Client client;

    private List<OrderItem> items = new ArrayList<>();

    public Order(Date date, OrderStatus status, Client client) {
    }

    public Order(Date momento, OrderStatus status) {
        super();
        this.momento = momento;
        this.status = status;
    }

    public Date getMomento() {
        return momento;
    }

    public void setMomento(Date momento) {
        this.momento = momento;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public void addItem(OrderItem item) {
       items.add(item);
    }
    public void removeItem(OrderItem item) {
        items.remove(item);
    }
    public Double total() {
       double sum = 0.0;
       for (OrderItem item : items) {
           sum = sum + item.subTotal();
       }
       return sum;
    }

    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("Order moment: ");
        sb.append(sdf.format(momento) + "\n");
        sb.append("Order status: ");
        sb.append(status + "\n");
        sb.append("Client: ");
        sb.append(client + "\n");
        sb.append("Oder Items: \n");
        for (OrderItem item : items) {
            sb.append(item + "\n");
        }
        sb.append("Total proice: $");
        sb.append(String.format("%.2f", total()));
        return sb.toString();
    }
}
