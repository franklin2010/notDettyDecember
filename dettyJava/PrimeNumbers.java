import java.util.Scanner;
public class PrimeNumbers{
public static void main(String[]args){
Scanner input = new Scanner(System.in);
System.out.print("Enter any number");
int num = input.nextInt();
for(int count=1; count<=num; count++){
if(num % 2 !=0 || num % 3 != 0 || num % 5 != 0|| num % 7 != 0){
}
}
System.out.print(count);
}
}
