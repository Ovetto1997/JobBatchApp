DROP TABLE IF EXISTS books;

CREATE TABLE books (
                       isbn             VARCHAR(13)  NOT NULL PRIMARY KEY,
                       title            VARCHAR(255) NOT NULL,
                       author           VARCHAR(255) NOT NULL,
                       price            DECIMAL(8,2) NOT NULL,
                       publication_year INT
);