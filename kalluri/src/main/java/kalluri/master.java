package kalluri;

public class master {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int year=sc.nextInt();
        if((year%4==0 && year%100 !=0) ||(year % 400==0)){
            System.out.println("is a leap year");
        }else{
            System.out.println("not a leap year");
            
        }
        }
    

	}


