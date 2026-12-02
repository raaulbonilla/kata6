# Kata 6 - Ingeniería del Software 2

## Proyecto

Continuación de la Kata 4. El programa reutiliza el resumen de personas y añade persistencia con SQLite. Los datos pueden cargarse desde una base de datos o desde una lista en memoria.

`PersonLoader` es el puerto común de carga. `SqlitePersonLoader` abre la base en modo de solo lectura, ejecuta la consulta y convierte cada fila en un `Person`. `MemoryPersonLoader` devuelve los mismos datos desde una lista. `Main` elige el cargador y llama a `PersonSummary`, que calcula el total de personas, mayores y menores de edad.

- Oracle OpenJDK 27.0.1.1
- IntelliJ IDEA 2026.3
- Maven 3.9.16
- SQLite JDBC 3.54.1.0

Desde la raíz del proyecto, compila con `mvn compile` y genera la base a partir de [`people.sql`](people.sql):

```bash
sqlite3 people.db < people.sql
```

Abre el `pom.xml` en IntelliJ IDEA y ejecuta `software.ulpgc.katas.Main` con la raíz del proyecto como directorio de trabajo. Añade `--enable-native-access=ALL-UNNAMED` en **VM options**. Deja **Program arguments** vacío para usar SQLite o escribe `--memory` para cargar los datos en memoria.

## Vídeo

[Ver vídeo de la Kata 6 en YouTube](https://youtu.be/glYAr6QSNEI)

## Práctica y verificación

Se realizaron cinco intentos con el mismo objetivo: leer datos desde SQLite mediante un adaptador y reutilizar el resumen de la Kata 4. El vídeo corresponde al quinto intento.

En un clon limpio se comprobó que ambos modos devuelven el mismo resultado: **3 personas, 2 mayores y 1 menor**. Después se renombró temporalmente la base con `mv people.db people.db.bak` y se volvió a ejecutar el modo SQLite. El programa mostró `SQLITE_CANTOPEN` y terminó con código `1`. Al restaurar el archivo con `mv people.db.bak people.db`, se recuperó el resumen esperado.

## Git

Los intentos se conservan en las ramas `intento-1` a `intento-5`. La versión final está publicada en `main` y coincide con `intento-5`.

`intento-5 → main → push`
