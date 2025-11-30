package FilesParsing;

import java.util.InputMismatchException;

/**
 * Базовый Класс, описывающий файл
 */
public abstract class File {

    private String name;    //< тия файла
    private int size;       //< размер файла в байтах

    /**
     * Конструктор
     *
     * @param name имя
     * @param size размер
     * @throws IllegalArgumentException ошибка валидации
     */
    public File(String name, int size) throws IllegalArgumentException {
        try {
            setName(name);
            setSize(size);
        } catch (IllegalArgumentException e) {
            //   System.out.println(e.getMessage());
            throw e;
        }
    }

    /**
     * Получить имя файла
     *
     * @return имя
     */
    public String getName() {
        return name;
    }

    /**
     * Получить размер файла
     *
     * @return размер
     */
    public int getSize() {
        return size;
    }

    /**
     * Валидация имени файла
     *
     * @param name имя
     * @return
     */
    private boolean isValidName(String name) {
        return !name.contains("\\") && !name.contains("/") && !name.contains(":") &&
                !name.contains("*") && !name.contains("\"") && !name.contains("?") &&
                !name.contains("<") && !name.contains(">") && !name.contains("|");
    }

    /**
     * Установить имя
     *
     * @param name имя
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя файла не может быть пустым");
        }
        if (!isValidName(name)) {
            throw new IllegalArgumentException("Некорректно указано имя файла");
        }
        this.name = name;
    }

    /**
     * Установить размер
     *
     * @param size размер
     */
    public void setSize(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Некорректно указан размер файла");
        }
        this.size = size;
    }

    /**
     * Получить информацию о файле
     *
     * @return информация
     */
    public abstract String toString();

    /**
     * Печать информации о всех файлах
     *
     * @param files файлы
     */
    public static void printAll(File[] files) {
        System.out.println("File name\t\t\t| Size\t\t\t| Details");
        System.out.println("-".repeat(20) + "+" + "-".repeat(15) + "+" + "-".repeat(20));
        for (File file : files) {
            System.out.printf("%-20s| %-13d |%s\n", file.getName(), file.getSize(), file.toString());
        }
    }
}
