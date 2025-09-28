
import java.time.LocalTime;

/**
 * @author : fzh
 * @create_day : 2025/9/28
 * @description :
 */
public class MyGreeter {
    public static String greeting(int hour) {
        //判断时间范围
        if (hour >= 6 && hour < 12) {
            //在早上6点到中午12之间
            return "Good morning";
        } else if (hour >= 12 && hour < 18) {
            //在中午12点到晚上6点之间
            return "Good afternoon";
        } else {
            //在晚上6点到第二天早上6点之间
            return "Good evening";
        }
    }

    public static void main(String[] args) {
        //获取当前时间
        LocalTime currentTime = LocalTime.now();
        int hour = currentTime.getHour();
        System.out.println(greeting(hour));
    }
}
