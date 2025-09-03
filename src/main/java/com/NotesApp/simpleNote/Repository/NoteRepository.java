package com.NotesApp.simpleNote.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.NotesApp.simpleNote.Modal.Note;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {

	Optional<Note> findByShareUrl(String shareUrl);

}
