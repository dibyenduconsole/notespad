package com.dot.notespad.service;

import com.dot.notespad.entity.Note;
import com.dot.notespad.exception.ResourceNotFoundException;
import com.dot.notespad.repository.NoteRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    private final NoteRepository repo;

    public NoteService(NoteRepository repo) {
        this.repo = repo;
    }

    public Note create(Note note) {
        return repo.save(note);
    }

    public List<Note> getAll() {
        return repo.findAll();
    }

    public Note getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Note not found"));
    }

    public Note update(Long id, Note updated) {
        Note note = getById(id);

        note.setTitle(updated.getTitle());
        note.setContent(updated.getContent());

        return repo.save(note);
    }

    public void delete(Long id) {
        repo.delete(getById(id));
    }
}