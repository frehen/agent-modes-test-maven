package dev.frehen.demo;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TestcontainersConfiguration.class)
class NoteRepositoryTests {

	@Autowired
	private NoteRepository notes;

	@Test
	void readsTheMigratedNoteAndSavesANewOne() {
		notes.save(new Note("Second"));

		assertThat(notes.findAllByOrderByIdAsc()).extracting(Note::getText)
			.containsExactly("Hello from Flyway", "Second");
	}

}
