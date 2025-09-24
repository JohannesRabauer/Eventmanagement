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
@TestPropertySource("classpath:application-test.properties")
@AutoConfigureMockMvc
class AdresseControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void create() throws Exception {
        JSONObject json = new JSONObject();
        json.put("strasse", "teststrasse");
        json.put("hausnummer", "11");
        json.put("plz", "12345");
        json.put("ort", "testort");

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

        assertEquals(json.get("strasse"),"teststrasse2");
        assertEquals(json.get("hausnummer"),"22");
        assertEquals(json.get("plz"),"2");
        assertEquals(json.get("ort"),"testort2");
    }
    @Test
    void update() throws Exception {
        JSONObject json = new JSONObject();
        json.put("hausnummer", "22");
        json.put("plz", "2");
        json.put("ort", "testort2");
        json.put("strasse", "teststrasse2");
        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.put("/adressen/1")
                        .contentType("application/json")
                        .content(json.toString()))
                .andReturn();
        int status = mvcResult.getResponse().getStatus();
        assertEquals(200, status);
    }
    @Test
    void deleteById() throws Exception {
                MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.delete("/adressen/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                        .andReturn();
        int status = mvcResult.getResponse().getStatus();
        assertEquals(200, status);
        mvcResult = mockMvc.perform(MockMvcRequestBuilders.get("/adressen/1").accept(MediaType.APPLICATION_JSON)).andReturn();
        status = mvcResult.getResponse().getStatus();
        assertEquals(200, status);
        assertEquals("", mvcResult.getResponse().getContentAsString());
    }
}
