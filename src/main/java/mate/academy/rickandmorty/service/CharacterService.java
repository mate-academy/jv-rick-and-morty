package mate.academy.rickandmorty.service;

import java.util.List;
import mate.academy.rickandmorty.dto.internal.CharacterDto;

public interface CharacterService {
    CharacterDto getOneRandomly();

    List<CharacterDto> findByNameContaining(String name);
}
