package controller;


import entity.Note;
import org.springframework.web.bind.annotation.*;
import repository.NoteRepository;

import java.util.List;

@RestController
@RequestMapping("/notes")
public class NoteController {

    private final NoteRepository noteRepository;

    public NoteController(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }
    // create note
    @PostMapping
    public Note createNote(@RequestBody Note note){
        return noteRepository.save(note);
    }

    // Get All Notes
    @GetMapping
    public List<Note> getAllNotes(){
        return (List<Note>) noteRepository.findAll();
    }
    //Delet Note
    @DeleteMapping("/{id}")
    public String deleteNote(@PathVariable String id){
        noteRepository.deleteById(Integer.valueOf(id));
        return "Note deleted Successfully";
    }
    //UPDATE NOTE
    @PutMapping("/{id}")
    public Note updateNote(@PathVariable String id, @RequestBody Note note){
        note.getId(id);
        return noteRepository.save(note);
    }
}
