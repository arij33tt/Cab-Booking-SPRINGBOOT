Deep Api building for Cab Booking System, Database Cascading , auto assiging Available Cabs (only backend). 

Customer controller --> register the Customers
Booking Controller  --> Booking a new Ride
Driver Controller   --> Registering a new Driver 
Cab Controller      --> Registering a new cab ( one to one relation with driver and Cab)

DTO's for Each Request and Response , Transformers to transform Object to required response/requests.

Execption handler files are present to handle the custom execptions.

DB used is Postgresql , api testing is done by using PostMan . 
