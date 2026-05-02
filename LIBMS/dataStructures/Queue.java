package LIBMS.dataStructures;

import LIBMS.models.Request;
import java.util.LinkedList;

/**
 * A generic class representing a queue data structure.
 * @param <T> the type of elements in the queue
 */
public class Queue<T> {
    // The underlying list used to store queue elements
    private LinkedList<T> list = new LinkedList<>();

    /**
     * Adds an item to the end of the queue.
     * @param item the item to add
     */
    public void enqueue(T item) {
        list.addLast(item);
    }

    /**
     * Removes and returns the item at the front of the queue.
     * @return the item at the front of the queue
     * @throws IllegalStateException if the queue is empty
     */
    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return list.removeFirst();
    }

    /**
     * Returns the item at the front of the queue without removing it.
     * @return the item at the front of the queue
     * @throws IllegalStateException if the queue is empty
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return list.getFirst();
    }

    /**
     * Checks if the queue is empty.
     * @return true if the queue is empty, false otherwise
     */
    public boolean isEmpty() {
        return list.isEmpty();
    }

    /**
     * Returns all items in the queue as a LinkedList.
     * @return a LinkedList containing all items in the queue
     */
    public LinkedList<T> getAllItems() {
        return new LinkedList<>(list);
    }

    /**
     * Finds a request by its ID.
     * @param requestId the ID of the request to find
     * @return the request if found, otherwise null
     */
    public Request findRequestById(String requestId) {
        for (T item : list) {
            if (item instanceof Request) {
                Request request = (Request) item;
                if (request.getRequestId().equals(requestId)) {
                    return request;
                }
            }
        }
        return null;
    }

    /**
     * Updates an existing request in the queue.
     * @param updatedRequest the request with updated details
     */
    @SuppressWarnings("unchecked")
    public void updateRequest(Request updatedRequest) {
        for (int i = 0; i < list.size(); i++) {
            T item = list.get(i);
            if (item instanceof Request) {
                Request request = (Request) item;
                if (request.getRequestId().equals(updatedRequest.getRequestId())) {
                    list.set(i, (T) updatedRequest); // Cast updatedRequest to T
                    return;
                }
            }
        }
    }

    /**
     * Clears all items from the queue.
     */
    public void clear() {
        list.clear();
    }
}
