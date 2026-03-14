package lab4;
import java.util.Scanner;
public class datetime {
	    private int year;
	    private int month;
	    private int day;
	    public datetime(String dt) {
	        String[] values = dt.split("[-./]");
	        year  = Integer.parseInt(values[0]);
	        month = Integer.parseInt(values[1]);
	        day   = Integer.parseInt(values[2]);
	    }
	    private int getyearcode(int year) {
	        int last2digits = year % 100;
	        int yearcode = (last2digits + last2digits / 4) % 7;
	        return yearcode;
	    }
	    private int getmonthcode(int month) {
	        int code = 0;
	        switch (month) {
	            case 1:  code = 0; break;
	            case 2:  code = 3; break;
	            case 3:  code = 3; break;
	            case 4:  code = 6; break;
	            case 5:  code = 1; break;
	            case 6:  code = 4; break;
	            case 7:  code = 6; break;
	            case 8:  code = 2; break;
	            case 9:  code = 5; break;
	            case 10: code = 0; break;
	            case 11: code = 3; break;
	            case 12: code = 5; break;
	        }
	        return code;
	    }
	    private int getcenturycode(int year) {
	        int century = year / 100;
	        int code = 0;
	        switch (century) {
	            case 17: code = 4; break;
	            case 18: code = 2; break;
	            case 19: code = 0; break;
	            case 20: code = 6; break;
	            case 21: code = 4; break;
	            case 22: code = 2; break;
	            case 23: code = 0; break;
	        }
	        return code;
	    }
	    private int getleapyearcode(int year, int month) {
	        boolean isLeap = false;
	        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
	            isLeap = true;
	        }
	        if (isLeap && (month == 1 || month == 2)) {
	            return 1;
	        } else {
	            return 0;
	        }
	    }
	    private int dayofweek() {
	        int yearcode    = getyearcode(year);
	        int monthcode   = getmonthcode(month);
	        int centurycode = getcenturycode(year);
	        int daynumber   = day;
	        int leapcode    = getleapyearcode(year, month);
	        int result = (yearcode + monthcode + centurycode + daynumber - leapcode) % 7;
	        if (result < 0) {
	            result = result + 7;
	        }
	        return result;
	    }
	    public void printdayofweek() {
	        int code = dayofweek();
	        String dayName = "";
	        switch (code) {
	            case 0: dayName = "Бүтэнсайн өдөр";    break;
	            case 1: dayName = "Даваа гараг";    break;
	            case 2: dayName = "Мягмар гараг";   break;
	            case 3: dayName = "Лхагва гараг"; break;
	            case 4: dayName = "Пүрэв гараг";  break;
	            case 5: dayName = "Баасан гараг";    break;
	            case 6: dayName = "Хагассайн өдөр";  break;            
	        }
	        System.out.println(year + " оны " + month + "-р сарын " + day + "-н " + dayName);
	    }
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        System.out.print("Огноо оруулна уу!: ");
	        String input = scanner.nextLine();
	        datetime d = new datetime(input);
	        d.printdayofweek();
	        scanner.close();
	    }
	}