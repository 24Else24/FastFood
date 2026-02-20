import java.util.Scanner;

public class Metodos {
    Scanner sc = new Scanner(System.in);

    public ObjFastFood[] IngPedido(ObjFastFood[] r) {
        for (int i = 0; i < r.length; i++) {
            ObjFastFood o = new ObjFastFood();
            boolean respuestaValida = false;
            System.out.println("====================================================");
            System.out.println("Ingresando pedido " + (i + 1) + " de " + r.length);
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
                        respuestaValida = true;
                        break;
                    } else if (Sel.equals("2")) {
                        o.setTipoComida(2);
                        respuestaValida = true;
                        break;
                    } else if (Sel.equals("3")) {
                        o.setTipoComida(3);
                        respuestaValida = true;
                        break;
                    } else if (Sel.equals("4")) {
                        o.setTipoComida(4);
                        respuestaValida = true;
                        break;
                    } else
                        System.out.println("Opcion Invalida");

                } catch (Exception e) {
                    System.out.println("Error: Entrada inválida. Intente de nuevo.");
                }

            }
            respuestaValida = false;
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
                        respuestaValida = true;
                        break;
                    } else if (Sel.equals("2")) {
                        o.setTamano(2);
                        respuestaValida = true;
                        break;
                    } else if (Sel.equals("3")) {
                        o.setTamano(3);
                        respuestaValida = true;
                        break;
                    } else
                        System.out.println("Opcion Invalida");

                } catch (Exception e) {
                    System.out.println("Error: Entrada inválida. Intente de nuevo.");
                }
            }

            System.out.println("Ingrese el precio:");
            o.setPrecio(sc.nextDouble());

            System.out.println("Ingrese la cantidad:");
            o.setCantidad(sc.nextInt());

            o.setTotal(o.getPrecio() * o.getCantidad());
            o.setNumPedido(i + 1);

            r[i] = o;
        }
        return r;
    }

    public void MostrarPedido(ObjFastFood[] r) {
        System.out.println("Ingrese el numero de pedido a buscar:");
        int numBuscado = sc.nextInt();
        boolean encontrado = false;

        for (int i = 0; i < r.length; i++) {
            if (r[i] != null && numBuscado == r[i].getNumPedido()) {
                System.out.println("====================================================");
                System.out.println("Numero de pedido: " + r[i].getNumPedido());
                switch (r[i].getTipoComida()) {
                    case 1:
                        System.out.println("Perro");
                        break;
                    case 2:
                        System.out.println("Hamburguesa");
                        break;
                    case 3:
                        System.out.println("Salchipapas");
                        break;
                    case 4:
                        System.out.println("Perra");
                        break;
                    default:
                        break;
                }
                switch (r[i].getTamano()) {
                    case 1:
                        System.out.println("Grande");
                        break;
                    case 2:
                        System.out.println("Mediano");
                        break;
                    case 3:
                        System.out.println("Pequeño");
                        break;

                    default:
                        break;
                }
                System.out.println("Precio: " + r[i].getPrecio());
                System.out.println("Cantidad: " + r[i].getCantidad());
                System.out.println("Total: " + r[i].getTotal());
                System.out.println("====================================================");
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("Numero de pedido no encontrado");
        }
    }

    public ObjFastFood[] ModificarPedido(ObjFastFood[] r) {
        System.out.println("Ingrese el numero de pedido a buscar:");
        int numBuscado = sc.nextInt();
        boolean encontrado = false;
        for (int i = 0; i < r.length; i++) {
            if (r[i] != null && numBuscado == r[i].getNumPedido()) {
                System.out.println("====================================================");
                System.out.println("Numero de pedido a modificar es: " + r[i].getNumPedido());
                ObjFastFood o = new ObjFastFood();
                boolean respuestaValida = false;
                System.out.println("====================================================");
                System.out.println("Ingresando pedido " + (i + 1) + " de " + r.length);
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
                            respuestaValida = true;
                            break;
                        } else if (Sel.equals("2")) {
                            o.setTipoComida(2);
                            respuestaValida = true;
                            break;
                        } else if (Sel.equals("3")) {
                            o.setTipoComida(3);
                            respuestaValida = true;
                            break;
                        } else if (Sel.equals("4")) {
                            o.setTipoComida(4);
                            respuestaValida = true;
                            break;
                        } else
                            System.out.println("Opcion Invalida");

                    } catch (Exception e) {
                        System.out.println("Error: Entrada inválida. Intente de nuevo.");
                    }

                }
                respuestaValida = false;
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
                            respuestaValida = true;
                            break;
                        } else if (Sel.equals("2")) {
                            o.setTamano(2);
                            respuestaValida = true;
                            break;
                        } else if (Sel.equals("3")) {
                            o.setTamano(3);
                            respuestaValida = true;
                            break;
                        } else
                            System.out.println("Opcion Invalida");

                    } catch (Exception e) {
                        System.out.println("Error: Entrada inválida. Intente de nuevo.");
                    }
                }

                System.out.println("Ingrese el precio:");
                o.setPrecio(sc.nextDouble());

                System.out.println("Ingrese la cantidad:");
                o.setCantidad(sc.nextInt());

                o.setTotal(o.getPrecio() * o.getCantidad());
                o.setNumPedido(i + 1);

                r[i] = o;
            }
            encontrado = true;
            break;
        }
        return r;
    }

    public ObjFastFood[] RealizarVenta(ObjFastFood[] r) {
        System.out.println("Ingrese el numero de pedido a Realizar:");
        int numBuscado = sc.nextInt();
        for (int i = 0; i < r.length; i++) {
            if (r[i] != null && numBuscado == r[i].getNumPedido()) {
                r[i].setEstadoPedido(true);
                break;
            } else {
                System.out.println("Pedido no encontrado. Vuelvalo a intentar: ");
            }
            System.out.println("Pedido Realizado");
        }
        return r;
    }
}