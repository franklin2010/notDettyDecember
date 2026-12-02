function riderWage(deliveries) { 
let rate;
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
console.log(riderWage(80)); 
console.log(riderWage(25));
