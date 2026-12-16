package com.luca.jobbatchapp;

import java.math.BigDecimal;

public record Book(String isbn, String title, String author, BigDecimal price, int publicationYear) {
}
