package dev.frehen.demo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@WebMvcTest(NoteController.class)
class NoteControllerTests {

	@Autowired
	private MockMvcTester mvc;

	@MockitoBean
	private NoteRepository notes;

	@Test
	void listsNotes() {
		given(notes.findAllByOrderByIdAsc()).willReturn(List.of(new Note("Hello")));

		assertThat(mvc.get().uri("/api/notes")).hasStatusOk()
			.bodyJson()
			.extractingPath("$[0].text")
			.isEqualTo("Hello");
	}

	@Test
	void createsANote() {
		given(notes.save(any(Note.class))).willAnswer((invocation) -> invocation.getArgument(0));

		assertThat(mvc.post().uri("/api/notes").contentType(MediaType.APPLICATION_JSON).content("{\"text\":\"New\"}"))
			.hasStatus(HttpStatus.CREATED)
			.bodyJson()
			.extractingPath("$.text")
			.isEqualTo("New");
	}

}
