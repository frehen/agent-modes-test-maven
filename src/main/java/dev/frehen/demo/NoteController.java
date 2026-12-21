package dev.frehen.demo;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

	private final NoteRepository notes;

	public NoteController(NoteRepository notes) {
		this.notes = notes;
	}

	@GetMapping
	public List<Note> list() {
		return notes.findAllByOrderByIdAsc();
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Note create(@RequestBody NewNote note) {
		return notes.save(new Note(note.text()));
	}

	public record NewNote(String text) {
	}

}
