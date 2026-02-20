public class ObjFastFood {
    private int TipoComida;
    private int Tamano;
    private double Precio;
    private int Cantidad;
    private double Total;
    private int NumPedido;
    private boolean EstadoPedido;

    public ObjFastFood() {
    }

    

    public ObjFastFood(int tipoComida, int tamano, double precio, int cantidad, double total, int numPedido, boolean estadoPedido) {
        TipoComida = tipoComida;
        Tamano = tamano;
        Precio = precio;
        Cantidad = cantidad;
        Total = total;
        NumPedido = numPedido;
        EstadoPedido = estadoPedido;
    }   



    public int getTipoComida() {
        return TipoComida;
    }

    public void setTipoComida(int TipoComida) {
        this.TipoComida = TipoComida;
    }

    public int getTamano() {
        return Tamano;
    }

    public void setTamano(int Tamano) {
        this.Tamano = Tamano;
    }

    public double getPrecio() {
        return Precio;
    }

    public void setPrecio(double Precio) {
        this.Precio = Precio;
    }

    public int getCantidad() {
        return Cantidad;
    }

    public void setCantidad(int Cantidad) {
        this.Cantidad = Cantidad;
    }

    public double getTotal() {
        return Total;
    }

    public void setTotal(double Total) {
        this.Total = Total;
    }

    public int getNumPedido() {
        return NumPedido;
    }

    public void setNumPedido(int NumPedido) {
        this.NumPedido = NumPedido;
    }

    public boolean isEstadoPedido() {
        return EstadoPedido;
    }

    public void setEstadoPedido(boolean estadoPedido) {
        EstadoPedido = estadoPedido;
    }
}