package com.UberBackend.controller;

import com.UberBackend.Entity.DriverLocation;
import com.UberBackend.Entity.User;
import com.UberBackend.repository.DriverLocationRepository;
import com.UberBackend.repository.UserRepository;
import com.UberBackend.service.DriverService;
import com.UberBackend.utils.JwtUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DriverControllerTest {

    @Mock private UserRepository userRepository;
    @Mock private DriverService driverService;
    @Mock private JwtUtil jwtUtil;
    @Mock private DriverLocationRepository locationRepository;
    @InjectMocks private DriverController driverController;

    @Test
    void locationUpdateDoesNotSilentlyEnableAvailability() {
        User user = org.mockito.Mockito.mock(User.class);
        DriverLocation location = org.mockito.Mockito.mock(DriverLocation.class);
        when(jwtUtil.extractEmail("token")).thenReturn("driver@example.com");
        when(userRepository.findByEmail("driver@example.com")).thenReturn(Optional.of(user));
        when(user.getId()).thenReturn(7L);
        when(locationRepository.findByUserId(7L)).thenReturn(Optional.of(location));

        driverController.updateLocation("Bearer token", 27.7, 85.3);

        verify(location).setLatitude(27.7);
        verify(location).setLongitude(85.3);
        verify(location, never()).setIsAvailable(anyBoolean());
        verify(locationRepository).save(location);
    }
}
