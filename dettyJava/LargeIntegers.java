public class LargeIntegers {
static int secondLargest(int[] numbers) {
int largest = numbers[0];
for (int n : numbers) { if (n > largest) {
largest = n;
    } 
}
int second = Integer.MIN_VALUE; 
boolean found = false; 
for (int n : numbers) {
if (n < largest) {
  if (!found || n > second) { 
  second = n;   
  found = true;  
          }
     }
  }
  if (!found) {    
  System.out.println("There is no second largest element");      
  }        
  return second;  
  } 
  static double secondLargest(double[] numbers) {        
  double largest = numbers[0];    
  for (double n : numbers) {         
  if (n > largest) {     
  largest = n;
      }   
    }   
  double second = Double.NEGATIVE_INFINITY; 
  boolean found = false; 
  for (double n : numbers) {  
  if (n < largest) {  
  if (!found || n > second) {      
  second = n; 
  found = true;    
      } 
    } 
      }      
  if (!found) {    
  System.out.println("There is no second largest element");     
      }
  return second; 
          } 
  static int countNegatives(int[] numbers) {      
  int count = 0; 
  for (int n : numbers) {    
  if (n < 0) {       
  count = count + 1;    
      }     
        }  
  return count;
    }
  public static void main(String[] args) { 
  int[] whole = {10, 20, 4, 45, 99};
  double[] decimals = {2.5, 9.1, 7.3};
  int[] mixed = {3, -1, -5, 0, 7, -2};
  System.out.println(secondLargest(whole)); 
  System.out.println(secondLargest(decimals)); 
  System.out.println(countNegatives(mixed));
      }
  }
