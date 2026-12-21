package dev.frehen.demo;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(NoteController.class)
class NoteControllerTests {

	@Autowired
	private MockMvc mvc;

	@MockitoBean
	private NoteRepository notes;

	@Test
	void listsNotes() throws Exception {
		given(notes.findAllByOrderByIdAsc()).willReturn(List.of(new Note("Hello")));

		mvc.perform(get("/api/notes"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$[0].text").value("Hello"));
	}

	@Test
	void createsANote() throws Exception {
		given(notes.save(any(Note.class))).willAnswer((invocation) -> invocation.getArgument(0));

		mvc.perform(post("/api/notes").contentType(MediaType.APPLICATION_JSON).content("{\"text\":\"New\"}"))
			.andExpect(status().isCreated())
			.andExpect(jsonPath("$.text").value("New"));
	}

}
