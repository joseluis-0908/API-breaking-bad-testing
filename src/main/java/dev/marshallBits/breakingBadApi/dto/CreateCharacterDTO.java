package dev.marshallBits.breakingBadApi.dto;

import dev.marshallBits.breakingBadApi.models.CharacterStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
public class CreateCharacterDTO {

    // TODO: Agregar las validaciones apropiadas
    // Usar @NotBlank para campos de texto obligatorios
    // Usar @NotNull para campos obligatorios
    // Usar @Size para limitar longitud de texto
    @Size(max = 100)
    @NotBlank
    @NotNull
    private String name;

    @Size(max = 200)
    @NotBlank
    @NotNull
    private String occupation;

    @NotNull
    private CharacterStatus status;

    private String imageUrl;

    public CreateCharacterDTO(String name, String occupation, CharacterStatus status, String imageUrl) {
        this.name = name;
        this.occupation = occupation;
        this.status = status;
        this.imageUrl = imageUrl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public CharacterStatus getStatus() {
        return status;
    }

    public void setStatus(CharacterStatus status) {
        this.status = status;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    @Override
    public String toString() {
        return "CreateCharacterDTO{" +
                "name='" + name + '\'' +
                ", occupation='" + occupation + '\'' +
                ", status=" + status +
                ", imageUrl='" + imageUrl + '\'' +
                '}';
    }
}
