package GestorTareasPackage;

public class Tarea {
    private String titulo;
    private boolean completada;

    public Tarea(String titulo) {
        this.titulo = titulo;
        this.completada = false;
    }

    public void mostrarInfo() {
    	String estado = completada ? "Estado: completada" : "Estado: por hacer";
        System.out.println("Tarea: " + titulo + estado);
    }
    
    public void marcarCompletada() {
        this.completada = true;
    }
}
