package FilesParsing;

/**
 * Класс, описывающий мультимедиа файлы
 */
public class MultiFiles extends File{
    private String format;      //< формат файла
    private String content;     //< описание контента
    private Duration duration;  //< длительность контента

    public MultiFiles(String name, int size, String format, String content, Duration duration)
            throws IllegalArgumentException {
        super(name, size);
        try {
            setFormat(format);
            setContent(content);
            setDuration(duration);
        }catch (IllegalArgumentException e){
         //   System.out.println(e.getMessage());
            throw e;
        }
    }

    /**
     * Формат
     * @return формат
     */
    public String getFormat() {
        return format;
    }

    /**
     * Описание контента
     * @return контент
     */
    public String getContent() {
        return content;
    }

    /**
     * Длительность
     * @return длительность
     */
    public Duration getDuration() {
        return duration;
    }

    /**
     * Указать формат
     * @param format формат
     */
    public void setFormat(String format) {
        if (format == null || format.trim().isEmpty()) {
            throw new IllegalArgumentException("Формат файла не может быть пустым");
        }
        this.format = format;
    }

    /**
     * Задать описание контента
     * @param content контент
     */
    public void setContent(String content) {
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("Описание контента не может быть пустым");
        }
        this.content = content;
    }

    /**
     * Установить длительность
     * @param duration длительность
     */
    public void setDuration(Duration duration) {
        if (content == null) {
            throw new IllegalArgumentException("Неверно указана длительность контента");
        }
        this.duration = duration;
    }

    /**
     * Получить информацию о файле
     * @return информация
     */
    public String toString(){
        return getFormat() + ", " + getContent() + ", " + getDuration().toString();
    }
}
