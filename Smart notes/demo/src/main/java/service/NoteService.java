package service;


import entity.Note;
import exception.CustomException;
import org.springframework.stereotype.Service;
import repository.NoteRepository;

import java.util.List;

@Service
public class NoteService {
    // repository field decalre krna jaruri hai
    private final NoteRepository noteRepository;


    //constructor injection
    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    // create note
    public Note createNote(Note request){
        if(request.getTitle() == null || request.getTitle().isEmpty()){
            throw new CustomException("Title cannot be empty");
        }
        Note note = new Note();
        note.setTitle(request.getTitle());
        note.setContent(request.getContent());

        return noteRepository.save(note);
    }
     //   get all notes
    public List<Note> getAllNotes(){
        return (List<Note>) noteRepository.findAll();
    }

    // Delet note
    public void deleteNote(String id){
        noteRepository.deleteById(Integer.valueOf(id));
    }

}
