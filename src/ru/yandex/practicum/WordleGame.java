package ru.yandex.practicum;

import exceptions.GameOverException;
import exceptions.HintOverException;
import exceptions.WordNotFoundInDictionaryException;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/*
в этом классе хранится словарь и состояние игры
    текущий шаг
    всё что пользователь вводил
    правильный ответ

в этом классе нужны методы, которые
    проанализируют совпадение слова с ответом
    предложат слово-подсказку с учётом всего, что вводил пользователь ранее

не забудьте про специальные типы исключений для игровых и неигровых ошибок
 */
public class WordleGame {
    private final String answer;
    private int steps;
    private final WordleDictionary dictionary;
    private final List<String> history;  // какие слова вводил уже игрок
    private final List<String> hints;     // какие подсказки уже выданы игроку
    private final Random random = new Random();
    private final PrintWriter log;
    private int amountHintsLeft;


    public WordleGame(WordleDictionary dictionary, String answer, PrintWriter log) {
        this.history = new ArrayList<>();
        this.hints = new ArrayList<>();
        this.dictionary = dictionary;
        this.steps = 6;
        this.answer = answer;
        this.log = log;
        this.amountHintsLeft = 3;
    }

    public String makeMove(String guessWord) throws WordNotFoundInDictionaryException {
        if (steps <= 0) {
            throw new GameOverException("Попытки закончились");
        }
        String normalizedWord = WordleDictionary.normalizeWord(guessWord);

        if (normalizedWord.length() != 5) {
            throw new WordNotFoundInDictionaryException("Слово должно быть из 5 русских букв");
        }
        if (!dictionary.contains(normalizedWord)) {
            throw new WordNotFoundInDictionaryException("Слова нет в словаре: " + normalizedWord);
        }

        log.println("");
        history.add(normalizedWord);
        steps--;
        String result = dictionary.compare(answer, normalizedWord);
        log.println("Ход: " + steps + "результат " + result);
        return result;
    }

    public boolean isWin(String guessWord) {
        return answer.equals(WordleDictionary.normalizeWord(guessWord));
    }

    public String getHint() throws HintOverException { // этот и c fitsHistory помогла ии
        if (amountHintsLeft <= 0) {
            throw new HintOverException("больше нет подсказок");
        }
        List<String> candidates = new ArrayList<>();
        for (String word : dictionary.getWords()) {
            if (hints.contains(word)) continue;
            if (fitsHistory(word)) candidates.add(word);
        }
        if (candidates.isEmpty()) return answer;
        String hint = candidates.get(random.nextInt(candidates.size()));
        hints.add(hint);
        amountHintsLeft--;
        log.println("выдана подсказка = " + hint + "осталось подсказок = " + amountHintsLeft);
        return hint;
    }

    private boolean fitsHistory(String word) {
        for (String pastGuess : history) {
            if (!dictionary.compare(answer, pastGuess).equals(dictionary.compare(word, pastGuess))) {
                return false;
            }
        }
        return true;
    }

    public String getAnswer() {
        return answer;
    }

    public int getSteps() {
        return steps;
    }
}
