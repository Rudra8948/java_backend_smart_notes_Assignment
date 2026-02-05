package repository;


import entity.Note;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NoteRepository extends CrudRepository<Note, Integer> {
    //find note by excat title
    Optional<Note> findByName(String name);

    //search notes by keyword (case-insensitive)
    List<Note> findByTitleContainingIgnoreCase(String Keyword);


    //search in content also
    List<Note> findByContainingIgnoreCase(String keyword);

    // chek duplicate title
    boolean existsByName(String title);
}
