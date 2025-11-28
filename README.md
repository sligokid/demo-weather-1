# Demo Weather API

Imagine that we are building a service that provides weather data from various sensors that
report metrics such as temperature, humidity, wind speed, etc. Your task in this coding
challenge is building an application that solves part of this problem: We want you to build a
REST API that allows to register sensor readings and then query the sensor data.

### Application Requirements
- Ability to register sensor data via an API call. You may assume that each sensor has a
unique ID and that each sensor produces the same weather metrics.
- Ability to query sensor data:
  - Average metric value (e.g. temperature) for all sensors in a specific date range.
  - Average metric value for a specific sensor in a specific date range.

----

### Prerequisites

- Java 17 or higher
- PostreSQL 14 


### Building the Project

To build the project, run the following command:

```sh
./mvnw clean package
```

### Testing the Project

To build the project, run the following command:\

```sh
./mvnw test
```

## Running the Application
You can run the application using Maven Wrapper

Ensure Postres is running locally and that the configureation matches `appplication.properties`

```sh
./mvnw spring-boot:run
```

### API Docs address 
http://localhost:8080/swagger-ui/index.html


#### Register a Sensor
```sh
curl -X 'POST' \
  'http://localhost:8080/register?sid=SID-123&sensorType=TEMPERATURE&value=34.1' \
  -H 'accept: */*' \
  -d ''
```

#### Query a Sensor by sesnsorId for a given date range
```sh
curl -X 'GET' \
  'http://localhost:8080/sensor?sensorId=SID-123&from=2025-11-28&to=2025-11-28' \
  -H 'accept: */*'
```

#### Query all Sensors by metric for a given date range
```sh
```sh
curl -X 'GET' \
  'http://localhost:8080/metric?type=TEMPERATURE&from=2025-11-28&to=2025-11-28' \
  -H 'accept: */*'
```

Kieran Mc Gowan
kmg_cv@yahoo.com

