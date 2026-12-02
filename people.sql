CREATE TABLE IF NOT EXISTS people (
    id INTEGER PRIMARY KEY,
    name TEXT NOT NULL,
    birthday TEXT NOT NULL
);

INSERT OR REPLACE INTO people VALUES
    (1, 'Ana',  '1985-03-10'),
    (2, 'Luis', '1996-06-15'),
    (3, 'Eva',  '2016-09-20');