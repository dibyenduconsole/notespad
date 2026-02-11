package com.dot.notespad.controller;

import com.dot.notespad.entity.Note;
import com.dot.notespad.service.NoteService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin
public class NoteController {

    private final NoteService service;

    public NoteController(NoteService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public Note create(@RequestBody Note note) {
        return service.create(note);
    }

    @GetMapping("/getAllNotes")
    public List<Note> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Note get(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Note update(@PathVariable Long id,
                       @RequestBody Note note) {
        return service.update(id, note);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}