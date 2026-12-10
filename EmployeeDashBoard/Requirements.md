THis is needed field columns for employee dashboard




Yes! These tables fill several gaps we identified earlier. In fact, you have found most of the data sources needed for the Employee Dashboard. The key is to connect them correctly instead of adding duplicate columns to XXITS_EMP_DET_T.
````
Let's map them.
1. Updated dashboard field mapping
Dashboard field	Source table	Column / approach	Availability
Employee Name	XXITS_EMP_DET_T	NAME	Available
Profile Picture	XXITS_EMP_DET_T	PROFILE_IMAGE	Available
Designation	XXITS_ARUVI_ROLE_T	ROLE using ROLE_ID	Join required
Department	Employee / Role table	DPT_ID, department lookup needed	Lookup needed
Manager	Employee table	ASSIGN_MANAGER or another manager column	Confirm mapping
Date of Joining	XXITS_EMP_DET_T	DATE_OF_JOINING	Available
Experience in Years	Employee table	Calculate from DATE_OF_JOINING	Derived
Experience in Months	Employee table	Calculate from DATE_OF_JOINING	Derived
Oracle EBS	Skills tables	Skill mapping required	Join required
Oracle Fusion	Skills tables	Skill mapping required	Join required
OAF	Skills tables	Skill mapping required	Join required
Workflow	Skills tables	Skill mapping required	Join required
In Project	Assignment table	Employee's active project assignment	Derivable
Dual Project	Assignment table	Count of active project assignments	Derivable
Shadow Project	Assignment / Project table	Depends on project type or allocation classification	Confirm values
Billable	No explicit field found	Need another source or new field	Missing
Promotion Ready	No explicit field found	Possibly appraisal/performance table	Missing
Remarks	No clear matching field	Possibly appraisal/performance table	Missing
````
2. How the tables connect
XXITS_EMP_DET_T

Employee master

EMP_ID, ROLE_ID, DPT_ID, SKILL_ID, SKILL_RATE

ROLE_ID

XXITS_ARUVI_ROLE_T

Designation / role master

ROLE_ID, ROLE


XXITS_ARUVI_ASSIGN_T

Employee project assignments

EMP_ID, PROJECT_REF_NO, ALLOCATION, E_STATUS

PROJECT_REF_NO

XXITS_ARUVI_PROJECT_T

Project master

PROJECT_REF_NO, PROJECT_NAME, PROJECT_TYPE, STATUS


XXITS_ARV_SKILLS_MASTER_T

Skill master

SKILL_ID, SKILL, DESCRIPTION

Potential relationship through the employee's SKILL_ID. The actual storage format still needs verification.

This is a logical relationship diagram based on the columns you shared, not a confirmed database constraint diagram.
3. What we can derive from the assignment table
This is particularly useful for your dashboard.
In Project
Check whether the employee has at least one current project assignment.

Possible logic:
SELECT COUNT(*)
FROM xxits_aruvi_assign_t
WHERE emp_id = :P_EMP_ID
  AND e_status = 'Active';


The actual active status value must be confirmed from your data.
Dual Project
Count the employee's active assignments.
SELECT COUNT(*)
FROM xxits_aruvi_assign_t
WHERE emp_id = :P_EMP_ID
  AND e_status = 'Active';


If the count is greater than one, the employee has multiple active assignments.

However, multiple assignments do not automatically mean the business considers the employee to be on a dual project. Confirm that rule with your team.
Shadow Project
Your project master has:
PROJECT_TYPE


This could identify shadow projects if your team uses a project type such as SHADOW.

We need to inspect the actual values before implementing this.
Billable
Your assignment table contains:
ALLOCATION


This tells us the allocation value, but it does not establish whether the employee is billable.

Don't treat allocation percentage as billable status. They are different business concepts.
4. Skills: one important thing to investigate
Your employee table has:
SKILL_ID  VARCHAR2(100)
SKILL_RATE VARCHAR2(100)


And your skills master has:
SKILL_ID NUMBER
SKILL     VARCHAR2(240)


This suggests a possible relationship:

XXITS_EMP_DET_T.SKILL_ID → XXITS_ARV_SKILLS_MASTER_T.SKILL_ID

But we need to know how multiple skills are stored.

For example, is the employee data stored like this?
EMP_ID	SKILL_ID	SKILL_RATE
101	1,2,3,4	4,3,5,4

Or does each employee have only one skill ID?

If multiple IDs are stored as comma-separated values, that is a different data model from one row per employee per skill.

Also, the table name is XXITS_ARV_SKILLS_MASTER_T, while the other tables use ARUVI. Verify that this spelling is intentional.
5. What is still missing?
Based on the structures you shared, these are the remaining questions:
Field	What you need to find
Department	Department master table
Manager	Confirm which manager column represents reporting manager
Billable	Billable field in another table or a new column
Promotion Ready	Existing appraisal/performance data source
Remarks	Existing employee appraisal or performance remarks source
Shadow Project	Actual project type or assignment classification values

6. Three things I want you to check in SQL Developer
Run these queries and share the outputs.

A. Check available skill records
SELECT *
FROM xxits_arv_skills_master_t;


B. Check project types and statuses
SELECT DISTINCT project_type, status
FROM xxits_aruvi_project_t;


C. Check assignment statuses and allocation values
SELECT DISTINCT e_status, allocation
FROM xxits_aruvi_assign_t;


Also, run this to see how employee skill IDs are stored:
SELECT emp_id, name, skill_id, skill_rate
FROM xxits_emp_det_t
WHERE skill_id IS NOT NULL;


Once we have those results, we can design the Employee Dashboard VO with the correct joins and calculated fields, without unnecessarily modifying your employee master table.
