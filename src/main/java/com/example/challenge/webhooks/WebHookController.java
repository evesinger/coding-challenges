package com.example.challenge.webhooks;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/webhooks")
public class WebHookController {
    final PaymentService paymentService;

    public WebHookController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/payment/events")
    public ResponseEntity<?> postPaymentEvent(@RequestBody PaymentEvent event) {
        paymentService.createPaymentEvent(event);
        return ResponseEntity.accepted().build();

    }

    @GetMapping("/payment/events/")
    public ResponseEntity<List<PaymentEventResponse>> getPaymentEvents() {
        var response = paymentService.getPaymentEvents();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/payment/events/{id}")
    public ResponseEntity<PaymentEventResponse> getPaymentEventStatus(
            @PathVariable String id) {
        var response = paymentService.getPaymentEvent(id);
        return ResponseEntity.ok(response);
    }
}
