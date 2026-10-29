package org.example.Pokemon_Tamagotchi.Pokemon;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PokemonController {

    Pokemon pokemon;

    @RequestMapping("/")
    String home() {
        return "Hello World!";
    }
}
