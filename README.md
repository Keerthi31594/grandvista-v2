\# GrandVista Hospitality Platform

SOA Programming and Microservices - Hackathon Project



\## Architecture

A hospitality reservation system built with 6 Spring Boot microservices.



| Service | Port | Purpose |

|---|---|---|

| gv-gateway | 9100 | API gateway: routing and JWT validation |

| gv-registry | 9101 | Eureka service discovery |

| gv-auth | 9102 | User registration, login, JWT generation |

| gv-rooms | 9103 | Room inventory, search, overbooking prevention |

| gv-payments | 9104 | Payments |

| gv-bookings | 9105 | Booking orchestration |



\## How to Run



\### Option 1: Docker (recommended)

Make sure Docker Desktop is running, then:



```bash

docker-compose up --build

```



Wait about a minute, then open http://localhost:9101 to see all services registered in Eureka. If a service is missing, run `docker restart <container-name>`.



\### Option 2: Locally

Start each service in its own terminal, in this order: gv-registry, gv-gateway, gv-auth, gv-rooms, gv-payments, gv-bookings.



```bash

cd gv-registry

mvn spring-boot:run

```



\## Security

\- JWT authentication. gv-auth issues tokens and gv-gateway validates them.

\- Requests without a valid token get 401.



\## Features

\- Room CRUD and price updates

\- Overbooking prevention: availability cannot go below zero (returns 409)

\- \*\*New in Review 3:\*\* `GET /rooms/search?hotel=GrandVista\&maxPrice=6000` filters rooms by hotel name and maximum price

\- Global exception handling: 404 for a missing room, 409 for overbooking, 400 for validation errors

\- Docker Compose deployment of all 6 services



\## Example Requests

Register and log in:



```bash

curl -X POST http://localhost:9100/auth/register -H "Content-Type: application/json" -d '{"username":"admin","password":"admin123","role":"ADMIN"}'

curl -X POST http://localhost:9100/auth/login -H "Content-Type: application/json" -d '{"username":"admin","password":"admin123"}'

```



Search rooms with the token:



```bash

curl "http://localhost:9100/rooms/search?hotel=GrandVista\&maxPrice=6000" -H "Authorization: Bearer <token>"

```



\## Testing

JUnit 5 and Mockito unit tests cover room service logic, including search and overbooking prevention:



```bash

cd gv-rooms

mvn test

```



Stop the Docker containers before running tests, so the test run does not register with Eureka.

