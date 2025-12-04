package ma.formations.rest.tprest.integration;

import ma.formations.rest.tprest.domaine.ArticleDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ArticleControllerIT {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private String baseUrl() {
        return "http://localhost:" + port + "/api/articles";
    }

    @Test
    void testGetAll_shouldReturn4Articles() {
        // WHEN
        ResponseEntity<ArticleDTO[]> response =
                restTemplate.getForEntity(baseUrl() + "/all", ArticleDTO[].class);

        // THEN
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        ArticleDTO[] articles = response.getBody();
        assertThat(articles).isNotNull();
        assertThat(articles.length).isEqualTo(4);
        assertThat(articles[0].getId()).isEqualTo(1L);
    }

    @Test
    void testGetById_shouldReturnArticle() {
        // WHEN
        ResponseEntity<ArticleDTO> response =
                restTemplate.getForEntity(baseUrl() + "/id/1", ArticleDTO.class);

        // THEN
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        ArticleDTO article = response.getBody();
        assertThat(article).isNotNull();
        assertThat(article.getId()).isEqualTo(1L);
        assertThat(article.getDescription()).isEqualTo("PC PORTABLE HP I7");
    }
}
