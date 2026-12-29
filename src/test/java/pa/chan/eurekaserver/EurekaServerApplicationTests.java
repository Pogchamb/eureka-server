package pa.chan.eurekaserver;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClient;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class EurekaServerApplicationTests {

    @LocalServerPort
    private int port;

    @Test
    void shouldStartEurekaServerAndExposeEndpoints() {
        RestClient client = RestClient.create("http://localhost:" + port);

        ResponseEntity<String> health = client.get()
                .uri("/actuator/health")
                .retrieve()
                .toEntity(String.class);

        assertThat(health.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(health.getBody()).contains("UP");

        ResponseEntity<String> apps = client.get()
                .uri("/eureka/apps")
                .retrieve()
                .toEntity(String.class);

        assertThat(apps.getStatusCode().is2xxSuccessful()).isTrue();
    }

}
