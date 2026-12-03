import java.util.Scanner; 
public class GuessTheNumber {  
public static void main(String[] args) { 
Scanner scanner = new Scanner(System.in);   
int secret = 7;     
System.out.print("Guess the number: ");    
int guess = scanner.nextInt();    
while (guess != secret) {      
if (guess > secret) {       
System.out.println("Too high");    
} else {            
System.out.println("Too low");      
}           
System.out.print("Try again: ");     
guess = scanner.nextInt();    
}      

System.out.println("Correct! You got it");   
scanner.close();   
}
}
