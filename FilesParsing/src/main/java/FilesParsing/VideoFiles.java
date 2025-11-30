package FilesParsing;

/**
 * Класс видеофайлов
 */
public class VideoFiles extends MultiFiles {

    private Size sizeImage; //< размер картинки

    /**
     * Конструктор
     *
     * @param name      имя
     * @param size      размер файла
     * @param format    формат
     * @param content   контент
     * @param duration  длительность
     * @param sizeImage размер картинки
     * @throws IllegalArgumentException ошибка валидации
     */
    public VideoFiles(String name, int size, String format, String content, Duration duration, Size sizeImage)
            throws IllegalArgumentException {
        super(name, size, format, content, duration);
        try {
            setSizeImage(sizeImage);
        } catch (IllegalArgumentException e) {
            throw e;
        }

    }

    /**
     * Размер картинки
     *
     * @return размер
     */
    public Size getSizeImage() {
        return sizeImage;
    }

    /**
     * Установить размер картинки
     *
     * @param sizeImage размер
     */
    public void setSizeImage(Size sizeImage) {
        if (sizeImage == null) {
            throw new IllegalArgumentException("Ошибка размера картинки");
        }
        this.sizeImage = sizeImage;
    }

    /**
     * Получить информацию о файле
     *
     * @return информация
     */
    public String toString() {
        return super.toString() + ", " + getSizeImage().toString();
    }
}
