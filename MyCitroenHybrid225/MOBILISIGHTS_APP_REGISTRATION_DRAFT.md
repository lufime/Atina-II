# Mobilisights B2C application registration — draft

This document prepares the application description for the official Stellantis Accessing Party for End-Users API (former Groupe PSA brands). It is a draft only; no request has been submitted and no API credentials have been issued.

## Application description

**Application name:** MyCitroën Hybrid 225  
**Concept:** An independent Android application for owners of compatible Stellantis connected vehicles. The first target vehicle is a 2021 Citroën C5 Aircross Hybrid 225. The architecture is intended to support Citroën, Peugeot, DS, Opel and Vauxhall where the API and vehicle capabilities permit.

**Purpose and requested data:**
- Vehicle identity and supported capabilities.
- Available telemetry and vehicle status.
- Battery state of charge and electric range, if produced and exposed for the vehicle.
- Fuel level/range and odometer, if available.
- Charging status and charging history, if available.
- Trip history and trip efficiency/consumption, if available.
- Maintenance and vehicle alerts, if available.
- Vehicle position only if explicitly supported and consented to.

**Remote capabilities (separate approval and only if supported):**
- Charging control.
- Preconditioning/climate control.
- Door locking status and lock command.
- Lights/horn only if justified and approved.

Remote commands must be individually enabled only when the corresponding API scope, vehicle capability and service entitlement are present. The app will request explicit confirmation for every command and will display the result returned by the service.

**Estimated API requests per month:** [TO BE CONFIRMED]  
**Developer / company name:** [TO BE PROVIDED]  
**Contact name and email:** [TO BE PROVIDED]  
**Expected users / vehicles:** [TO BE ESTIMATED]

## Registration requirements from Stellantis documentation

The application registration request should include:
- Application name and concept.
- Developer or company name and contact email.
- Estimated number of requests per month.
- List of vehicle data required by the application.

If approved, Mobilisights registers the application and provides an MZP/login identifier, then requests a Certificate Signing Request (CSR). The documented process subsequently issues application credentials and certificates. The private key must be protected and must not be committed to this repository.

## Implementation constraints

- Use the official OAuth 2.0 Authorization Code flow and the end-user consent screen.
- Do not ask the user to enter or share their Stellantis password, SMS code or account PIN in this app.
- Do not reuse credentials, client secrets, private keys or tokens from the Home Assistant community integration.
- Keep secrets out of source control; use a secure backend or platform-approved secret storage once the official registration process defines the requirements.
- Treat every telemetry field as optional. A value is available only if the API exposes it, the vehicle produces it, the service uploads it and the user authorizes the required scope.
- Do not assume remote commands are available in Portugal or for this particular vehicle until verified with Mobilisights and the vehicle capability response.

## Official documentation

- B2C API overview: https://developer.groupe-psa.io/webapi/b2c/overview/about/
- App registration: https://developer.groupe-psa.io/webapi/b2c/quickstart/app-registration/
- End-user enrollment: https://developer.groupe-psa.io/webapi/b2c/quickstart/enroll-users/
- Data availability and scopes: https://developer.groupe-psa.io/webapi/b2c/quickstart/data-availability-scopes/

**Status:** Preparation only. No registration request, OAuth enrollment, vehicle connection or remote command has been performed.
