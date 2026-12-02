def rider_wage(deliveries): 
    if deliveries >= 70: 
        rate = 500 
    elif deliveries >= 60:
        rate = 250 
    elif deliveries >= 50: 
        rate = 200
    else: 
        rate = 160
    return deliveries * rate + 5000 
print(rider_wage(80)) 
print(rider_wage(25))
