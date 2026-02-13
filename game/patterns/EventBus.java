//patron singleton y observer combinados, el event bus es un sistema de comunicación entre componentes que permite a los objetos suscribirse a eventos y recibir notificaciones cuando esos eventos ocurren. Es una forma de implementar el patrón observer de manera más flexible y desacoplada, ya que los objetos no necesitan conocer directamente a los emisores de los eventos.

package game.patterns;

import java.util.*;
import java.util.function.Consumer;

public class EventBus {
    private static EventBus instancia;
    private Map<Class<?>, List<Consumer<?>>> suscriptores = new HashMap<>();
    
    private EventBus() {}
    
    public static EventBus obtenerInstancia() {
        if (instancia == null) {
            instancia = new EventBus();
        }
        return instancia;
    }
    
    public <T> void suscribir(Class<T> tipo, Consumer<T> handler) {
        suscriptores.computeIfAbsent(tipo, k -> new ArrayList<>())
            .add(handler);
    }
    
    public <T> void desuscribir(Class<T> tipo, Consumer<T> handler) {
        List<Consumer<?>> handlers = suscriptores.get(tipo);
        if (handlers != null) {
            handlers.remove(handler);
        }
    }
    
    public <T> void publicar(T evento) {
        List<Consumer<?>> handlers = suscriptores.get(evento.getClass());
        if (handlers != null) {
            handlers.forEach(h -> ((Consumer<T>) h).accept(evento));
        }
    }
}