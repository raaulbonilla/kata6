package software.ulpgc.katas;

import software.ulpgc.katas.infrastructure.MemoryPersonLoader;
import software.ulpgc.katas.infrastructure.SqlitePersonLoader;
import software.ulpgc.katas.service.PersonLoader;
import software.ulpgc.katas.service.PersonSummary;

import java.io.IOException;
import java.nio.file.Path;

public class Main {
    static void main(String[] args) {
        PersonLoader loader = args.length > 0 && args[0].equals("--memory")
                ? new MemoryPersonLoader()
                : new SqlitePersonLoader(Path.of("people.db"));

        try {
            printSummary(loader);
        } catch (IOException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }

    private static void printSummary(PersonLoader loader) throws IOException {
        System.out.println(new PersonSummary().summarize(loader.loadAll()));
    }
}
