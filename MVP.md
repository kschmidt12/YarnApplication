# Minimum Viable Product (MVP)

## Problem Statement

As someone who enjoys crocheting, I have accumulated a large
amount of yarn. It can be difficult to keep track of how much
yarn I have, what hook size is needed, and whether I have
enough yarn to complete a project.

The Yarn Stash application was created to provide a central
location for managing yarn inventory, organizing projects,
and finding new project ideas for crochet, knitting and
other yarn crafts.

## Original Project Goals

- Provide a secure application for managing a personal yarn inventory.
- Allow users to record yarn information, including color,
  material, weight, quantity, hook size and purchase location.
- Allow users to manage their yarn inventory.
- Explore AI-assisted project suggestions based on available yarn.
- Ensure each user's yarn inventory remains private.

## Completed Functionality

- User registration and authentication through AWS Cognito.
- Full CRUD functionality for yarn inventory.
- Full CRUD functionality for projects.
- Ability to associate multiple yarn records with a project.
- Project progress tracking.
- Ability to save pattern URLs.
- Crochet pattern searches using the Tavily API.
- Ability to add projects directly from API search results.
- Personalized user dashboard.
- Authenticated REST API endpoints.
- Server-side validation and ownership verification.

## Changes in Project Scope

Throughout development, the application expanded beyond
the original project pitch to include project management,
project progress tracking, yarn associations and REST API
functionality.

A dedicated yarn material field was not implemented.
The possibility of sharing projects between users was
also explored in the original pitch but was not implemented,
as the focus remained on private inventory and project management.

## Future Enhancements

- Add a dedicated yarn material field.
- Allow users to upload photos of yarn and completed projects.
- Allow users to optionally share completed projects.
- Expand pattern search and filtering options.
- Allow searches for knitting or other yarn arts. 