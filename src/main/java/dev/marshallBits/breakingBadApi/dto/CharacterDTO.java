package dev.marshallBits.breakingBadApi.dto;

import dev.marshallBits.breakingBadApi.models.CharacterStatus;

import java.util.List;


/*
 Data Transfer Object para Character.
 Aunque representa exactamente la misma estructura que la entidad Character,
 se utiliza para separar la lógica de negocio de la lógica de presentación.
 Si en algún momento queremos ocultar algunos campos de la entidad Character que
 mandemos al cliente, podemos hacerlo fácilmente sin afectar la entidad original.
*/
public class CharacterDTO {
    private Long id;
    private String name;
    private String occupation;
    private CharacterStatus status;
    private String imageUrl;

    public CharacterDTO() {

    }

    public CharacterDTO(Long id, String name, String occupation, CharacterStatus status, String imageUrl) {
        this.id = id;
        this.name = name;
        this.occupation = occupation;
        this.status = status;
        this.imageUrl = imageUrl;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public CharacterStatus getStatus() {
        return status;
    }

    public void setStatus(CharacterStatus status) {
        this.status = status;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    @Override
    public String toString() {
        return "CharacterDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", occupation='" + occupation + '\'' +
                ", status=" + status +
                ", imageUrl='" + imageUrl + '\'' +
                '}';
    }
}
