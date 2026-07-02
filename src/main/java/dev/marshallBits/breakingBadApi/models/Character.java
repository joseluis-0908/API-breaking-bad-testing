package dev.marshallBits.breakingBadApi.models;

import jakarta.persistence.*;
import lombok.Builder;


import java.util.List;

@Entity
@Table(name = "characters") // si no ponemos el nombre, JPA usará "character" por defecto, en este caso queremos que se llame "characters"
@Builder
public class Character {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false) // nullable = false significa que este campo no puede ser nulo, así que es obligatorio
    private String name;

    @Column(nullable = false)
    private String occupation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CharacterStatus status; // vivo o muerto

    private String imageUrl;

    public Character() {}

    public Character(Long id, String name, String occupation, CharacterStatus status, String imageUrl) {
        this.id = id;
        this.name = name;
        this.occupation = occupation;
        this.status = status;
        this.imageUrl = imageUrl;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getOccupation() { return occupation; }
    public void setOccupation(String occupation) { this.occupation = occupation; }

    public CharacterStatus getStatus() { return status; }
    public void setStatus(CharacterStatus status) { this.status = status; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    @Override
    public String toString() {
        return "Character{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", occupation='" + occupation + '\'' +
                ", status=" + status +
                ", imageUrl='" + imageUrl + '\'' +
                '}';
    }
}
