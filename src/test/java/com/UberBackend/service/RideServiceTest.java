package com.UberBackend.service;

import com.UberBackend.Entity.Ride;
import com.UberBackend.Entity.User;
import com.UberBackend.enums.RideStatus;
import com.UberBackend.exceptions.InvalidCredentialsException;
import com.UberBackend.repository.RideRepository;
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
class RideServiceTest {

    @Mock private RideRepository rideRepository;
    private RideService service;

    @BeforeEach
    void setUp() {
        service = new RideService();
        ReflectionTestUtils.setField(service, "rideRepo", rideRepository);
    }

    @Test
    void cancelRejectsUserWhoIsNotRiderOrDriver() {
        User rider = new User();
        rider.setEmail("rider@example.com");
        User driver = new User();
        driver.setEmail("driver@example.com");
        Ride ride = new Ride();
        ride.setUser(rider);
        ride.setDriver(driver);
        ride.setRideStatus(RideStatus.REQUESTED);
        when(rideRepository.findById(20L)).thenReturn(Optional.of(ride));

        assertThrows(InvalidCredentialsException.class,
                () -> service.cancelRide("other@example.com", 20L));
    }
}
