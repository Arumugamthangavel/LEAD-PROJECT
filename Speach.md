# OPERATION LEAD
## Leadership Execution Accountability & Development
**Project Status Review | 11 December 2026**

### 1. Opening and Project Introduction

Good morning, everyone.

Today, we are here to present the progress of our project, **OPERATION LEAD**, which stands for Leadership Execution Accountability and Development.

The main objective of this project is to develop a centralized application that helps the organization manage and monitor various employee and leadership-related activities.

This includes employee information, performance, attendance, learning and development, recognition, appraisals, promotions, project details, risks and escalations.

The idea behind this application is to bring these different activities into a single platform, making information more accessible and helping management improve visibility, accountability and decision-making.

We are developing this application using Oracle Application Framework, integrated with the Oracle E-Business Suite environment.

### 2. Requirement Understanding and Analysis

Before starting the development, our team focused on understanding the Business Requirements Document.

We went through the requirements of each module and identified the expected functionalities, page fields, validations, dropdowns, List of Values, button actions and navigation flows.

We also studied how different users would interact with the application based on their responsibilities and organizational hierarchy.

After understanding the requirements, we divided the application into different functional modules and allocated development responsibilities among the team members.

We also started establishing a common application structure to ensure consistency in the user interface, navigation and overall development approach across the team.

### 3. Application Design and Development Progress

Moving on to the development progress, our team has started translating the identified requirements into actual OAF page structures.

Initially, we focused on the overall application flow, particularly how users would enter the application and navigate to their respective dashboards and functional modules.

We worked on the Login Page design, with the latest agreed interface containing two fields: Username and Password.

We also started working on the Employee Dashboard and Manager Dashboard layouts, focusing on presenting employee-level and team-level information in a structured manner.

Coming to the Lead Weekly Review module, we have established the Search Page structure, which supports displaying and searching existing records. We have also developed the initial Create Page structure and are continuing with its UI refinements and navigation between the Search and Create Pages.

Similarly, the One-to-One Monthly Call module is currently undergoing its page design and development.

Alongside these activities, we have explored custom XSS styling to improve the appearance of our OAF pages, including headers, navigation menus, tables, buttons and dashboard sections.

Our objective is to maintain a consistent user experience across all the modules developed by different team members.

### 4. Team Activity and Time Tracker

Apart from application development, we are also maintaining a common team Time Tracker.

This helps us record daily activities, working hours, holidays and attendance-related information.

It provides a common reference for understanding what each team member is working on, tracking daily progress and identifying pending activities.

We consider this an important part of maintaining transparency and accountability throughout the project.

### 5. Current Development Direction

As we progress, our focus is gradually moving from understanding requirements and designing pages towards implementing the actual business functionality.

One important area we have been discussing is role-based access and the approval workflow.

The application needs to support different organizational roles, including Employees, Leads, Directors and the CEO.

Each role should have access to information and actions based on its position in the organizational hierarchy.

For example, employees should be able to view their own information, while Leads should be able to access their own information and the information of employees reporting to them.

We have also further understood the requirement for a multi-level approval process.

When a Lead submits a record, it should move to the first-level approver, which is the Director. Once approved, it should move to the second-level approver, which is the CEO.

The respective approvers should be able to review the submitted information and either approve or reject it.

We are currently working towards translating this workflow understanding into the application's technical design and implementation.

This is an important part of the project because the application should not only display information but also support the organization's actual management and approval processes.

### 6. Pending Activities and Remaining Work

Coming to the remaining work, there are several important areas that we need to complete before delivery.

**First, database integration and backend development.**

We need to complete the required View Objects, Entity Objects and Application Modules and establish proper connectivity between the OAF pages and the database.

**Second, business validations and functionality.**

We need to implement the required field validations, dropdowns, List of Values, date validations and backend validation procedures according to the BRD.

**Third, CRUD operations.**

We need to complete and verify the Create, Search, View and Update functionalities across the respective modules, along with other applicable operations.

**Fourth, role-based access and approval workflow.**

We need to implement the access restrictions for different organizational roles and ensure that the approval process works correctly from Lead submission through Director review and final CEO approval.

**Finally, integration and testing.**

Once the individual modules are functionally ready, we need to integrate them, verify page navigation, test the business scenarios and validate the application against the original requirements.

We also need to resolve any issues identified during testing and prepare the application for final reviewer validation.

### 7. Next Steps and Closing

Our immediate priority is to complete the ongoing page designs and navigation flows while progressing with backend implementation.

Following that, we will focus on completing the module-level functionalities, integrating the different modules and performing systematic testing.

We understand that the success of this project is not simply about developing individual OAF pages.

The actual objective is to deliver a centralized, consistent and functional application that addresses the organization's leadership and employee management requirements.

We are progressing towards that objective, and we will continue improving the application based on the requirements and feedback received.

That concludes our project progress presentation.

Thank you for your time and attention. We are happy to receive your feedback and suggestions.
