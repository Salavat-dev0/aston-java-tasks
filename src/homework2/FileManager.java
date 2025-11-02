package homework2;

import java.io.*;
import java.util.*;

public class FileManager {
    /**
     * Записывает данные {@code data} в файл с именем {@code filename},
     * если такого файла нет создает файл с именем {@code filename} и записывает туда данные
     *
     * @param filename название текстового файла
     * @param data данные, записываемые в файл
     */

    public static void writeToFile(String filename, String data) throws FileOperationException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write(data);
        } catch (IOException e) {
            throw new FileOperationException("Ошибка записи в файл: " + filename, e);
        }
    }

    /**
     * Чтение данных из файла с именем {@code filename}
     * @param filename название файла для чтения данных
     */

    public static String readFromFile(String filename) throws FileOperationException {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (FileNotFoundException e) {
            throw new FileOperationException("Файл не найден: " + filename, e);
        } catch (IOException e) {
            throw new FileOperationException("Ошибка чтения файла: " + filename, e);
        }
        return content.toString().trim();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите данные для записи в файл:");
        String userData = scanner.nextLine();

        System.out.println("Введите имя файла:");
        String fileName = scanner.nextLine();

        // Запись в файл
        try {
            writeToFile(fileName, userData);
            System.out.println("Данные успешно записаны в файл.");
        } catch (FileOperationException e) {
            System.out.println("Ошибка при записи: " + e.getMessage());
        }

        // Чтение из файла
        try {
            String readData = readFromFile(fileName);
            System.out.println("Данные из файла:");
            System.out.println(readData);
        } catch (FileOperationException e) {
            System.out.println("Ошибка при чтении: " + e.getMessage());
        }

        scanner.close();
    }
}