package com.Sohaibbadaha.Login.favoritesCats;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/favoritesCats")
@CrossOrigin(origins = "http://localhost:4200/favoritesCats")
public class favoritesController {

    private final favoritesService favoritesService;

    public favoritesController( favoritesService favoritesService) {
        this.favoritesService = favoritesService;
    }

    @GetMapping("/test")
    public String Test(){
        return "hi from sohaib";
    }

    @PostMapping("/save")
    public favoritesResponse saveFavorite(@RequestBody favoritesRequest requestDTO) {
        return favoritesService.saveCat(requestDTO);
    }

    @GetMapping("/get_favorites/{email}")
    public List<favoritesResponse> getFavoritesByUser(@PathVariable String email) {
        return favoritesService.getFavoritesByUser(email);
    }
    @DeleteMapping("/remove/{email}/{catid}")
    public void removeFavorite(@PathVariable String email, @PathVariable String catid) {
        favoritesService.removeFavorite(email, catid);
    }
}
