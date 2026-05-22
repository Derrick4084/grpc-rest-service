# Microservices Platform

## Overview

This repository contains a distributed microservices platform built with Spring Boot, gRPC, Apache Kafka, and AWS cloud services.

The system exposes HTTP REST APIs through a Spring Boot gateway/controller application, while backend service-to-service communication is handled using gRPC.

All production services are containerized and deployed on AWS Fargate for scalability and simplified infrastructure management.

---

# System Architecture

## Core Technologies

* Java
* Spring Boot
* gRPC
* Apache Kafka
* AWS ECS Fargate
* AWS MSK
* AWS DocumentDB
* AWS RDS for Postgres
* Docker
* Maven

# Architecture Overview
## API Layer

This application exposes REST endpoints through a Spring Boot controller application.

Responsibilities include:

* Handling incoming HTTP requests
* Request validation
* Authentication and authorization
* Delegating business operations to backend services through gRPC
* Returning API responses to clients

# Error Handling

The platform includes:

* Global exception handling
* gRPC status-based responses

# Local Development

## Prerequisites

Install the following:

* Java 21+
* Maven
* Docker

