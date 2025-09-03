package com.NotesApp.simpleNote.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.NotesApp.simpleNote.DTO.NoteDTO;
import com.NotesApp.simpleNote.Modal.Note;
import com.NotesApp.simpleNote.Repository.NoteRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class NoteService implements INote {
	
	
	private final NoteRepository noteRepository;
	

	@Override
	public NoteDTO createNote(NoteDTO noteDTO) {
		
		 Optional<Note> existingNote = noteRepository.findByShareUrl(noteDTO.getShareUrl());
		    if (existingNote.isPresent()) {
		        throw new RuntimeException("Note with this shareUrl already exists");
		    }
		
		Note createNote = new Note();

		createNote.setContent(noteDTO.getContent());
		createNote.setTitle(noteDTO.getTitle());
		createNote.setShareUrl(noteDTO.getShareUrl());
		createNote.setCreatedAt(LocalDateTime.now());
		createNote.setUpdatedAt(LocalDateTime.now());
		
		Note savedNote = noteRepository.save(createNote);
		
		
		NoteDTO resultDTO = new NoteDTO();
	    resultDTO.setId(savedNote.getId());
	    resultDTO.setTitle(savedNote.getTitle());
	    resultDTO.setContent(savedNote.getContent());
	    resultDTO.setShareUrl(savedNote.getShareUrl());

		
		return resultDTO;
	}

	@Override
	public NoteDTO getNoteById(Long Id) {
		
		Optional<Note> existingNote = noteRepository.findById(Id);

	    if (existingNote.isEmpty()) {
	        throw new RuntimeException("Note not found");
	    }

	    Note note = existingNote.get();
	    NoteDTO dto = new NoteDTO();
	    dto.setId(note.getId());
	    dto.setTitle(note.getTitle());
	    dto.setContent(note.getContent());
	    dto.setShareUrl(note.getShareUrl());
	    
	    return dto;

	}

	@Override
	public List<NoteDTO> getAllNotes() {
		
		List<Note> notes = noteRepository.findAll();
		
		List<NoteDTO> dtolist = new ArrayList<>();
		
		for (Note note : notes) {
	        NoteDTO dto = new NoteDTO();
	        dto.setId(note.getId());
	        dto.setTitle(note.getTitle());
	        dto.setContent(note.getContent());
	        dto.setShareUrl(note.getShareUrl());
	        dtolist.add(dto);
	    }
		return dtolist;
	}

	@Override
	public NoteDTO getNotesByShareUrl(String url) {
		
		Optional<Note> existingNote = noteRepository.findByShareUrl(url);

	    if (existingNote.isEmpty()) {
	        throw new RuntimeException("Note not found");
	    }
	    
	    Note note = existingNote.get();
	    NoteDTO dto = new NoteDTO();
	    
	    dto.setId(note.getId());
	    dto.setContent(note.getContent());
	    dto.setTitle(note.getTitle());
	    dto.setShareUrl(note.getShareUrl());
	    dto.setCreatedAt(note.getCreatedAt());
	    dto.setUpdatedAt(note.getUpdatedAt());
	    
		
		
		return dto;
	}

	@Override
	public NoteDTO updateNote(Long id, NoteDTO noteDTO) {
		
		Optional<Note> existingNote = noteRepository.findById(id);

	    if (existingNote.isEmpty()) {
	        throw new RuntimeException("Note not found");
	    }
	    
	    Note note =  existingNote.get();
	    note.setContent(noteDTO.getContent());
	    note.setId(note.getId());
	    note.setTitle(noteDTO.getTitle());
	    note.setShareUrl(noteDTO.getShareUrl());
//	    note.setCreatedAt(noteDTO.getCreatedAt());
	    note.setUpdatedAt(LocalDateTime.now());
	    
       Note updatedNote =  noteRepository.save(note);
        
        NoteDTO updateDto = new NoteDTO();
        updateDto.setId(updatedNote.getId());
        updateDto.setContent(updatedNote.getContent());
        updateDto.setTitle(updatedNote.getTitle());
        updateDto.setShareUrl(updatedNote.getShareUrl());
        updateDto.setCreatedAt(updatedNote.getCreatedAt());
        updateDto.setUpdatedAt(updatedNote.getUpdatedAt());
		
		
		return updateDto;
	}

	@Override
	public void deleteNoteById(Long id) {
      
		Optional<Note> existingNote = noteRepository.findById(id);

	    if (existingNote.isEmpty()) {
	        throw new RuntimeException("Note not found with id "+ id);
	    }
	    
	    noteRepository.deleteById(id);
		
		
	}

}
