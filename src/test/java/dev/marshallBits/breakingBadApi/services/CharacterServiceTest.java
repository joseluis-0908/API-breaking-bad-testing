package dev.marshallBits.breakingBadApi.services;

import dev.marshallBits.breakingBadApi.dto.CharacterDTO;
import dev.marshallBits.breakingBadApi.models.Character;
import dev.marshallBits.breakingBadApi.models.CharacterStatus;
import dev.marshallBits.breakingBadApi.repositories.CharacterRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CharacterServiceTest {
    //Mock Significa falso o imitación
    //Crearemos una imitación de characterRepository
    @Mock
    CharacterRepository characterRepository;

    @InjectMocks
    CharacterServiceImpl characterService;

    Character walter;
    @BeforeEach
    void setUp(){
        walter = Character
                .builder()
                .name("Walter White")
                .status(CharacterStatus.ALIVE)
                .occupation("Teacher")
                .build();
    }
    @Test
    @DisplayName("Recibe a Walter a través de ID")
    void getWalterById(){
        Long characterId = 1L;
        when(characterRepository.findById(1L)).thenReturn(Optional.of(walter));
        CharacterDTO result = characterService.findById(characterId);

        assertEquals("Walter White", result.getName());
        assertEquals("Teacher", result.getOccupation());
        // con esta linea de codigo nos aseguramos que el service llama al repository
        verify(characterRepository).findById(characterId);
    }
}
