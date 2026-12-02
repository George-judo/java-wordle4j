package ru.yandex.practicum;

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/*
в главном классе нам нужно:
    создать лог-файл (он должен передаваться во все классы)
    создать загрузчик словарей WordleDictionaryLoader
    загрузить словарь WordleDictionary с помощью класса WordleDictionaryLoader
    затем создать игру WordleGame и передать ей словарь
    вызвать игровой метод в котором в цикле опрашивать пользователя и передавать информацию в игру
    вывести состояние игры и конечный результат
 */
public class Wordle {

    public static void main(String[] args) throws FileNotFoundException {

        try(PrintWriter log = new PrintWriter("wordle.log")) {
            runGame(log);
        }
    }

    public static void runGame(PrintWriter log) {

        WordleDictionaryLoader wordleDictionaryLoader = new WordleDictionaryLoader();
        WordleDictionary dictionary = wordleDictionaryLoader.loadFile("words_ru.txt");

        WordleGame game = new WordleGame(dictionary, dictionary.getRandomWord(), log);
        System.out.println("у вас есть 6 попыток");
        log.println("Начало игры");
        Scanner scanner = new Scanner(System.in);
        while (game.getSteps() > 0) {
            System.out.print("> ");
            String input = scanner.nextLine();

            // пустая строка → подсказка
            if (input.trim().isEmpty()) {
                System.out.println("Подсказка: " + game.getHint());
                continue;
            }

            try {
                String result = game.makeMove(input);
                System.out.println(result);

                if (game.isWin(input)) {
                    System.out.println("Вы выиграли! Слово: " + game.getAnswer());
                    return;
                }
                System.out.println("Осталось попыток: " + game.getSteps());
            } catch (WordNotFoundInDictionaryException e) {
                System.out.println("Не подходит: " + e.getMessage());
                log.println("Невалидный ввод: " + input + " — " + e.getMessage());
            }
        }

    }


}
