package com.yheinder.yecoft.event;

import javax.swing.SwingUtilities;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Generic, thread-safe Event Bus. Centralizes event publishing and subscription
 * by mapping each class type to its respective listeners.
 */
public class EventBus {
  //Internal map: Event Type (Class<T>) -> List of registered Listeners
  private static final Map<Class<?>, List<EventListener<Object>>> subscribers = new ConcurrentHashMap<>();

  private EventBus(){}

  /**
   * Registers a subscriber for a specific event type.
   *
   * @param <T>       Event type.
   * @param eventType Class of the event to listen for (e.g., ProductDto.class).
   * @param listener  An instance that implements EventListener<T>.
   */
  @SuppressWarnings("unchecked")
  public static <T> void subscribe(Class<T> eventType, EventListener<T> listener){
    if(eventType == null || listener == null) return;

    subscribers.computeIfAbsent(eventType, _ -> new CopyOnWriteArrayList<>())
      .add((EventListener<Object>) listener);
  }

  /**
   * Removes a subscriber's registration for a specific event.
   *
   * @param <T>       Event type.
   * @param eventType Class of the event from which you wish to unsubscribe.
   * @param listener  Listener instance to remove.
   */
  @SuppressWarnings("unchecked")
  public static <T> void unsubscribe(Class<T> eventType, EventListener<T> listener) {
    if (eventType == null || listener == null) return;

    List<EventListener<Object>> listeners = subscribers.get(eventType);
    if (listeners != null) {
      listeners.remove((EventListener<Object>) listener);
    }
  }

  /**
   * Publish an event. The bus automatically detects the object's class.
   * and invokes the onEvent(...) method of all subscribers registered for that type.
   *
   * @param event Instance of the event to be published.
   */
  public static void publish(Object event) {
    if (event == null) return;

    Class<?> eventType = event.getClass();
    List<EventListener<Object>> listeners = subscribers.get(eventType);

    if (listeners != null && !listeners.isEmpty()) {
      Runnable notifyTask = () -> {
        for (EventListener<Object> listener : listeners) {
          try {
            listener.onEvent(event);
          } catch (Exception e) {
            System.err.println("[EventBus Error] " + listener.getClass().getSimpleName() + ": " + e.getMessage());
          }
        }
      };

      // Garantiza que la UI de Swing no colapse si se publica desde un hilo secundario
      if (SwingUtilities.isEventDispatchThread()) {
        notifyTask.run();
      } else {
        SwingUtilities.invokeLater(notifyTask);
      }
    }
  }

  /**
   * Clears all subscribers registered on the bus.
   */
  public static void clear() {
    subscribers.clear();
  }
}
