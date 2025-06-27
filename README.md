# 📚 README
## ✍️ Author
Maya Falodia

## 🌟 Goal
The goal of Springboot Mini project is to set up a Spring Boot application that listens on port 8080 and utilizes 
weather.gov REST endpoints. The project should accept a location input (zipcode or city, state) and return the forecast 
for that location.  

## 🏃‍♀️ How to Run This
In a web browser, type in http://localhost:8080/forecast?userLocation=?. Replace the ? after the = with a 5 digit 
zipcode OR a "city, state". For any spaces, use "_". For example, one valid call is 
http://localhost:8080/forecast?userLocation=North_Bend,_WA OR http://localhost:8080/forecast?userLocation=98105.


## 📝 Project Steps
1. Set up dependencies (csv, json, http)
2. Parse csv file
3. Find coordinates (lat and lon) for location
4. Set up server (to listen on port 8080)
5. Set up API calls (use blocking API, RestClient)
4. Input coordinates into Points API call
5. Use result of first API call to make second API call that outputs the forecast
6. Print forecast result to server (JSON format)

## 🔧 Tools
* Spring Boot
* Maven and maven dependencies (json, csv, http)
* [Weather.gov API](https://api.weather.gov)
* [Simple Maps](https://simplemaps.com/data/us-zips)

## 💡 Tips
* To identify what port a program is listening to, do command: lsof -i:####, replacing #### with port number
  * To kill a port process, do command: kill PID, where PID is process number
* To run spring boot program: mvn spring-boot:run
* Make sure to have correct annotations for Spring Boot (ex: @SpringBootApplicaiton)

## 📚 Resources
* https://docs.spring.io/spring-boot/tutorial/first-application/index.html
* https://docs.spring.io/spring-boot/maven-plugin/getting-started.html
* https://docs.spring.io/spring-boot/reference/io/rest-client.html
* https://www.geeksforgeeks.org/how-to-use-an-api-the-complete-guide/
* https://www.geeksforgeeks.org/advance-java/spring-boot-rest-template/ 
* https://spring.io/guides/gs/spring-boot 
* https://spring.io/quickstart 