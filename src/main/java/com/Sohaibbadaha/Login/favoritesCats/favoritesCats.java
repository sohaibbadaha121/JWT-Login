package com.Sohaibbadaha.Login.favoritesCats;

import com.Sohaibbadaha.Login.User.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class favoritesCats {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String catId;
    @ManyToOne
    @JoinColumn(name = "user_id" ,nullable = false)
    private User user;
}

