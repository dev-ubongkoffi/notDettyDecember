# collect temperature
# function should convert temperature using formula
# c = (f-32) * 5/9 
# F = (c*9/5) +32 for celcius to fahrenheit
#temperature in celcius
#converted_temperature
# if temperature is less than 50
# return "cold advisory"
# else 
# return " heat alert"



   def temperature_converter (value, unit = "c"): 
   converted_temperature = input ( "enter c for celcius or f for fahreheit")
   threshold = 50

   if converted_temperature <= 50:
      c = ( f - 32 ) * 5/9 
      print ("cold advisory")
      
   elif coverted_temperature >=50:
      f = ( c *9/5) + 32
      print (" heat alert")
      
      














