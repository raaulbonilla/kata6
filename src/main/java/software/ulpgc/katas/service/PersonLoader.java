package software.ulpgc.katas.service;

import software.ulpgc.katas.Person;

import java.io.IOException;
import java.util.List;

public interface PersonLoader {
    List<Person> loadAll() throws IOException;
}
