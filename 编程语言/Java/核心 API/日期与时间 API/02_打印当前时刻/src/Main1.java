import java.util.Date;

public class Main1 {
    public static void main(String[] args) {
        System.out.println("使用 java.util.Date 类打印当前时刻");
        Date date = new Date();
        int year = date.getYear() + 1900;
        int month = date.getMonth() + 1;
        int dayOfMonth = date.getDate();
        int hour = date.getHours();
        int minute = date.getMinutes();
        int second = date.getSeconds();
        String dayOfWeek = getDayOfWeek(date);
        String timezone = getTimezone(date);

        System.out.printf("%s %s-%02d-%02dT%02d:%02d:%02d%s\n", dayOfWeek, year, month, dayOfMonth, hour, minute, second, timezone);
    }

    private static String getDayOfWeek(Date date) {
        return switch (date.getDay()) {
            case 0 -> "星期日";
            case 1 -> "星期一";
            case 2 -> "星期二";
            case 3 -> "星期三";
            case 4 -> "星期四";
            case 5 -> "星期五";
            case 6 -> "星期六";
            default -> throw new IllegalArgumentException("无效的 day 取值: " + date.getDay());
        };
    }

    private static String getTimezone(Date date) {
        int offset = date.getTimezoneOffset();
        String sign;
        if (offset < 0) {
            sign = "+";
        } else if (offset > 0) {
            sign = "-";
        } else {
            sign = "";
        }
        int hour = offset / 60;
        int minute = offset % 60;
        return String.format("%s%02d:%02d", sign, Math.abs(hour), Math.abs(minute));
    }
}