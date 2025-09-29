package informatik.campus.eventmanagement.rest;

import informatik.campus.eventmanagement.db.adresse.Adresse;
import informatik.campus.eventmanagement.db.adresse.AdresseRepository;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@TestPropertySource("classpath:application-test.properties")
@AutoConfigureMockMvc
class AdresseControllerTest {
    public static final String TEST_STRASSE = "teststrasse";
    public static final String TEST_HAUSNUMMER = "11";
    public static final String TEST_PLZ = "12345";
    public static final String TEST_ORT = "testort";

    public static Adresse getTestAdresse() {
        return new Adresse(
                TEST_STRASSE,
                TEST_HAUSNUMMER,
                TEST_PLZ,
                TEST_ORT
        );
    }

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AdresseRepository adresseRepository;

    @Test
    void create() throws Exception {
        JSONObject json = new JSONObject();
        json.put("strasse", TEST_STRASSE);
        json.put("hausnummer", TEST_HAUSNUMMER);
        json.put("plz", TEST_PLZ);
        json.put("ort", TEST_ORT);

        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.post("/adressen")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json.toString()))
                .andReturn();
        int status = mvcResult.getResponse().getStatus();
        assertEquals(200, status);
    }

    @Test
    void findById() throws Exception {
        Mockito.when(adresseRepository.findAdresseById(1L)).thenReturn(getTestAdresse());

        mockMvc
                .perform(MockMvcRequestBuilders.get("/adressen/1").accept(MediaType.APPLICATION_JSON))
                .andExpectAll(
                        status().isOk(),
                        jsonPath("strasse").value(TEST_STRASSE),
                        jsonPath("hausnummer").value(TEST_HAUSNUMMER),
                        jsonPath("plz").value(TEST_PLZ),
                        jsonPath("ort").value(TEST_ORT)
                );
    }

    @Test
    void update() throws Exception {
        Mockito.when(adresseRepository.findAdresseById(1L)).thenReturn(getTestAdresse());

        JSONObject json = new JSONObject();
        json.put("hausnummer", "22");
        json.put("plz", "2");
        json.put("ort", "testort2");
        json.put("strasse", "teststrasse2");
        mockMvc.perform(MockMvcRequestBuilders.put("/adressen/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json.toString()))
                .andExpect(status().isOk());

        Mockito.verify(adresseRepository, times(1)).save(Mockito.any(Adresse.class));
    }

    @Test
    void deleteById() throws Exception {
        Mockito.when(adresseRepository.findAdresseById(1L)).thenReturn(getTestAdresse());

        mockMvc.perform(MockMvcRequestBuilders.delete("/adressen/1")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());

        Mockito.verify(adresseRepository, times(1)).delete(Mockito.any(Adresse.class));
    }
}
