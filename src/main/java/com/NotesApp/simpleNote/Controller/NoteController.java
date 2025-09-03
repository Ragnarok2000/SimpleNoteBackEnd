package com.NotesApp.simpleNote.Controller;


import java.util.List;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.NotesApp.simpleNote.DTO.NoteDTO;

import com.NotesApp.simpleNote.Service.NoteService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/notes")
public class NoteController {
	
	
	
	private final NoteService noteService;
	
	@PostMapping("/addNote")
	public ResponseEntity<NoteDTO> createNote( @RequestBody NoteDTO noteDTO) {
		
	NoteDTO createdNote = noteService.createNote(noteDTO);
	return ResponseEntity.status(HttpStatus.CREATED).body(createdNote);

	}
	
	@GetMapping("/getAllNotes")
	public ResponseEntity<List<NoteDTO>> getAllNotes(){
		List<NoteDTO> getAllNote = noteService.getAllNotes();
		return ResponseEntity.status(HttpStatus.OK).body(getAllNote);
	}
	
	@GetMapping("/getNote/{id}")
	public ResponseEntity<NoteDTO> getNoteById(@PathVariable Long id) {
		NoteDTO getNote = noteService.getNoteById(id);
		return ResponseEntity.status(HttpStatus.OK).body(getNote);
	}
	
	@GetMapping("/getByUrl")
	public ResponseEntity<NoteDTO> getNotesByShareUrl(@RequestParam String url) {
		NoteDTO getNoteUrl = noteService.getNotesByShareUrl(url);
		return ResponseEntity.status(HttpStatus.OK).body(getNoteUrl);
	}
	
	@PutMapping("/updateNote/{id}")
	 public ResponseEntity<NoteDTO> updateNote(@PathVariable Long id,@RequestBody NoteDTO noteDTO) {
		 NoteDTO updateNote = noteService.updateNote(id, noteDTO);
		 return ResponseEntity.status(HttpStatus.OK).body(updateNote);
	 }
	 
	 @DeleteMapping("/removeNote/{id}")
	 public ResponseEntity<String> deleteNoteById(@PathVariable("id") Long id) {
		    noteService.deleteNoteById(id);
		    return ResponseEntity.ok("Note deleted successfully");
		}

}
