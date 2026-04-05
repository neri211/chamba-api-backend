package com.chamba.api.controller;

import com.stripe.Stripe;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {

    // 1. Jalamos tu llave secreta del archivo de propiedades
    @Value("${stripe.api.key}")
    private String stripeApiKey;

    // 2. Encendemos Stripe en el momento en que arranca el servidor
    @PostConstruct
    public void init() {
        Stripe.apiKey = stripeApiKey;
    }

    // 3. El endpoint para preparar el cobro
    @PostMapping("/crear-intencion")
    public ResponseEntity<Map<String, String>> crearIntencionPago(@RequestBody Map<String, Object> data) {
        try {
            // Sacamos el monto que nos mande el celular (ej. 500)
            // ¡OJO! Stripe cobra en centavos. 500 pesos = 50000 centavos.
            int monto = Integer.parseInt(data.get("monto").toString()) * 100;

            // Le decimos a Stripe cuánto vamos a cobrar y en qué moneda
            PaymentIntentCreateParams params =
                    PaymentIntentCreateParams.builder()
                            .setAmount((long) monto)
                            .setCurrency("mxn")
                            .build();

            PaymentIntent intent = PaymentIntent.create(params);

            // Le devolvemos el "Client Secret" a tu celular
            Map<String, String> response = new HashMap<>();
            response.put("clientSecret", intent.getClientSecret());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }
    }
}