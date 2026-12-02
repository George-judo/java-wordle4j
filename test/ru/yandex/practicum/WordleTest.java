package ru.yandex.practicum;

import exceptions.HintOverException;
import exceptions.WordNotFoundInDictionaryException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.PrintWriter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class WordleTest {

    private WordleGame game;
    private WordleDictionary dictionary;

    @BeforeEach
    public void setUp() {
        dictionary = new WordleDictionary(List.of("герой", "гонец", "огонь", "поезд", "берег"));
        PrintWriter log = new PrintWriter(System.out);
        game = new WordleGame(dictionary, "герой", log);
    }

    @Test
    public void testMakeMoveAndWin() throws WordNotFoundInDictionaryException {
        String result = game.makeMove("гонец");

        assertEquals("+^-^-", result);
        assertEquals(5, game.getSteps());
        assertFalse(game.isWin("гонец"));

        String winResult = game.makeMove("герой");
        assertEquals("+++++", winResult);
        assertTrue(game.isWin("герой"));
    }

    @Test
    public void testLoseGame() throws WordNotFoundInDictionaryException {
        for (int i = 0; i < 6; i++) {
            game.makeMove("гонец");
        }

        assertEquals(0, game.getSteps());
        assertFalse(game.getSteps() > 0);
    }

    @Test
    public void testGetHintAndLimit() throws HintOverException {
        String hint = game.getHint();
        assertTrue(dictionary.contains(hint));

        game.getHint();
        game.getHint();

        assertThrows(HintOverException.class, () -> game.getHint());
    }

    @Test
    public void testHintMatchesHistory() throws WordNotFoundInDictionaryException, HintOverException {
        game.makeMove("гонец");

        String hint = game.getHint();

        String hintResult = dictionary.compare(hint, "гонец");
        String answerResult = dictionary.compare("герой", "гонец");

        assertEquals(answerResult, hintResult);
    }
}