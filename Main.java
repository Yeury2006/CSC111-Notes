import java.util.Scanner;
public class Main{
    public static void main(String[]args){ 
        Scanner scanner=new Scanner(System.in);
        System.out.println("What day is today?");
        int day=scanner.nextInt();
            switch (day){
                case 1:
                     System.out.println("Monday");
                break;
                case 2:
                    System.out.println("Tuesday");
                break;
                case 3:
                    System.out.println("Wednesday");
                    break;
                default:
                    System.out.println("Invalid day");
            }
	
		
	}
}
