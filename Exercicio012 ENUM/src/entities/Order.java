package entities;

import enums.OrderStatus;

import java.util.Date;

public class Order {
    private Date momento;
    private OrderStatus status;

    public Order() {
    }

    public Order(Date momento, OrderStatus status) {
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

    public void addItem(OrderItem item) {
        addItem(item);
    }
    public void removeItem(OrderItem item) {
        removeItem(item);
    }
    public Double total() {

    }
}
