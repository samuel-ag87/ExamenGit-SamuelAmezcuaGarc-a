package GestorTareasPackage;

public class Tarea {
    private String titulo;
    private boolean completada;

    public Tarea(String titulo) {
        this.titulo = titulo;
        this.completada = false;
    }

    public void mostrarInfo() {
        System.out.println("Tarea: " + titulo );
    }
    
    public void marcarCompletada() {
        this.completada = true;
    }
    
    public void mostrar() {
        System.out.println("mE LAMO AISHQpdfiux");
    }
}
