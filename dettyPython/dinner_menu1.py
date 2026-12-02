
def riders_pay(deliveries):

    if deliveries >= 70:
        amount = 500
    elif deliveries >= 60:
        amount = 250
    elif deliveries >= 50:
        amount = 200
    else:
        amount = 160

    return (deliveries * amount) + 5000

print(riders_pay(80))
print(riders_pay(25))
