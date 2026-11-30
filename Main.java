public class Main {
    public static void main(String[] args) {
        RegistroActividades registro = RegistroActividades.getInstancia();
        SectorBiblioteca prestamos = new SectorBiblioteca("Préstamos", registro);
        SectorBiblioteca devoluciones = new SectorBiblioteca("Devoluciones", RegistroActividades.getInstancia());
        SectorBiblioteca atencion = new SectorBiblioteca("Atención a socios", registro);
        prestamos.registrarActividad("Préstamo del libro B-102 a la socia S-15");
        devoluciones.registrarActividad("Devolución del libro B-088");
        atencion.registrarActividad("Alta de socio S-43");
        System.out.println("Historial en orden de incorporación:");
        registro.historialCompleto().forEach(System.out::println);
        System.out.println("Eventos de préstamos: " + registro.porSector("Préstamos").size());
        System.out.println("Total de eventos: " + registro.cantidad());
    }
}
