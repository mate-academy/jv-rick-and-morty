package mate.academy.rickandmorty.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import mate.academy.rickandmorty.dto.internal.CharacterDto;
import mate.academy.rickandmorty.service.CharacterService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Character management", description = "Endpoints for management characters")
@RestController
@RequestMapping("characters")
@RequiredArgsConstructor
public class CharacterController {
    private final CharacterService characterService;

    @GetMapping("/random")
    @Operation(summary = "Get randomly one character",
            description = "The request randomly generates a wiki about "
                    + "one character in the universe the animated series Rick & Morty")
    public CharacterDto getOneRandomly() {
        return characterService.getOneRandomly();
    }

    @GetMapping("/search")
    @Operation(summary = "Search characters that contains name",
            description = "The request takes a string as an argument,"
                    + " and returns a list of all characters whose "
                    + "name contains the search string.")
    public List<CharacterDto> findByNameContaining(@RequestParam String name) {
        return characterService.findByNameContaining(name);
    }

}
