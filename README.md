**Logistics Shipment Tracking System**

A backend logistics tracking system built using Java Spring Boot and REST APIs that allows users to create shipments, update shipment locations, and track shipment history through an event-based architecture.
This project simulates a basic logistics backend service similar to systems used by logistics companies to track shipments throughout their lifecycle.

**Features**

1.Create new shipments

2.Update shipment location and status

3.Track shipment history through event logs

4.RESTful API architecture

5.Modular backend design 

6.Database integration using MySQL

7.Shipment lifecycle tracking


**Tech Stack**
**Backend**
Java
Spring Boot
REST APIs
Database
MySQL
Spring Data JPA
Hibernate
Tools
Maven
Git
Postman


**System Architecture**
The project follows a layered backend architecture:
Controller → Service → Repository → Database


Project structure:
logistics-tracking-system
│
├── controller
│      ShipmentController
│
├── service
│      ShipmentService
│
├── repository
│      ShipmentRepository
│      ShipmentEventRepository
│
├── entity
│      Shipment
│      ShipmentEvent
│
└── LogisticsTrackingApplication


**Database Schema**

Shipment Table
1.Field	Description
*shipment_id	Unique shipment identifier
*origin	Shipment origin city
*destination	Shipment destination city
*status	Shipment status
*created_at	Shipment creation timestamp
Shipment Event Table
Stores shipment tracking history.
2.Field	Description
*event_id	Unique event identifier
*shipment_id	Associated shipment
*location	Shipment location
*status	Shipment status
*timestamp	Event time
