public class Main {
    public static void main(String[] args) {
       // StatusPedido status = StatusPedido.PENDENTE;
        StatusPedido status1 = StatusPedido.PROCESSANDO;
        //StatusPedido status2 = StatusPedido.ENVIADO;
       // StatusPedido status3 = StatusPedido.ENTREGUE;

        /**
         * if (status == StatusPedido.ENVIADO) {
         *             System.out.println("Pedido enviado");
         *        }else{
         *           System.out.println("Pedido não enviado");
         *        }
         */

        switch (status1) {
            case PENDENTE:
                System.out.println("Aguardando processamento");
                break;
            case PROCESSANDO:
                System.out.println("Pedido em processamento");
                break;
            case ENVIADO:
                System.out.println("Pedido Enviado");
                break;
                case ENTREGUE:
                    System.out.println("Pedido Entregue");
                    break;

            default:
                System.out.println("");
        }
    }
}