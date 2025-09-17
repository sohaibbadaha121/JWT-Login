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


}
