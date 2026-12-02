package repository;

import model.Category;
import model.Question;

import java.util.List;

public interface QuestionRepository {

    List<Question> getAll();

    List<Question> getByCategory(Category category);
}