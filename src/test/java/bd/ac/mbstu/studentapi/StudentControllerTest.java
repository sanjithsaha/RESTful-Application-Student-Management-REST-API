package bd.ac.mbstu.studentapi;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class StudentControllerTest {

    @Autowired
    private MockMvc mvc;

    private String json(int id, String email) {
        return """
                {"id":%d,"name":"Test","email":"%s","department":"ICT","semester":"3rd"}
                """.formatted(id, email);
    }

    private ResultActions add(int id, String email) throws Exception {
        return mvc.perform(post("/api/students").contentType(MediaType.APPLICATION_JSON).content(json(id, email)));
    }

    @Test
    void fullCrudFlow() throws Exception {
        add(1, "a@x.com").andExpect(status().isCreated());
        mvc.perform(get("/api/students")).andExpect(jsonPath("$.length()").value(1));
        mvc.perform(get("/api/students/1")).andExpect(jsonPath("$.email").value("a@x.com"));
        mvc.perform(put("/api/students/1").contentType(MediaType.APPLICATION_JSON).content(json(1, "b@x.com")))
                .andExpect(status().isOk()).andExpect(jsonPath("$.email").value("b@x.com"));
        mvc.perform(delete("/api/students/1")).andExpect(status().isOk());
        mvc.perform(get("/api/students/1")).andExpect(status().isNotFound());
    }

    @Test
    void rejectsDuplicates() throws Exception {
        add(1, "a@x.com").andExpect(status().isCreated());
        add(1, "b@x.com").andExpect(status().isConflict());
        add(2, "A@x.com").andExpect(status().isConflict());
    }

    @Test
    void rejectsBadInput() throws Exception {
        add(1, "not-an-email").andExpect(status().isBadRequest()).andExpect(jsonPath("$.fields.email").exists());
        mvc.perform(post("/api/students").contentType(MediaType.APPLICATION_JSON).content("{bad"))
                .andExpect(status().isBadRequest());
        mvc.perform(get("/api/students/abc")).andExpect(status().isBadRequest());
    }
}
