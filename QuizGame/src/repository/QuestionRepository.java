package repository;

import model.Category;
import model.Question;

import java.util.List;

// Kontrakt för den som hämtar frågor. Själva filen läses i en annan klass.
public interface QuestionRepository {

    // Hämtar alla frågor, oavsett kategori.
    List<Question> getAll();

    // Hämtar bara frågor som tillhör en vald kategori.
    List<Question> getByCategory(Category category);
}
