package com.example.javafx_encryptor;
import java.util.Locale;

public class Encryption {
    // Единый алфавит
    private static final String ALPHABET =
            "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ0123456789 .,-/:";
    //
    private static final int N = ALPHABET.length();
    private static final int SIZE = 7;
    private static final String KEYWORD = "КРИПТОГРАФИЯ";
    //
    // Подготовка входной строки
    private String normalize(String input) {
        String text = input.toUpperCase(Locale.ROOT);
        //
        for (char ch : text.toCharArray()) {
            if (ALPHABET.indexOf(ch) == -1) {
                throw new IllegalArgumentException(
                        "Недопустимый символ: " + ch);
            }
        }
        return text;
    }
    //
    // Формирование алфавита с ключевым словом
    private String createKeyAlphabet() {
        StringBuilder result = new StringBuilder();
        //
        for (char ch : (KEYWORD + ALPHABET).toCharArray()) {
            if (result.indexOf(String.valueOf(ch)) == -1) {
                result.append(ch);
            }
        }
        //
        return result.toString();
    }
    //
    // Шифр Цезаря
    public String FirstMethod(String input) {
        int key = 2;

        StringBuilder result = new StringBuilder();

        for (char ch : normalize(input).toCharArray()) {
            int x = ALPHABET.indexOf(ch);
            int y = (x + key) % N;

            result.append(ALPHABET.charAt(y));
        }

        return result.toString();
    }
    //
    // Афинная система подстановок Цезаря
    public String SecondMethod(String input) {
        int a = 5;
        int b = 8;

        StringBuilder result = new StringBuilder();

        for (char ch : normalize(input).toCharArray()) {
            int x = ALPHABET.indexOf(ch);
            int y = (a * x + b) % N;

            result.append(ALPHABET.charAt(y));
        }

        return result.toString();
    }
    //
    // Система подстановок цезаря с ключевым словом
    public String ThirdMethod(String input) {
        int key = 2;

        String keyAlphabet = createKeyAlphabet();
        StringBuilder result = new StringBuilder();

        for (char ch : normalize(input).toCharArray()) {
            int x = ALPHABET.indexOf(ch);
            int y = Math.floorMod(x - key, N);

            result.append(keyAlphabet.charAt(y));
        }

        return result.toString();
    }
    //
    // Шифрующая таблица Трисемуса
    public String FourthMethod(String input) {
        String table = createKeyAlphabet();
        StringBuilder result = new StringBuilder();

        for (char ch : normalize(input).toCharArray()) {

            // Определяем позицию символа в таблице
            int index = table.indexOf(ch);

            // Определяем строку и столбец
            int row = index / SIZE;
            int col = index % SIZE;

            // Переходим на одну строку вниз
            int newRow = (row + 1) % SIZE;

            result.append(table.charAt(newRow * SIZE + col));
        }

        return result.toString();
    }
    //
    // Биграммный шифр Плейфейра
    public String FifthMethod(String input) {
        String text = normalize(input);
        String table = createKeyAlphabet();

        StringBuilder result = new StringBuilder();

        int i = 0;

        while (i < text.length()) {
            char first = text.charAt(i++);
            char second;

            // Обработка одинаковых символов
            // и биграмм неполной длины
            if (i == text.length() || first == text.charAt(i)) {
                second = first == 'Ъ' ? 'Ь' : 'Ъ';
            } else {
                second = text.charAt(i++);
            }

            // Определяем позиции символов в таблице
            int pos1 = table.indexOf(first);
            int pos2 = table.indexOf(second);

            int row1 = pos1 / SIZE;
            int col1 = pos1 % SIZE;

            int row2 = pos2 / SIZE;
            int col2 = pos2 % SIZE;

            // Случай 1: символы находятся в одной строке
            if (row1 == row2) {
                col1 = (col1 + 1) % SIZE;
                col2 = (col2 + 1) % SIZE;
            }

            // Случай 2: символы находятся в одном столбце
            else if (col1 == col2) {
                row1 = (row1 + 1) % SIZE;
                row2 = (row2 + 1) % SIZE;
            }

            // Случай 3: символы образуют прямоугольник
            else {
                int temp = col1;
                col1 = col2;
                col2 = temp;
            }

            result.append(table.charAt(row1 * SIZE + col1));
            result.append(table.charAt(row2 * SIZE + col2));
        }

        return result.toString();
    }
    //
    // Критосистема Хилла
    public String SixthMethod(String input) {
        String text = normalize(input);

        // Ключевая матрица
        int[][] key = {
                {3, 3},
                {2, 5}
        };

        // Дополнение строки до чётной длины
        if (text.length() % 2 != 0) {
            text += "Ъ";
        }

        StringBuilder result = new StringBuilder();

        // Обрабатываем символы попарно
        for (int i = 0; i < text.length(); i += 2) {

            int x1 = ALPHABET.indexOf(text.charAt(i));
            int x2 = ALPHABET.indexOf(text.charAt(i + 1));

            // Умножение матрицы на вектор
            int y1 = (key[0][0] * x1 + key[0][1] * x2) % N;
            int y2 = (key[1][0] * x1 + key[1][1] * x2) % N;

            result.append(ALPHABET.charAt(y1));
            result.append(ALPHABET.charAt(y2));
        }

        return result.toString();
    }
}
