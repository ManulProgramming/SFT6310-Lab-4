# SFT6310 Lab 4

Self-explanatory. This time, we needed to write simple CRUD commands while also working with a PostgreSQL database. Which
means that we need to use either JDBC or JPA library and driver for working with DBs.

I chose to work with JDBC because of it minimalistic and simple structure. It allows developer to write full queries in
repository layer of the application.

## Structure

In here, I used a classic Model, Controller, Service and Repository model. Where each layer has different responsibilities
provided to them.

In here I have a simple User model with DTOs alongside it for request and response. User needs to contain id, name, email
and password. Request DTO validates all of those parameters before pushing it further into a service, so that every
piece of data would be secured and within certain limits.

The User Controller allows clients to send requests to specific endpoints and receive responses depending on their requests with
User Response DTO attached to it.

The User Service contains various methods for CRUD with an additional exception handling implemented inside of it.

While the User Repository is of course responsible for communicating with DB server (in here, that would be PostgreSQL).

There is also a usage of Spring Security made for hashing passwords (using Argon2), for the safety sake of containing them
in the table of the database.

There are some methods implemented, specifically:
- GET: for fetching all users; fetching specific user by ID; fetching specific user by name;
- POST: creating user;
- PATCH: update username for a specific user;
- DELETE: remove specific user by ID;

## Installation

The application was tested and developed on Java 25 with Gradle and Windows 11, other versions were not tested.

Clone the repository on both servers from git clone: [https://github.com/ManulProgramming/SFT6310-Lab-4](https://github.com/ManulProgramming/SFT6310-Lab-4).

Go to the /SFT6310-Lab-4 and build the Java application using IntelliJ Idea or manually by using build.gradle.

## Usage

Run the application and go to localhost:8080 to send various requests.

## Notes:

This application is created for educational purposes only. It should not be considered as a serious application,
but rather as a completed Laboratory work for this course.

## License:

[Apache2](https://github.com/ManulProgramming/SFT6310-Lab-4/blob/main/LICENSE)