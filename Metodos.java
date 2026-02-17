import java.util.Scanner;

public class Metodos {
    Scanner sc = new Scanner(System.in);

    public ObjFastFood[] IngPedido(ObjFastFood[] r) {
        ObjFastFood o = new ObjFastFood();
        for (int i = 0; i < r.length; i++) {
            boolean respuestaValida = false;
            System.out.println("Que desea ordenar");
            System.out.println("1: Perro");
            System.out.println("2. Hamburguesa");
            System.out.println("3: Salchipapas");
            System.out.println("4: Perra");

            while (!respuestaValida) {
                try {
                    String Sel = sc.next().trim();
                    if (Sel.equals("1")) {
                        o.setTipoComida(1);
                        break;
                    } else if (Sel.equals("2")) {
                        o.setTipoComida(2);
                        break;
                    } else if (Sel.equals("3")) {
                        o.setTipoComida(3);
                        break;
                    } else if (Sel.equals("4")) {
                        o.setTipoComida(4);
                        break;
                    } else
                        System.out.println("Opcion Invalida");

                } catch (Exception e) {
                    System.out.println("Error: Entrada inválida. Intente de nuevo.");
                }

            }
            System.out.println("====================================================");
            System.out.println("==============Seleccione un tamaño===============");
            System.out.println("1: Grande");
            System.out.println("2: Mediano");
            System.out.println("3: Pequeño");
            while (!respuestaValida) {
                try {
                    String Sel = sc.next().trim();
                    if (Sel.equals("1")) {
                        o.setTamano(1);
                        break;
                    } else if (Sel.equals("2")) {
                        o.setTamano(2);
                        break;
                    } else if (Sel.equals("3")) {
                        o.setTamano(3);
                        break;
                    } else
                        System.out.println("Opcion Invalida");

                } catch (Exception e) {
                    System.out.println("Error: Entrada inválida. Intente de nuevo.");
                }
                r[i] = o;
            }
        }
        return r;
    }
}
