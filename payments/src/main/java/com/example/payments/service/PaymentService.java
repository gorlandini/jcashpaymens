package com.example.payments.service;

import com.example.payments.dto.PaymentDTO;
import com.example.payments.dto.UserDTO;
import com.example.payments.model.Payments;
import com.example.payments.model.User;
import com.example.payments.repository.PaymentRepository;
import com.example.payments.repository.UserRepository;
import org.hibernate.grammars.hql.HqlParser;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;


    public PaymentService(PaymentRepository paymentRepository, UserRepository userRepository) {
        this.paymentRepository = paymentRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public PaymentDTO registerPayment(PaymentDTO payment){
        // verifying if sender exists
        User sender = userRepository.findById(payment.senderId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Remetente não encontrado"));

        User receiver = userRepository.findById(payment.receiverId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Destinatário não encontrado"));

        BigDecimal saldo = sender.getBalance();
        if(saldo.compareTo(payment.amount()) < 0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Saldo insuficiente");
        }

        BigDecimal zero = new BigDecimal(0);
        if(payment.amount().compareTo(zero) <= 0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Saldo insuficiente");
        }

        Payments p = new Payments();
        p.setSenderId(sender.getId());
        p.setReceiverId(receiver.getId());
        p.setAmount(payment.amount());
        p.setDatetime(LocalDateTime.now());
        Payments pay = paymentRepository.save(p);




        sender.setBalance(sender.getBalance().subtract(payment.amount()));
        receiver.setBalance(receiver.getBalance().add(payment.amount()));
        userRepository.save(receiver);
        userRepository.save(sender);

        return new PaymentDTO(
                p.getId(),
                p.getSenderId(),
                p.getReceiverId(),
                p.getAmount(),
                p.getDatetime()
        );


    }

    public List<PaymentDTO> getAllTransactions() {
        List<Payments> transactions = paymentRepository.findAll();

        return transactions.stream()
                .map(p -> new PaymentDTO(
                        p.getId(),
                        p.getSenderId(),
                        p.getReceiverId(),
                        p.getAmount(),
                        p.getDatetime()
                ))
                .collect(Collectors.toList());
    }



}
