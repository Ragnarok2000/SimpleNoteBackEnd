package com.NotesApp.simpleNote.Service;

import java.util.List;

import com.NotesApp.simpleNote.DTO.NoteDTO;

public interface INote {
	
	public NoteDTO createNote(NoteDTO noteDTO);
	
	public NoteDTO getNoteById(Long Id);
	
	public List<NoteDTO> getAllNotes();
	
	public NoteDTO getNotesByShareUrl(String url);
	
	 public NoteDTO updateNote(Long id, NoteDTO noteDTO);
	 
	 public void deleteNoteById(Long id);
	

}
