package modelo;

public class YouTubeMusic {

    private String cuenta;
    private String cancionActual;
    private String artistaActual;
    private String playlistActual;
    private boolean premium;
    private int tiempoReproduccion; // segundos escuchados

    // Constructor vacío
    public YouTubeMusic() {
        this.cuenta = "sin_cuenta@gmail.com";
        this.cancionActual = "Ninguna";
        this.artistaActual = "N/A";
        this.playlistActual = "Sin playlist";
        this.premium = false;
        this.tiempoReproduccion = 0;
    }

    // Constructor con parámetros
    public YouTubeMusic(String cuenta, String cancionActual, String artistaActual,
                        String playlistActual, boolean premium, int tiempoReproduccion) {
        setCuenta(cuenta);
        setCancionActual(cancionActual);
        setArtistaActual(artistaActual);
        setPlaylistActual(playlistActual);
        setPremium(premium);
        setTiempoReproduccion(tiempoReproduccion);
    }

    // Getters y Setters con validaciones
    public void setCuenta(String cuenta) {
        if (cuenta == null || !cuenta.contains("@")) cuenta = "invalida@gmail.com";
        this.cuenta = cuenta;
    }

    public void setCancionActual(String cancionActual) {
        if (cancionActual == null || cancionActual.isBlank()) cancionActual = "Desconocida";
        this.cancionActual = cancionActual;
    }

    public void setArtistaActual(String artistaActual) {
        if (artistaActual == null || artistaActual.isBlank()) artistaActual = "Desconocido";
        this.artistaActual = artistaActual;
    }

    public void setPlaylistActual(String playlistActual) {
        if (playlistActual == null || playlistActual.isBlank()) playlistActual = "Ninguna";
        this.playlistActual = playlistActual;
    }

    public void setPremium(boolean premium) {
        this.premium = premium;
    }

    public void setTiempoReproduccion(int tiempoReproduccion) {
        if (tiempoReproduccion < 0) tiempoReproduccion = 0;
        this.tiempoReproduccion = tiempoReproduccion;
    }

    public String getCuenta() { return cuenta; }
    public String getCancionActual() { return cancionActual; }
    public String getArtistaActual() { return artistaActual; }
    public String getPlaylistActual() { return playlistActual; }
    public boolean isPremium() { return premium; }
    public int getTiempoReproduccion() { return tiempoReproduccion; }

    @Override
    public String toString() {
        return "YouTubeMusic{" +
                "cuenta='" + cuenta + '\'' +
                ", cancionActual='" + cancionActual + '\'' +
                ", artistaActual='" + artistaActual + '\'' +
                ", playlistActual='" + playlistActual + '\'' +
                ", premium=" + premium +
                ", tiempoReproduccion=" + tiempoReproduccion +
                '}';
    }
}

