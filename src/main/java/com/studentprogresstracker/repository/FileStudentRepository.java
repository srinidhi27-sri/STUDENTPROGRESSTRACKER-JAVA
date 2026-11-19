package com.studentprogresstracker.repository;

import com.studentprogresstracker.model.Student;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileStudentRepository implements StudentRepository {
    private final Path file;
    public FileStudentRepository(Path file){this.file=file;}
    @SuppressWarnings("unchecked") public List<Student> load() throws IOException {
        if(!Files.exists(file)) return new ArrayList<>();
        try(ObjectInputStream in=new ObjectInputStream(Files.newInputStream(file))) {
            Object data=in.readObject(); if(data instanceof List<?>) return new ArrayList<>((List<Student>)data);
            throw new IOException("Student data has an unsupported format.");
        } catch(ClassNotFoundException|ClassCastException e){throw new IOException("Could not read student data.",e);}
    }
    public void save(List<Student> students) throws IOException {
        Path parent=file.toAbsolutePath().getParent(); Files.createDirectories(parent);
        Path temp=Files.createTempFile(parent,"students-",".tmp");
        try {
            try(ObjectOutputStream out=new ObjectOutputStream(Files.newOutputStream(temp))){out.writeObject(new ArrayList<>(students));out.flush();}
            try { Files.move(temp,file,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE); }
            catch(AtomicMoveNotSupportedException e){Files.move(temp,file,StandardCopyOption.REPLACE_EXISTING);}
        } finally { Files.deleteIfExists(temp); }
    }
}
