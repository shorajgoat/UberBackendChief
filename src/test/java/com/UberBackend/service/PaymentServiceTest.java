package com.UberBackend.service;

import com.UberBackend.Entity.Payment;
import com.UberBackend.Entity.Ride;
import com.UberBackend.Entity.User;
import com.UberBackend.enums.PaymentStatus;
import com.UberBackend.enums.RideStatus;
import com.UberBackend.exceptions.InvalidCredentialsException;
import com.UberBackend.repository.PaymentRepository;
import com.UberBackend.repository.RideRepository;
import com.UberBackend.repository.UserRepository;
import com.UberBackend.repository.WalletRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock private PaymentRepository paymentRepository;
    @Mock private RideRepository rideRepository;
    @Mock private UserRepository userRepository;
    @Mock private WalletRepository walletRepository;
    private PaymentService service;

    @BeforeEach
    void setUp() {
        service = new PaymentService();
        ReflectionTestUtils.setField(service, "paymentRepo", paymentRepository);
        ReflectionTestUtils.setField(service, "rideRepo", rideRepository);
        ReflectionTestUtils.setField(service, "userRepo", userRepository);
        ReflectionTestUtils.setField(service, "walletRepo", walletRepository);
    }

    @Test
    void refundRejectsRepeatedRefund() {
        User rider = new User();
        rider.setEmail("rider@example.com");
        Payment payment = new Payment();
        payment.setUser(rider);
        payment.setStatus(PaymentStatus.REFUNDED);
        payment.setRide(new Ride());
        when(paymentRepository.findByRideId(30L)).thenReturn(Optional.of(payment));

        assertThrows(InvalidCredentialsException.class,
                () -> service.refundPayment("rider@example.com", 30L));
    }
}
