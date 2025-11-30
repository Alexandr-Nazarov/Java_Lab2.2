package FilesParsing;

/**
 * Класс длительности контента
 */
public class Duration {
    private int hours;      //< часы
    private int minutes;    //< минуты
    private int seconds;    //< секунды

    /**
     * Конструктор
     *
     * @param hours   часы
     * @param minutes минуты
     * @param seconds секунды
     * @throws IllegalArgumentException ошибка валидации
     */
    public Duration(int hours, int minutes, int seconds) throws IllegalArgumentException {
        try {
            setHours(hours);
            setMinutes(minutes);
            setSeconds(seconds);
        } catch (IllegalArgumentException e) {
            // System.out.println(e.getMessage());
            throw e;
        }
    }

    /**
     * Часы
     *
     * @return часы
     */
    public int getHours() {
        return hours;
    }

    /**
     * Минуты
     *
     * @return минуты
     */
    public int getMinutes() {
        return minutes;
    }

    /**
     * Секунды
     *
     * @return секунды
     */
    public int getSeconds() {
        return seconds;
    }

    /**
     * Установить часы
     *
     * @param hours часы
     */
    public void setHours(int hours) {
        if (hours < 0 || hours > 23) {
            throw new IllegalArgumentException("Неверно указана длительность контента");
        }
        this.hours = hours;
    }

    /**
     * Установить минуты
     *
     * @param minutes минуты
     */
    public void setMinutes(int minutes) {
        if (minutes < 0 || minutes > 59) {
            throw new IllegalArgumentException("Неверно указана длительность контента");
        }
        this.minutes = minutes;
    }

    /**
     * Установить секнды
     *
     * @param seconds секунды
     */
    public void setSeconds(int seconds) {
        if (seconds < 0 || seconds > 59) {
            throw new IllegalArgumentException("Неверно указана длительность контента");
        }
        this.seconds = seconds;
    }

    /**
     * Строковый формат
     *
     * @return строка со значениями
     */
    public String toString() {
        // return (getHours() == 0 ? "" :  getHours())+ ":" + getMinutes() + ":" + getSeconds();
        return String.format("%02d:%02d:%02d", getHours(), getMinutes(), getSeconds());
    }
}
