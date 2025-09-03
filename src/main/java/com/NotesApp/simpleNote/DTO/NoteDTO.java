package com.NotesApp.simpleNote.DTO;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@NoArgsConstructor
public class NoteDTO {
	
	private Long id;
    private String title;
    private String content;
    private String shareUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


}
