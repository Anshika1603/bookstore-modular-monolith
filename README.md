# Spring Modulith – Modular Monolith Example

### Approach

* Used @ApplicationModule to define modules.

* Restricted inventory to depend only on orders.

* Moved OrderValidator to orders.internal.

* Exposed OrderValidation as public API.

* Used package-private visibility for internal implementation.

* Verified architecture using ApplicationModules.verify().

### How to Run

mvn clean install