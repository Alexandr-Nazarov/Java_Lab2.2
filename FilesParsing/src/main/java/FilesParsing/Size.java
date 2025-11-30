package FilesParsing;

/**
 * Класс размера картинки
 */
public class Size {
    private int width;  //< ширина
    private int height; //< высота

    public Size(int width, int height) {
        try {
            setWidth(width);
            setHeight(height);
        } catch (IllegalArgumentException e) {
            // System.out.println(e.getMessage());
            throw e;
        }
    }

    /**
     * Ширина
     *
     * @return ширина
     */
    public int getWidth() {
        return width;
    }

    /**
     * Высота
     *
     * @return высота
     */
    public int getHeight() {
        return height;
    }

    /**
     * Утсновить ширину
     *
     * @param width ширига
     */
    public void setWidth(int width) {
        if (width < 0) {
            throw new IllegalArgumentException("Ошибка: ширина < 0");
        }
        this.width = width;
    }

    /**
     * Устновить высоту
     *
     * @param height высота
     */
    public void setHeight(int height) {
        if (height < 0) {
            throw new IllegalArgumentException("Ошибка: высота < 0");
        }
        this.height = height;
    }

    /**
     * Строковый формат
     *
     * @return строка со значениями
     */
    public String toString() {
        return getWidth() + "x" + getHeight();
    }
}
