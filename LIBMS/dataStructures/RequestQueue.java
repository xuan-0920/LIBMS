package LIBMS.dataStructures;

import LIBMS.models.Request;
import java.io.Serializable;
import java.util.LinkedList;

public class RequestQueue implements Serializable {
    private static final long serialVersionUID = 1L;
    private LinkedList<Request> requests;

    public RequestQueue() {
        this.requests = new LinkedList<>();
    }

    public void enqueue(Request request) {
        requests.addLast(request);
    }

    public void enqueueAll(LinkedList<Request> requests) {
        this.requests.addAll(requests);
    }

    public Request dequeue() {
        return requests.pollFirst();
    }

    public boolean isEmpty() {
        return requests.isEmpty();
    }

    public LinkedList<Request> getAllRequests() {
        return new LinkedList<>(requests);
    }

    public Request findRequestById(String requestId) {
        for (Request request : requests) {
            if (request.getRequestId() != null && request.getRequestId().equals(requestId)) {
                return request;
            }
        }
        return null;
    }

    public void updateRequest(Request updatedRequest) {
        for (int i = 0; i < requests.size(); i++) {
            if (requests.get(i).getRequestId().equals(updatedRequest.getRequestId())) {
                requests.set(i, updatedRequest);
                return;
            }
        }
    }

    public void removeRequest(Request request) {
        requests.remove(request);
    }

    public void clear() {
        requests.clear();
    }
}
