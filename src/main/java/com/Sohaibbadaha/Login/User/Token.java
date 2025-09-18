package com.Sohaibbadaha.Login.User;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Token {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String token;
    private LocalDateTime createdat;
    private LocalDateTime expiresat;
    private LocalDateTime validatedat;
    @ManyToOne()
    @JoinColumn(name = "userId" ,nullable = false)
    private User user;

    public Token() {
    }

    public Token(Integer id, String token, LocalDateTime createdat, LocalDateTime expiresat, LocalDateTime validatedat, User user) {
        this.id = id;
        this.token = token;
        this.createdat = createdat;
        this.expiresat = expiresat;
        this.validatedat = validatedat;
        this.user = user;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public LocalDateTime getCreatedat() {
        return createdat;
    }

    public void setCreatedat(LocalDateTime createdat) {
        this.createdat = createdat;
    }

    public LocalDateTime getExpiresat() {
        return expiresat;
    }

    public void setExpiresat(LocalDateTime expiresat) {
        this.expiresat = expiresat;
    }

    public LocalDateTime getValidatedat() {
        return validatedat;
    }

    public void setValidatedat(LocalDateTime validatedat) {
        this.validatedat = validatedat;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
