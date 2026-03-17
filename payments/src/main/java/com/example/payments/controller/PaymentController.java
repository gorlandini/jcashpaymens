package com.example.payments.controller;

import com.example.payments.dto.PaymentDTO;
import com.example.payments.repository.PaymentRepository;
import com.example.payments.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<PaymentDTO> createPayment(@RequestBody @Valid PaymentDTO payment){
        PaymentDTO p = paymentService.registerPayment(payment);
        return new ResponseEntity<>(p, HttpStatus.CREATED);
    }

    @GetMapping()
    public ResponseEntity<List<PaymentDTO>> getAllPayments(){
        List<PaymentDTO> l = paymentService.getAllTransactions();
        return new ResponseEntity<>(l, HttpStatus.OK);
    }



}
