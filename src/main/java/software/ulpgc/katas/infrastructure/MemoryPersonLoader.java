package software.ulpgc.katas.infrastructure;

import software.ulpgc.katas.Person;
import software.ulpgc.katas.service.PersonLoader;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class MemoryPersonLoader implements PersonLoader {
    @Override
    public List<Person> loadAll() throws IOException {
        return  List.of(
                new Person("Ana", LocalDate.of(1985, 3, 10)),
                new Person("Luis", LocalDate.of(1996, 6, 15)),
                new Person("Eva", LocalDate.of(2016, 9, 20)));
    }
}
