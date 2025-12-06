package pack;

public class Tarea {
    
    public String descripcion;
    public int prioridad; 
    public boolean estaCompletada; 

    public Tarea(String descripcion, int prioridad) { 
        this.descripcion = descripcion;
        this.prioridad = prioridad; 
        this.estaCompletada = false;
    }

    public void marcarComoCompletada() {
        if (!estaCompletada) {
            estaCompletada = true; 
            System.out.println("[SISTEMA]: ¡Tarea marcada como terminada con éxito!");
        } else {
            System.out.println("[SISTEMA]: La tarea ya estaba marcada como completada.");
        }
    }

    public boolean esUrgente() {
        return prioridad == 1 && !estaCompletada;
    }
}
