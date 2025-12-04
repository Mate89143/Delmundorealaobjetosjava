package modelo;

public class Celular {

    private String marca;
    private String color;
    private int almacenamiento;      // GB
    private int camara;              // MP
    private String sistemaOperativo;
    private double precio;

    // Constructor vacío
    public Celular() {
        this.marca = "Genérico";
        this.color = "Azult";
        this.almacenamiento = 256;
        this.camara = 108;
        this.sistemaOperativo = "Android";
        this.precio = 700000;
    }

    // Constructor con parámetros
    public Celular(String marca, String color, int almacenamiento, int camara,
                   String sistemaOperativo, double precio) {
        setMarca(marca);
        setColor(color);
        setAlmacenamiento(almacenamiento);
        setCamara(camara);
        setSistemaOperativo(sistemaOperativo);
        setPrecio(precio);
    }

    // Setters con validaciones
    public void setMarca(String marca) {
        if (marca == null || marca.isBlank()) marca = "Desconocido";
        this.marca = marca;
    }

    public void setColor(String color) {
        if (color == null || color.isBlank()) color = "Azul";
        this.color = color;
    }

    public void setAlmacenamiento(int almacenamiento) {
        if (almacenamiento < 8) almacenamiento = 8;
        this.almacenamiento = almacenamiento;
    }

    public void setCamara(int camara) {
        if (camara < 1) camara = 1;
        this.camara = camara;
    }

    public void setSistemaOperativo(String sistemaOperativo) {
        if (sistemaOperativo == null || sistemaOperativo.isBlank())
            sistemaOperativo = "Android";
        this.sistemaOperativo = sistemaOperativo;
    }

    public void setPrecio(double precio) {
        if (precio < 0 || precio > 10000000) precio = 0;
        this.precio = precio;
    }

    // Getters
    public String getMarca() { return marca; }
    public String getColor() { return color; }
    public int getAlmacenamiento() { return almacenamiento; }
    public int getCamara() { return camara; }
    public String getSistemaOperativo() { return sistemaOperativo; }
    public double getPrecio() { return precio; }

    @Override
    public String toString() {
        return "Celular{" +
                "marca='" + marca + '\'' +
                ", color='" + color + '\'' +
                ", almacenamiento=" + almacenamiento +
                ", camara=" + camara +
                ", sistemaOperativo='" + sistemaOperativo + '\'' +
                ", precio=" + precio +
                '}';
    }
}
