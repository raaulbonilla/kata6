package software.ulpgc.katas.infrastructure;

import software.ulpgc.katas.Person;
import software.ulpgc.katas.service.PersonLoader;

import java.io.IOException;
import java.nio.file.Path;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class SqlitePersonLoader implements PersonLoader {
    private final Path database;

    public SqlitePersonLoader(Path database) {
        this.database = database;
    }

    @Override
    public List<Person> loadAll() throws IOException {
        var people = new ArrayList<Person>();
        String url = "jdbc:sqlite:" + database.toUri() + "?mode=ro";
        String sql = "SELECT name, birthday FROM people ORDER BY id";

        try (var connection = DriverManager.getConnection(url);
             var query = connection.createStatement();
             var rows = query.executeQuery(sql)) {
            while (rows.next()) {
                people.add(new Person(rows.getString("name"),
                        LocalDate.parse(rows.getString("birthday"))));
            }
        } catch (SQLException | DateTimeParseException e) {
            throw new IOException("Error al leer " + database
                    + ": " + e.getMessage(), e);
        }
        return people;
    }
}
