# Bookstore Modular Monolith (Spring Modulith)

## Overview
This project demonstrates a modular monolith architecture using Spring Modulith.

## Modules

- orders
- inventory

## Key Design Decisions

- Used @ApplicationModule to define module boundaries
- Kept orders.internal hidden
- Exposed OrderValidation interface as public API
- Used ApplicationModules.verify() to enforce architecture

## How to Run

mvn clean install
