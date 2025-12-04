package modelo;

import java.time.LocalDate;

public class TransportePublico {

    private double velocidad;          // km/h
    private int capacidad;             // Personas
    private boolean seguridad;         // Seguro o no
    private double precio;             // Precio del pasaje
    private String comodidad;          // Nivel de comodidad
    private LocalDate fechaUltimaRevision;

    // Constructor vacío
    public TransportePublico() {
        this.velocidad = 30;
        this.capacidad = 20;
        this.seguridad = true;
        this.precio = 2500;
        this.comodidad = "Regular";
        this.fechaUltimaRevision = LocalDate.now();
    }

    // Constructor con parámetros (usando setters)
    public TransportePublico(double velocidad, int capacidad, boolean seguridad,
                             double precio, String comodidad, LocalDate fechaUltimaRevision) {
        setVelocidad(velocidad);
        setCapacidad(capacidad);
        setSeguridad(seguridad);
        setPrecio(precio);
        setComodidad(comodidad);
        setFechaUltimaRevision(fechaUltimaRevision);
    }

    // Getters y Setters con validaciones
    public double getVelocidad() { return velocidad; }
    public void setVelocidad(double velocidad) {
        if (velocidad <= 0) velocidad = 1;
        this.velocidad = velocidad;
    }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) {
        if (capacidad < 1) capacidad = 1;
        this.capacidad = capacidad;
    }

    public boolean isSeguridad() { return seguridad; }
    public void setSeguridad(boolean seguridad) {
        this.seguridad = seguridad;
    }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) {
        if (precio < 0 || precio > 5000) precio = 0;
        this.precio = precio;
    }

    public String getComodidad() { return comodidad; }
    public void setComodidad(String comodidad) {
        if (comodidad == null || comodidad.isBlank()) comodidad = "Desconocido";
        this.comodidad = comodidad;
    }

    public LocalDate getFechaUltimaRevision() { return fechaUltimaRevision; }
    public void setFechaUltimaRevision(LocalDate fechaUltimaRevision) {
        if (fechaUltimaRevision == null || fechaUltimaRevision.isAfter(LocalDate.now()))
            fechaUltimaRevision = LocalDate.now();
        this.fechaUltimaRevision = fechaUltimaRevision;
    }

    @Override
    public String toString() {
        return "TransportePublico{" +
                "velocidad=" + velocidad +
                ", capacidad=" + capacidad +
                ", seguridad=" + seguridad +
                ", precio=" + precio +
                ", comodidad='" + comodidad + '\'' +
                ", fechaUltimaRevision=" + fechaUltimaRevision +
                '}';
    }
}

