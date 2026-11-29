import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public final class RegistroActividades {
    private static final RegistroActividades INSTANCIA = new RegistroActividades();
    private final List<ActividadBiblioteca> historial = new ArrayList<>();
    private RegistroActividades() { }
    public static RegistroActividades getInstancia() { return INSTANCIA; }

    public synchronized ActividadBiblioteca registrar(String sector, String descripcion) {
        if (sector == null || sector.isBlank() || descripcion == null || descripcion.isBlank())
            throw new IllegalArgumentException("Sector y descripción obligatorios");
        ActividadBiblioteca actividad = new ActividadBiblioteca(LocalDateTime.now(), sector, descripcion);
        historial.add(actividad);
        return actividad;
    }
    public synchronized List<ActividadBiblioteca> historialCompleto() { return List.copyOf(historial); }
    public synchronized List<ActividadBiblioteca> porSector(String sector) {
        return historial.stream().filter(a -> a.sector().equalsIgnoreCase(sector)).toList();
    }
    public synchronized int cantidad() { return historial.size(); }
}
