## Peer Review

A teammate reviewed the project documentation and the updated application, including the setup instructions, REST API endpoints, web interface, and security configuration.

**Feedback received:**

- An unrelated Java code snippet was found in the README and needed to be removed.
- The Postman instructions needed to explain authentication and CSRF protection after adding Spring Security.
- The README did not document the Viewer and Admin practice accounts or their environment variables.
- Instructions for accessing the login page and device management page were missing.

**Changes made based on the feedback:**

- Removed the unrelated Java code snippet.
- Updated the API testing instructions to include authentication, role-based permissions, and CSRF protection.
- Added documentation for the practice accounts and their configuration.
- Added instructions for accessing the web pages and explained the permissions available to Viewer and Admin users.