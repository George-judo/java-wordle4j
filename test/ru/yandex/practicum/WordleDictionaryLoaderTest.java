package ru.yandex.practicum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("проверка загрузки и сортировки слов из текстовго файла")
public class WordleDictionaryLoaderTest {

    @TempDir
    Path tempDir;

    @Test
    public void testLoadFile() throws IOException {
        Path dictPath = tempDir.resolve("test_dict.txt");
        Files.write(dictPath, List.of("герой", "ёжики", "аааааа", "abcde"));

        WordleDictionaryLoader loader = new WordleDictionaryLoader();
        WordleDictionary dict = loader.loadFile(dictPath.toString());

        System.out.println("Загруженные слова: " + dict.getWords());
        System.out.println("Размер: " + dict.getWords().size());

        assertEquals(2, dict.getWords().size());
        assertTrue(dict.contains("герой"));
        assertTrue(dict.contains("ежики"));
        assertFalse(dict.contains("abcde"));

    }
}