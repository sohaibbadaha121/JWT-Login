package com.Sohaibbadaha.Login.favoritesCats;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface favoritesRepo extends JpaRepository<favoritesCats ,Integer> {
    Optional<favoritesCats> findByUserEmailAndCatId(String email, String catId);

}
