package ru.yandex.practicum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Сравнение слов")
public class WordleDictionaryTest {

    @Test
    public void testNormalizeWord() {
        assertEquals("елка", WordleDictionary.normalizeWord("ЁЛКА"));
        assertEquals("елка", WordleDictionary.normalizeWord(" Елка "));
    }

    @Test
    public void testCompare() {
        WordleDictionary dict = new WordleDictionary(List.of("герой"));

        assertEquals("+++++", dict.compare("герой", "герой"));

        assertEquals("+^-^-", dict.compare("герой", "гонец"));

        assertEquals("^^---", dict.compare("герой", "огонь"));

        assertEquals("+--+-", dict.compare("герой", "гоголь"));
    }
}