package com.detour.api.bookings;

import com.detour.api.bookings.dto.BookingRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    @PostMapping("/initialize")
    public ResponseEntity<?> initializeBooking(@RequestBody BookingRequest request) {
        String paystackUrl = "https://api.paystack.co/transaction/initialize";

        // ⚠️ Put your actual Paystack Secret Test Key here later!
        String secretKey = "Bearer sk_test_10a6e73cff467290fa6d434105322893bf46cfeb";

        // Paystack expects the amount in Pesewas/Kobo (GHS multiplied by 100)
        int amountInPesewas = request.getAmount().multiply(new java.math.BigDecimal(100)).intValue();

        // Build the payload that Paystack expects using .put()
        Map<String, Object> payload = new HashMap<>();
        payload.put("email", request.getUserEmail());
        payload.put("amount", amountInPesewas);
        payload.put("callback_url", "https://standard.paystack.co/close");

        try {
            RestTemplate restTemplate = new RestTemplate();

            // Set up secure headers
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", secretKey);
            headers.set("Content-Type", "application/json");

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(payload, headers);

            // Send request to Paystack
            ResponseEntity<Map> response = restTemplate.postForEntity(paystackUrl, entity, Map.class);

            // Grab the payment data out of Paystack's response
            Map<String, Object> responseBody = response.getBody();

            if (responseBody != null && responseBody.get("data") != null) {
                Map<String, Object> data = (Map<String, Object>) responseBody.get("data");
                // Return the authorization_url back to your React Native mobile app
                return ResponseEntity.ok(data);
            } else {
                return ResponseEntity.badRequest().body("Paystack response was empty");
            }

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Payment Initialization Failed: " + e.getMessage());
        }
    }
}