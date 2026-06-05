package com.example.challenge.webhooks;

import com.example.challenge.webhooks.db.PaymentEventRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;

@Service
public class PaymentService {
    PaymentEventRepository repository;

    public PaymentService(PaymentEventRepository repository) {
        this.repository = repository;
    }

    public void createPaymentEvent(PaymentEvent event) {
        repository.createEntry(event);
    }

    public PaymentEventResponse getPaymentEvent(String eventId) {
        var result = repository.findEntryById(eventId);

        if (result.isEmpty()) throw new HttpClientErrorException(HttpStatus.NOT_FOUND, "No entry found");

        var row = result.get();
        return new PaymentEventResponse(row.getEventId(), row.getStatus(), row.getCreatedAt(), row.getPayload());
    }

    public List<PaymentEventResponse> getPaymentEvents() {
        return repository.findEntries().stream().map(item -> new PaymentEventResponse(
                item.getEventId(), item.getStatus(), item.getCreatedAt(), item.getPayload())).toList();
    }
}
