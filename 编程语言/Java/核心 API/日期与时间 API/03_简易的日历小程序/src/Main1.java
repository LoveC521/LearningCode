import java.util.Date;
import java.util.Scanner;

public class Main1 {
    // 不使用中文星期天是因为解决不了终端下中文字符与英文字母对齐问题
    private static final String[] DAY_OF_WEEK_LIST = new String[] {
            "Monday",
            "Tuesday",
            "Wednesday",
            "Thursday",
            "Friday",
            "Saturday",
            "Sunday"
    };
    private static final String CALENDAR_CELL_FORMAT = "%-11s";

    public static void main(String[] args) {
        System.out.println("使用 java.util.Date 类编写一个简易的日历小程序");
        Date now = new Date();
        printDate(now);
        printCalendarForMonth(now.getYear() + 1900, now.getMonth() + 1);
        Scanner input = new Scanner(System.in);
        boolean flag = true;
        do {
            System.out.println("请选择以下选项:");
            System.out.println("1. 查看指定年月的日历");
            System.out.println("2. 退出");
            System.out.print("请输入选项:");
            String choice = input.nextLine().trim();
            switch (choice) {
                case "1": {
                    int year;
                    do {
                        System.out.print("请输入年份: ");
                        String yearStr = input.nextLine();
                        try {
                            year = Integer.parseInt(yearStr);
                            if (year < 1900) {
                                throw new IllegalArgumentException();
                            }
                            break;
                        }catch (IllegalArgumentException e) {
                            System.out.println("年份必须在 1900 之后。");
                        }
                    } while (true);

                    int month;
                    do {
                        System.out.print("请输入月份: ");
                        String monthStr = input.nextLine();
                        try {
                            month = Integer.parseInt(monthStr);
                            if (month < 1 || month > 12) {
                                throw new IllegalArgumentException();
                            }
                            break;
                        }catch (IllegalArgumentException e) {
                            System.out.println("月份必须在 1 到 12 之间。");
                        }
                    } while (true);

                    System.out.printf("%d 年 %d 月的日历如下所示:\n", year, month);
                    printCalendarForMonth(year, month);

                    break;
                }
                case "2": {
                    System.out.println("欢迎下次使用!");
                    flag = false;
                    break;
                }
                default: {
                    System.out.println("非法输入\n");
                    break;
                }
            }
        } while (flag);
    }

    /**
     * 打印指定 {@code date}。<br>
     * 输出格式示例："2025 年 11 月 1 日，星期六"
     * @param date 要打印的日期。
     */
    private static void printDate(
            Date date
    ) {
        int year = date.getYear() + 1900;
        int month = date.getMonth() + 1;
        int dayOfMonth = date.getDate();
        String dayOfWeek = getDayOfWeek(date);
        System.out.printf("%d 年 %d 月 %d 日，%s\n", year, month, dayOfMonth, dayOfWeek);
    }

    /**
     * 打印指定 {@code year}、 {@code month} 的日历表格。
     * @param year 指定的年份
     * @param month 指定的月份
     */
    private static void printCalendarForMonth(
            int year,
            int month
    ) {
        Date date = new Date(year - 1900, month - 1, 1);
        StringBuilder builder = new StringBuilder();
        for (String dayOfWeek : DAY_OF_WEEK_LIST) {
            builder.append(String.format(CALENDAR_CELL_FORMAT, dayOfWeek));
        }
        builder.append('\n');

        int firstDayOfWeek = (date.getDay() + 6) % 7;

        for(int i = 0; i < firstDayOfWeek; i++) {
            builder.append(String.format(CALENDAR_CELL_FORMAT, ""));
        }

        while (date.getMonth() + 1 == month) {
            builder.append(String.format(CALENDAR_CELL_FORMAT, date.getDate()));
            if ((date.getDay() + 6) % 7 == 6) {
                builder.append('\n');
            }
            date.setDate(date.getDate() + 1);
        }
        if (builder.charAt(builder.length() - 1) != '\n') {
            builder.append('\n');
        }
        System.out.print(builder);
    }

    /**
     * 根据指定 {@code date} 获取对应的中文星期几表示。
     * @param date 要查询星期几的日期对象。
     * @return 表示星期几的中文字符串，格式为 "星期日"、"星期一"、...、"星期六"。
     * @throws IllegalArgumentException 如果从 {@code date} 获取的 day 值不在有效范围 [0, 6] 内（尽管对于有效的 Date 对象，此情况不应发生）。
     */
    private static String getDayOfWeek(
            Date date
    ) {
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


}