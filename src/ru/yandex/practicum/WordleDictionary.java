package ru.yandex.practicum;

import java.io.PrintWriter;
import java.util.List;
import java.util.Random;

/*
этот класс содержит в себе список слов List<String>
    его методы похожи на методы списка, но учитывают особенности игры
    также этот класс может содержать рутинные функции по сравнению слов, букв и т.д.
 */
public class WordleDictionary {

    private List<String> words;
    private final Random rnd = new Random();

    public WordleDictionary(List<String> words) {
        this.words = words;
    }

    public boolean contains(String word) {
        return words.contains(word);
    }

    public String getRandomWord() {
        int index = rnd.nextInt(words.size());
        return words.get(index);
    }

    public List<String> getWords() {
        return words;
    }

    public static String normalizeWord(String anyWord) {
        return anyWord.toLowerCase().trim().replace("ё", "е");
    }

    public String compare(String targetWord, String userWord) { //помогла ии
        char[] result = {'-', '-', '-', '-', '-'};
        boolean[] answerUsed = new boolean[5];

        for (int i = 0; i < 5; i++) {
            if (userWord.charAt(i) == targetWord.charAt(i)) {
                result[i] = '+';
                answerUsed[i] = true;
            }
        }

        for (int i = 0; i < 5; i++) {
            if (result[i] == '+') continue;
            for (int j = 0; j < 5; j++) {
                if (!answerUsed[j] && targetWord.charAt(j) == userWord.charAt(i)) {
                    result[i] = '^';
                    answerUsed[j] = true;
                    break;
                }
            }
        }

        return new String(result);
    }

}
