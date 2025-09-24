package com.Sohaibbadaha.Login.favoritesCats;

import com.Sohaibbadaha.Login.User.User;
import com.Sohaibbadaha.Login.User.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class favoritesService {

    private final favoritesRepo favoritesRepo;
    private final UserRepo userRepo;

    public favoritesService(favoritesRepo favoritesRepo, UserRepo userRepo) {
        this.favoritesRepo = favoritesRepo;
        this.userRepo = userRepo;
    }

    public favoritesResponse saveCat(favoritesRequest request) {
        User user = userRepo.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("User not found"));

        favoritesCats favorite = new favoritesCats();
        favorite.setCatId(request.catid());
        favorite.setUser(user);
        favoritesCats saved = favoritesRepo.save(favorite);
        return new favoritesResponse( saved.getCatId());
    }

    public List<favoritesResponse> getFavoritesByUser(String email) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return user.getFavorites().stream()
                .map(cat -> new favoritesResponse(cat.getCatId()))
                .collect(Collectors.toList());
    }
    public void removeFavorite(String email, String catId) {
        favoritesCats favorite = favoritesRepo.findByUserEmailAndCatId(email, catId)
                .orElseThrow(() -> new RuntimeException("Favorite not found"));
                     favoritesRepo.delete(favorite);
    }

}
