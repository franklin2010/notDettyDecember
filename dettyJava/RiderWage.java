public class RiderWage { 
static int riderWage(int deliveries) { 
int rate; 
if (deliveries >= 70) { 
rate = 500; 
} else if (deliveries >= 60) { 
rate = 250; 
} else if (deliveries >= 50) {
rate = 200; 
} else { 
rate = 160; 
}
return deliveries * rate + 5000; 
} 
public static void main(String[] args) { 
System.out.println(riderWage(80)); System.out.println(riderWage(25));
} 
}
