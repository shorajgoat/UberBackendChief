package com.UberBackend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.UberBackend.dto.ApiResponseDto;
import com.UberBackend.dto.PaymentResponseDto;
import com.UberBackend.service.PaymentService;
import com.UberBackend.utils.JwtUtil;
import java.math.BigDecimal;
import jakarta.validation.constraints.DecimalMin;
import org.springframework.validation.annotation.Validated;


@RestController
@Validated
@RequestMapping("/api/v1/payments")
public class PaymentController {
	

	    @Autowired
	    private PaymentService paymentService;

	    @Autowired
	    private JwtUtil jwtUtil;

	    // Top up wallet
	    @PostMapping("/topup")
	    public ResponseEntity<ApiResponseDto<BigDecimal>> topUp(
	            @RequestHeader("Authorization") String authHeader,
	            @RequestParam @DecimalMin("0.01") BigDecimal amount) {
	        String email = extractEmail(authHeader);
	        BigDecimal balance = paymentService.topUpWallet(email, amount);
	        return ResponseEntity.ok(ApiResponseDto.success("Wallet topped up", balance));
	    }

	    // Get wallet balance
	    @GetMapping("/balance")
	    public ResponseEntity<ApiResponseDto<BigDecimal>> getBalance(
	            @RequestHeader("Authorization") String authHeader) {
	        String email = extractEmail(authHeader);
	        BigDecimal balance = paymentService.getBalance(email);
	        return ResponseEntity.ok(ApiResponseDto.success("Wallet balance", balance));
	    }

	    // Process payment
	    @PostMapping("/pay/{rideId}")
	    public ResponseEntity<ApiResponseDto<PaymentResponseDto>> processPayment(
	            @RequestHeader("Authorization") String authHeader,
	            @PathVariable Long rideId) {
	        String email = extractEmail(authHeader);
	        PaymentResponseDto response = paymentService.processPayment(email, rideId);
	        return ResponseEntity.ok(ApiResponseDto.success("Payment successful", response));
	    }

	    // Refund payment
	    @PostMapping("/refund/{rideId}")
	    public ResponseEntity<ApiResponseDto<PaymentResponseDto>> refundPayment(
	            @RequestHeader("Authorization") String authHeader,
	            @PathVariable Long rideId) {
	        String email = extractEmail(authHeader);
	        PaymentResponseDto response = paymentService.refundPayment(email, rideId);
	        return ResponseEntity.ok(ApiResponseDto.success("Payment refunded", response));
	    }

	    // Payment history
	    @GetMapping("/history")
	    public ResponseEntity<ApiResponseDto<List<PaymentResponseDto>>> getHistory(
	            @RequestHeader("Authorization") String authHeader) {
	        String email = extractEmail(authHeader);
	        List<PaymentResponseDto> response = paymentService.getPaymentHistory(email);
	        return ResponseEntity.ok(ApiResponseDto.success("Payment history", response));
	    }

	    private String extractEmail(String authHeader) {
	        String token = authHeader.substring(7);
	        return jwtUtil.extractEmail(token);
	    }
}


