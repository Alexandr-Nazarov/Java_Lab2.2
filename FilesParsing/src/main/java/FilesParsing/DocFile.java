package FilesParsing;

/**
 * Класс, описывающий файл документов
 */
public class DocFile extends File {
    private String format;  //< формат файла
    private int pages;      //< количество страниц

    /**
     * Конструктор
     *
     * @param name   имя
     * @param size   размер
     * @param format формат
     * @param pages  количество страниц
     * @throws IllegalArgumentException ошибка валидации
     */
    public DocFile(String name, int size, String format, int pages) throws IllegalArgumentException {
        super(name, size);
        try {
            setFormat(format);
            setPages(pages);
        } catch (IllegalArgumentException e) {
            //    System.out.println(e.getMessage());
            throw e;
        }
    }

    /**
     * Получить формат
     *
     * @return формат
     */
    public String getFormat() {
        return format;
    }

    /**
     * Получить количество страниц
     *
     * @return количество страниц
     */
    public int getPages() {
        return pages;
    }

    /**
     * Установить формат
     *
     * @param format формат
     */
    public void setFormat(String format) {
        if (format == null || format.trim().isEmpty()) {
            throw new IllegalArgumentException("Формат файла не может быть пустым");
        }
        this.format = format;
    }

    /**
     * Установить количество страниц
     *
     * @param pages количество страниц
     */
    public void setPages(int pages) {
        if (pages < 0) {
            throw new IllegalArgumentException("Количество страниц не может быть < 0");
        }
        this.pages = pages;
    }

    /**
     * Получить информацию о файле
     *
     * @return информация
     */
    public String toString() {
        return getFormat() + ", " + getPages() + " pages";
    }
}
