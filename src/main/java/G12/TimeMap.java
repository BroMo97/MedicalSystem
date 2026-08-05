package G12;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import java.util.stream.IntStream;

public class TimeMap {

        static String [] timeSlots = {"7:00", "7:30", "8:00", "8:30", "9:00", "9:30", "10:00", "10:30", "11:00", "11:30", "12:00", "12:30", "13:00", "13:30", "14:00", "14:30", "15:00", "15:30", "16:00", "16:30", "17:00", "17:30", "18:00", "18:30"};
        static Map<String,String> timeSlotsTimeMap = new HashMap<>();
        static {for (int i=0;i<24;i++){
            Character _char=(char)((int)'a'+i);
            TimeMap.timeSlotsTimeMap.put(timeSlots[i], _char.toString());

    }
            for (int i=0;i<24;i++){
                Character _char=(char)((int)'a'+i);
                TimeMap.timeSlotsTimeMap.put(_char.toString(), timeSlots[i]);

            }
        }
        static Vector <String> parseDoctorSchedule (String schedule, int day)
        {
            Vector<String> DoctorSchedule= new Vector<>();

            char[] chars = schedule.toCharArray();

            int dayIndex = IntStream.range(0, chars.length)
                    .filter(z -> chars[z] == (char) (day+'0'))
                    .findFirst()
                    .orElse(-1);
            int cntr = dayIndex+1;
            while (cntr < chars.length && Character.isAlphabetic(chars[cntr])){
                DoctorSchedule.add(TimeMap.timeSlotsTimeMap.get(String.valueOf(chars[cntr])));
                cntr++;
            }

            return DoctorSchedule;
        }
    }

