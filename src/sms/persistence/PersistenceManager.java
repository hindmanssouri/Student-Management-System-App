package sms.persistence;

import sms.model.StudentRepository;

import java.io.*;  // for File, FileInputStream

/**
 * Handles saving and loading the StudentRepository
 * using Java's built-in object serialization.
 */
public class PersistenceManager {

    /**
     * Save the repository to a given file.
     */
    public static void save(StudentRepository repo, File file) throws IOException {
        // FileOutputStream: writes bytes to the file
        // ObjectOutputStream: writes whole Java objects
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(file))) {

            // writeObject will serialize the whole repository (and all students/subjects)
            oos.writeObject(repo);
        }
    }

    /**
     * Load a repository from a given file.
     */
    public static StudentRepository load(File file)
            throws IOException, ClassNotFoundException {

        // FileInputStream: reads bytes from the file
        // ObjectInputStream: turns those bytes back into Java objects
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(file))) {

            // we cast the saved StudentRepository back
            return (StudentRepository) ois.readObject();
        }
    }
}
