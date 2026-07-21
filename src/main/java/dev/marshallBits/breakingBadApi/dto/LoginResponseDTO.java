package dev.marshallBits.breakingBadApi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class LoginResponseDTO {
    private String token;

    @Builder.Default
    private String tokenType = "Bearer";
    private String username;

    /*public LoginResponseDTO() {

    }

    public LoginResponseDTO(String token, String username, String tokenType) {
        this.token = token;
        this.username = username;
        this.tokenType = tokenType;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public String toString() {
        return "LoginResponseDTO{" +
                "token='" + token + '\'' +
                ", tokenType='" + tokenType + '\'' +
                ", username='" + username + '\'' +
                '}';
    }*/
}
