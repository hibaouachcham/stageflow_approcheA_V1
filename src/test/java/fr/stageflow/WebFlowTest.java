package fr.stageflow;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest @AutoConfigureMockMvc class WebFlowTest {
 @Autowired MockMvc mvc;
 @Test void loginAndRoleHomePagesRender() throws Exception {mvc.perform(get("/login")).andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString("Se connecter")));mvc.perform(get("/offres").with(user("lea").roles("ETUDIANT"))).andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString("Offres de stage")));mvc.perform(get("/responsable").with(user("resp-info").roles("RESPONSABLE"))).andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString("Tableau de bord")));}
 @Test void roleAuthorizationEnforcedByBusinessLayer() throws Exception {mvc.perform(get("/tuteur").with(user("lea").roles("ETUDIANT"))).andExpect(status().isForbidden());}
 @Test void authenticationRequired() throws Exception {mvc.perform(get("/responsable")).andExpect(status().isUnauthorized());}
}
