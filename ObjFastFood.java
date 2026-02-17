public class ObjFastFood {
    private int TipoComida;
    private int Tamano;
    private String Desc;
    private double Precio;
    private double Servicio;
   
    public ObjFastFood() {
    }

    public ObjFastFood(int tipoComida, int tamano, String desc, double precio, double servicio) {
        TipoComida = tipoComida;
        Tamano = tamano;
        Desc = desc;
        Precio = precio;
        Servicio = servicio;
    }

    public int getTipoComida() {
        return TipoComida;
    }

    public void setTipoComida(int tipoComida) {
        TipoComida = tipoComida;
    }

    public int getTamano() {
        return Tamano;
    }

    public void setTamano(int tamano) {
        Tamano = tamano;
    }

    public String getDesc() {
        return Desc;
    }

    public void setDesc(String desc) {
        Desc = desc;
    }

    public double getPrecio() {
        return Precio;
    }

    public void setPrecio(double precio) {
        Precio = precio;
    }

    public double getServicio() {
        return Servicio;
    }

    public void setServicio(double servicio) {
        Servicio = servicio;
    }

    
}
