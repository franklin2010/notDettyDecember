import java.util.Scanner;
public class PrimeNumbers { 
static boolean isPrime(int n) {  
if (n < 2) {   
return false;     
}      
for (int i = 2; i < n; i++) {     
if (n % i == 0) {         
return false;       
}    
}    
return true;   
}    
public static void main(String[] args) {    
Scanner scanner = new Scanner(System.in);    
System.out.print("Enter a number: ");    
int number = scanner.nextInt();    
if (isPrime(number)) {       
System.out.println(number + " is a prime number");  
} else {       
System.out.println(number + " is not a prime number"); 
}
System.out.println("Prime numbers between 1 and " + number); 
for (int n = 1; n <= number; n++) { 
if (isPrime(n)) { 
System.out.println(n); 
}
} 
scanner.close();
}
}
