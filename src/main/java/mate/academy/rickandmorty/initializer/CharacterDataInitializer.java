package mate.academy.rickandmorty.initializer;

import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import mate.academy.rickandmorty.client.RickAndMortyCharacterClient;
import mate.academy.rickandmorty.dto.external.RickAndMortyResponseDto;
import mate.academy.rickandmorty.mapper.CharacterMapper;
import mate.academy.rickandmorty.model.Character;
import mate.academy.rickandmorty.repository.CharacterRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CharacterDataInitializer implements ApplicationRunner {
    private static final String URL = "https://rickandmortyapi.com/api/character";
    private final RickAndMortyCharacterClient characterClient;
    private final CharacterRepository characterRepository;
    private final CharacterMapper characterMapper;

    @Override
    public void run(ApplicationArguments args) {
        String nextUrl = URL;
        List<Character> characterList = new ArrayList<>();

        while (nextUrl != null) {
            RickAndMortyResponseDto responseDto = characterClient.getCharacters(nextUrl);
            characterList.addAll(responseDto.results().stream()
                    .map(characterMapper::toModel)
                    .toList());
            nextUrl = responseDto.info().next();
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Fetching interrupted", e);
            }
        }
        characterRepository.saveAll(characterList);
    }
}
