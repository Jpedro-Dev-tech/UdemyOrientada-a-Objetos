public class Main {
    public static void main(String[] args) {
        StatusPedido status = StatusPedido.PENDENTE;
        StatusPedido status1 = StatusPedido.PROCESSANDO;
        StatusPedido status2 = StatusPedido.ENVIADO;
        StatusPedido status3 = StatusPedido.ENTREGUE;

        if (status == StatusPedido.ENVIADO) {
            System.out.println("Pedido enviado");
        }else{
            System.out.println("Pedido não enviado");
        }
    }
}