import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Metodos m = new Metodos();
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el numero de pedidos a realizar");
        ObjFastFood[] r = new ObjFastFood[sc.nextInt()];
        boolean seguir = true;
        while (seguir) {
            System.out.println("====================================================");
            System.out.println("===============Bienvenido a FastFood===============");
            System.out.println("Que desea realizar");
            System.out.println("1: Ingresar pedido");
            System.out.println("2: Buscar pedido");
            System.out.println("3: Modificar pedido");
            System.out.println("4: Realizar venta");
            System.out.println("5. Salir del sistema");
            switch (sc.nextInt()) {
                case 1:
                    m.IngPedido(r);
                    break;
                case 2:
                    m.MostrarPedido(r);
                    break;
                case 3:
                    m.ModificarPedido(r);
                    break;
                case 4:
                    m.RealizarVenta(r);
                    break;
                case 5:
                    seguir = false;
                    break;
                default:
                    break;
            }
        }
    }
}
