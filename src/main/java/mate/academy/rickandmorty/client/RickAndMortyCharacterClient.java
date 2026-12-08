package mate.academy.rickandmorty.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import lombok.RequiredArgsConstructor;
import mate.academy.rickandmorty.dto.external.RickAndMortyResponseDto;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RickAndMortyCharacterClient {
    private final ObjectMapper objectMapper;

    public RickAndMortyResponseDto getCharacters(String url) {
        HttpClient httpClient = HttpClient.newHttpClient();
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(url))
                .build();
        try {
            HttpResponse<String> response = httpClient.send(
                    httpRequest, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new RuntimeException(
                        "API returned status: "
                                + response.statusCode()
                                + ", body: " + response.body()
                );
            }

            return objectMapper.readValue(
                    response.body(),
                    RickAndMortyResponseDto.class
            );
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Can't get characters from: " + url, e);
        }
    }
}
