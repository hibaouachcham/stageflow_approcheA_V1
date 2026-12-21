package fr.stageflow;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment=SpringBootTest.WebEnvironment.RANDOM_PORT)
class EndToEndTest {
    @Autowired TestRestTemplate http;

    @Test void realHttpSessionAuthenticatesStudentAndRendersPublishedOffer() {
        ResponseEntity<String> page=http.withBasicAuth("lea","Stage2026!").getForEntity("/offres",String.class);
        assertThat(page.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(page.getBody()).contains("Offres de stage", "application web", "Lettre de motivation");
    }

    @Test void realHttpSessionRejectsOtherRoleFromTutorArea() {
        ResponseEntity<String> page=http.withBasicAuth("lea","Stage2026!").getForEntity("/tuteur",String.class);
        assertThat(page.getStatusCode()).isEqualTo(HttpStatus.FORBIDDEN);
    }
}
