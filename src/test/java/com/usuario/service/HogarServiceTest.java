package com.usuario.service;




import com.usuario.model.Hogar;
import com.usuario.repository.HogarRepository;
import com.usuario.service.HogarService;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Collections;

import com.usuario.service.HogarService;
import com.usuario.repository.HogarRepository;
import com.usuario.model.Hogar;

import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(MockitoExtension.class)
public class HogarServiceTest {

    @Mock
    private HogarRepository hogarRepository;

    @InjectMocks
    private HogarService hogarService;

    @Test
    void testFindAll() {
        Hogar hogar = new Hogar(1, "Casa A", "Calle Falsa 123", "Santiago", "RM", Collections.emptyList());

        when(hogarRepository.findAll()).thenReturn(List.of(hogar));

        List<Hogar> hogares = hogarService.findAll();

        assertNotNull(hogares);
        assertEquals(1, hogares.size());
        assertEquals("Casa A", hogares.get(0).getNombre());
    }
}
