package informatik.campus.eventmanagement.rest;

import org.json.JSONObject;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
@AutoConfigureMockMvc
//@TestPropertySource(locations="classpath:application-test.properties")
class AdresseControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void create() throws Exception {
        JSONObject json = new JSONObject();
        json.put("strasse", "teststrasse2");
        json.put("hausnummer", "112");
        json.put("plz", "123452");
        json.put("ort", "testort2");

        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.post("/adressen")
                .contentType("application/json")
                .content(json.toString()))
                .andReturn();
        int status = mvcResult.getResponse().getStatus();
        assertEquals(200, status);
    }

    @Test
    void findById() throws Exception {
        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.get("/adressen/1").accept(MediaType.APPLICATION_JSON)).andReturn();
        int status = mvcResult.getResponse().getStatus();
        assertEquals(200, status);
        JSONObject json = new JSONObject(mvcResult.getResponse().getContentAsString());

        assertTrue(json.get("strasse").equals("teststrasse"));
        assertTrue(json.get("hausnummer").equals("11"));
        assertTrue(json.get("plz").equals("12345"));
        assertTrue(json.get("ort").equals("testort"));
    }
    @Test
    void deleteById() throws Exception {
                MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.delete("/adressen/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                        .andReturn();
        int status = mvcResult.getResponse().getStatus();
        assertEquals(200, status);
    }
}
