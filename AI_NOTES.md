# AI Usage Notes

## AI-assisted work

I used ChatGPT during development to:

- Plan the overall Spring Boot project structure.
- Generate an initial implementation of the model, repository, service, and controller classes.
- Assist with adding request validation and global exception handling.
- Help create JUnit test cases.
- Assist in preparing the README and this AI_NOTES document.

## What I validated and changed

I reviewed all AI-generated code before using it.

I made the following changes and validations:

- Verified every REST endpoint using Swagger UI and Postman.
- Fixed compilation errors and method mismatches during development.
- Updated the controller to return appropriate HTTP status codes using `ResponseEntity`.
- Added validation annotations and confirmed invalid requests returned meaningful error messages.
- Ran all JUnit tests and confirmed they passed successfully.
- Added Swagger/OpenAPI support and verified the generated API documentation.

## AI suggestions not used

Some AI suggestions included additional features such as database integration, search functionality, and more complex persistence logic.

