---
geometry: margin=1in
---
# Project Design Documentation

## Team Information
* Team name: 4D
* Team members
  * Emily Santillanes
  * Leah Contento
  * Cristina Peniston
  * Ian Brisco
  * Ryan McGuirk

## Executive Summary

### Purpose


Our project is a web page for a local food pantry. There is a manager who gets requests from the public of whats food they need and they add them to the list of needs to be fulfilled. There are also multiple helpers who buy the food that is needed.

### Glossary and Acronyms

| Term | Definition              |
|------|-------------------------|
| SPA  | Single Page Application |
| DAO  | Data Access Object      |
| MVP  | Minimum Viable Product  |


## Requirements


### Definition of MVP

There are 2 types of users, admin and helpers. Admins can add, remove, and edit needs in the cupboard. 
Helpers can add and remove needs from their basket, as well as check out basket.
Both types of users can search needs and see the list of needs. They can also log in and out of the system with their usernames.


### MVP Features

 **Authentication** 

 - A user can log in and out of the system
 - The manager uses the 'admin' username
 - Helpers use the 'user#' username, where the # is their specific number
 - Persistence of the basket


  **Manager Privilege**

 - Add, remove, and edit needs in cupboard

 **Helper Privilege** 

 - Add and remove needs from basket
 - Checkout basket

 **Universal Functionality** 

 - Search needs
 - See list of needs in cupboard

### Enhancements

 **Priority Needs** 

 - Sorts the needs list by lowest quantity and cost

 **Previous Needs** 

 - Itemized list of needs from previous checkout
 - Displays on the side of the users current basket


## Application Domain

This section describes the application domain.

![Domain Model](DomainModel-Team.png)

This domain model repesents our food pantry. There are helpers who can edit and checkout their baskets.
They can also search the needs and see them in the cupboard. Managers and edit needs in the cupboard but they
can not see the baskets. 


## Architecture and Design

This section describes the application architecture.

### Summary

The following Tiers/Layers model shows a high-level view of the webapp's architecture. 

![The Tiers & Layers of the Architecture](MVV%20Tiers%20Architecture.png)

The web application, is built using the Model–View–ViewModel (MVVM) architecture pattern. 

The Model stores the application data objects including any functionality to provide persistance. 

The View is the client-side SPA built with Angular utilizing HTML, CSS and TypeScript. The ViewModel provides RESTful APIs to the client (View) as well as any logic required to manipulate the data objects from the Model.

Both the ViewModel and Model are built using Java and Spring Framework. The system employs role-based authentication in order to reserve permissions as well as UI elements for specific users. The established client UI (view) communicates with the various controller classes (view-model) which employ the logical processing of their respective models.





### Page Flow Diagram

![Page Flow Diagram](Flowchart.png)
The page flow diagram is a visual representation of the structure and navigation of the application's user interface. It outlines how different pages or screens are connected and how the `user` will move through the system. Green shapes signify elements of a page or the page itself. Blue shapes represent processes that occur between elements. Diamonds show a decision that is being made to influence the system.
### View Tier

When a `user` is on the needs page, they can click the add to basket button to put their selected need from the cupboard into their basket. When the add button is pressed, it calls addToBasket in `need.component.ts` which then calls addToBasket in the basket service. This calls addNeedToBasket in the `basketController` which then uses addNeedToBasket in the `userFileDAO`. The addNeedToBasket function in `User.java` has a parameter for the need's id which is gotten from the `Need.jason` file using need.getID(). Need returns the id to `User` which adds the need to the basket with the id and returns the result to `basketController`. The controller returns a response entity to the basket service which is HttpStatus.OK if adding the need is successful.Then, the basket service returns an observable to the need component and the user is navigated to their basket where the added need will be visible.
![AddNeedToBasket Diagram](AddNeedToBasket.drawio.png)

The `user` navigates to the needs page where ngOnInit will be called in the `need` component. Then, the `need` component calls getNeeds in the needs service which calls get needs in the `cupboardController` and then getNeeds in the `CupboardFileDAO`. The `CupboardFileDAO` returns a needArrayList to the `cupboardController` which then returns a response entity to the need service. The response entity returned has a type of list of needs. Then, the need service returns an observable to the need component which returns needs back to the router. The list of needs is then parsed through using a for loop in the html file and each need is put into a list item element.
![ViewNeedsList Diagram](ViewNeedsList.drawio.png)


### ViewModel Tier

The viewmodel tier contains the `cupboardController`, `needService`, `loginController`.
The `cupboardController` is used to handle the `CupboardDAO`. It provides methods to get, delete, search, create, and update needs. 
The need service returns observables for each action that can be done to a need. LoginController uses an instance of AuthService 
to log in a user and MessageService pushes a message, so we can see what is happening in the app when it is open.


![Replace with your ViewModel Tier class diagram 1, etc.](Screenshot 2024-11-26 150110.png)


The UML class diagram represents a system with several components in the **viewmodel tier** that handle user authentication and needs management. The **CupboardController** is responsible for CRUD operations on needs, interacting with the **CupboardDAO** to fetch, create, update, and delete needs. It also works with the **NeedService**, which exposes these operations through **observables** for asynchronous, reactive data handling. The **NeedService** provides methods like `getNeedsObservable()`, `deleteNeedObservable()`, and `createNeedObservable()`, enabling real-time updates to the UI.

The **LoginController** handles user authentication by interacting with the **AuthService** to validate user credentials and log users into the system. The **AuthService** is responsible for managing the authentication logic and user access. The **CupboardDAO** serves as the data access layer, providing methods like `fetchNeeds()`, `deleteNeed()`, and `updateNeed()` to manage data storage and retrieval.


The Need file represents a need which can be put in the need cupboard and selected by helpers to be put in their baskets. 
The AuthService file contains a tree map which users are put into and can be searched for by their session key 



This tier of the architecture manages the data. It provides a class for a need object which we can use instances 
of in our needs cupboard. There is also an auth service class to have a map of users which is useful for logging into 
the application

Need represents a need that will be used by the nonprofit organization. AuthService represents a list of the users
(both the helpers and the admins) and their usernames and session id by placing them in a tree map.

> _At appropriate places as part of this narrative provide **one** or more updated and **properly labeled**
> static models (UML class diagrams) with some details such as associations (connections) between classes, and critical attributes and methods. (**Be sure** to revisit the Static **UML Review Sheet** to ensure your class diagrams are using correct format and syntax.)_
> 
![Replace with your Model Tier class diagram 1, etc.](model-placeholder.png)

We did not get to this

## OO Design Principles

Single responsibility - All methods inside our implementations have a single responsibility. No method allows for two things to change for different causes. We must be careful in the future to not let this principle be broken.

Open/Closed - All methods inside our implementations follow the open-closed principle. All methods have a way to add new fields to data structures it contains and also doesn’t allow access to its data publicly without getting it through a copy through a method. In the future we must be careful to not let our data be publically accessible for security reasons.

Pure fabrication- is a software design principle where a class or component is created not to represent a domain concept, but to improve cohesion and reduce coupling. This approach helps encapsulate behaviors that don’t fit existing domain objects, enhancing code organization and maintainability. For example, a utility class for logging is a form of pure fabrication, serving a functional role without being tied to the domain.
This is not something we have implemented yet.

Controller- facilitates a separation of concerns between the UI tier and other system tiers. In simpler systems, it may consist of a single object that manages all system operations. However, in more complex systems, it often involves multiple objects from different classes, each responsible for a specific set of closely related operations. In the project, the Spring Controller classes, such as CupboardController, fulfill the functions of the GRASP Controller.

Law of Demeter - Addresses unintended coupling in the system(prevents classes from talking to strangers and friends of friends). Our code will have methods to get information from something far away, which will reduce coupling and prevent exposure of where we are getting the information from

Dependency Injection/Inversion - cupboardDAO is injected into CupboardController using the contructor to provide looser coupling between dependent entities. Setters use dependency injection for the same reason.

Single responsibility - It is a principle that is part of the SOLID group. It states that each class should only have one focused job. In our design, it’s applied through our multiple small methods. Each method does something different in relation to the needs, committing to its small and single-purpose job.


## Static Code Analysis/Future Design Improvements
We were unable to keep the static code analysis open and running long enough to be able to do a full report.
Here is an image that was taken when it was running.
![Sonnar Scanner](sonnar.png)

## Testing

### Acceptance Testing

- Sprint 4
  - All 12 user stories pass
  - 22 acceptance criteria are met



### Unit Testing and Code Coverage


Our team worked really hard to get good code coverage. Our main goal was to get over 90%.
We made this goal because we could get most classes to 100% coverage, but there were some 
we were unable to fully cover.


![controller](Controller_Coverage.png)
![persistence](Persistence_Coverage.png)
![Model](Model_Coverage.png)

## Ongoing Rationale

(2024/09/28), Sprint 1: Members Leah, Ryan and Emily joined a huddle in slack for 1h 2m to discuss implementation of our user stories for sprint 1. During the meeting, whether or not it was necessary to implement cupboardFileDAO was assessed, but we ended up reaching out to the professor for an answer.**_

(2024/09/30), Sprint 1: All members joined a huddle for 3hr 10m to complete the cupboardFileDAO and prepare for the Sprint 1 Demo**_

(2024/10/01), Sprint 2: Had a scrum meeting to complete planning poker for sprint 2 planning. Decided to assign point 
values according to difficulty of similar methods in sprint 1. Introduced some ideas of what the UI should look like; 
most ideas were similar to online shopping sites, but with needs

(2024/10/20), Sprint 2: Leah, Emily, Ryan and Cris had a huddle in slack to start constructing our ui. Assigned user 
stories from the sprint backlog to each member

(2024/10/21), Sprint 2: Cris, Ryan, Leah and Emily met in a huddle in slack for 54 minutes to discuss login and what 
else needed to be implemented for the sprint demo

(2024/10/23), Sprint 2: All members met in a huddle in slack to finish coding and work out errors; we also completed 
some of the smaller assignments

(2024/11/06), Sprint 3: Most members met in a huddle in slack to discuss how to finish implementing the basket

(2024/11/11), Sprint 3: All members met in a huddle in slack to finish coding and compile everything we did

(2024/11/13), Sprint 4: Leah, Emily, Cris and Ryan met in a huddle and went through trello and split up sprint 4.
We finalised the enhancements and what else needs to be completed.

(2024/11/21) Sprint 4: Leah, Emily, Cris and Ryan met in person and Ian was on slack.
We talked about the progress we made a discussed how we will do the demo.