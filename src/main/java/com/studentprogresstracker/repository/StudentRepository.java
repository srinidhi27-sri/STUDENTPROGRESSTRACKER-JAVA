package com.studentprogresstracker.repository;

import com.studentprogresstracker.model.Student;
import java.io.IOException;
import java.util.List;

public interface StudentRepository {
    List<Student> load() throws IOException;
    void save(List<Student> students) throws IOException;
}
