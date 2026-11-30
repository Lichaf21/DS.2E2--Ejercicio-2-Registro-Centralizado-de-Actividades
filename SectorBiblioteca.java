public final class SectorBiblioteca {
    private final String nombre;
    private final RegistroActividades registro;
    public SectorBiblioteca(String nombre, RegistroActividades registro) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Sector vacío");
        this.nombre = nombre;
        this.registro = registro;
    }
    public ActividadBiblioteca registrarActividad(String descripcion) {
        return registro.registrar(nombre, descripcion);
    }
}
