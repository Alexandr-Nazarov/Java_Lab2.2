package FilesParsing;

/**
 * Класс, описывающий статические изображения
 */
public class StaticImages extends File {

    private String format;  //< формат файла
    Size size;              //< размер - ширина высота

    /**
     * Конструктор
     *
     * @param name   имя
     * @param size   размер
     * @param format формат
     * @param size1  размер изображения
     * @throws IllegalArgumentException
     */
    public StaticImages(String name, int size, String format, Size size1) throws IllegalArgumentException {
        super(name, size);
        try {
            setFormat(format);
            setSize(size1);
        } catch (IllegalArgumentException e) {
            //    System.out.println(e.getMessage());
            throw e;
        }
    }

    /**
     * Формат файла
     *
     * @return формат
     */
    public String getFormat() {
        return format;
    }

    /**
     * Размер картинки
     *
     * @return размер
     */
    public Size getSizeImage() {
        return size;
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
     * Установить размер картинки
     *
     * @param size размер картинки
     */
    public void setSize(Size size) {
        if (size == null) {
            throw new IllegalArgumentException("Ошибка размера изображения");
        }
        this.size = size;
    }

    /**
     * Получить информацию о файле
     *
     * @return информация
     */
    public String toString() {
        return getFormat() + ", " + getSizeImage().toString();
    }
}
