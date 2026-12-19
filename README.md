# Lead Operation
  Used Tools and applications for this project
  
    Oracle Application Framework
    Java code For Controller
    PL/SQL
    SQL for table and select queries


There are 3 types of user.
    1. Leads(Even employee manager called lead here)
    2. Directors
    3. CEO

For Now, we call them user.


`````
Oracle Home
  Login  ITSADMIN
  pwd    

    Resp
      ITS_A

      ITS_B

      ITS_Operation Lead

        ITS Lead Home Page    OA.jsp/page=/xxits/oracle/apps/xxitscust/lead/webui/HomePG&p_mode=L

        function
        code
        meaning
        descr
        web html  
        sswa jsp function

        ITS Lead Approver1    OA.jsp/page=/xxits/oracle/apps/xxitscust/lead/webui/HomePG&p_mode=A1
        ITS Lead Approver2    OA.jsp/page=/xxits/oracle/apps/xxitscust/lead/webui/HomePG&p_mode=A2


          Lookup
            ITS_OPERATION_LEAD_APPROVERS
              A1    Sujeetha      SUJEETHA_ITS
              A2    Ranjith        ITS_RANJITH_S

          LEAD
          Appr1
          Appr2

            Login page
              username    ITS_RANJITH_S    --> Approver2
              pwd        pwd


                  dashboard

                  DASHABORDCO

                    PROCEDURE 
                    {
                      p_mode = pc.gp("p_mode");

					AS
					begin
                      if mode = L

                        lead
                      else if mode = A1
                        A1
                      else if mode = A2
                        A2
                      else
                        error
					end
                    }

                    PFR

                  pending with approver 2 related datas
                    PENDING RECORDS

                    APPROVED 
                    REJECTED
`````



## 1.User Login
  User login Using Their existing User name and password.
  They are existing Employees with username, email and password given by Company

  ### Validation part of Login page
  We need to get usename and password in item field
  and pass it as parameter to PL/SQL for validation
  with username matching, password correct or not 
  and verify email if they are using company email or not

```
Oracle Home

  Login  ITSADMIN
  pwd    
```
  While Login, we also need to identify if they are lead or Director or CEO.
  if lead login, it shoould display their profile in employee dashboard and their team dashboard and their manager dashboard(Who is lead for them.Lead have lead too). They come here(performance, lead weekly review, 1 to 1 monthly call and ect) and create a data and when they submit. it's status should be approval pending for director to review it and approve it.

  If director login, It should display their profile in employee, team member in team dash and thier lead(which would be default CEO). Under their Emp dashboard. there will be Action Workflow table which have data have submitted by lead. Director clicks(suppose it is "one to one" page data) and it should redirect to that one to one search page with create button disabled. they click view Icon in the Right side of the table column and it direct to create page. but it becomes Read only fields and Only Approve, Reject button enabled. they read and decide whether to approve it or reject.
  
  If approved it. ceo login, it shoould display his profile in employee dashboard and under the dashboard, there will be action worflow table. which have data have submitted by lead. Director clicks(suppose it is "one to one" page data) and it should redirect to that one to one search page with create button disabled. they click view Icon in the Right side of the table column and it direct to create page. but it becomes Read only fields and Only Approve, Reject button enabled. they read and decide whether to approve it or reject. 


```

CREATE OR REPLACE PACKAGE BODY XXITS_LEAD_REVIEW_VALIDATION_PKG
AS

    PROCEDURE REVIEW_VALIDATION
    (
        P_ACTION_TYPE           IN VARCHAR2,
        P_EMP_ID                IN NUMBER,
        P_MANAGER_ID            IN NUMBER,
        P_REVIEW_MONTH          IN VARCHAR2,
        P_WEEK                  IN VARCHAR2,
        P_REVIEW_DATE           IN DATE,
        P_WEEKLY_CALL_AGENDA    IN VARCHAR2,
        P_DELIVERY_COMPLETED    IN VARCHAR2,
        P_TEAM_ACHIEVEMENTS     IN VARCHAR2,
        P_WEEKLY_CALL_STATUS    IN VARCHAR2,
        P_WHAT_WAS_LEARNED      IN VARCHAR2,
        P_TEAM_RISK_REGISTER    IN VARCHAR2,
        P_CONCERNS              IN VARCHAR2,
        P_LEAD_ACTION           IN VARCHAR2,
        P_ACTION_OWNER          IN VARCHAR2,
        RETURNCODE              OUT NUMBER,
        RETURNMESSAGE           OUT VARCHAR2
    )
    AS
        LD_REVIEW_DATE DATE;
        LV_WEEK        VARCHAR2(10);
        LN_COUNT       NUMBER;

    BEGIN

        ------------------------------------------------
        -- BASIC VALIDATIONS (SAVE AND SUBMIT)
        ------------------------------------------------

        IF P_EMP_ID IS NULL THEN

            RETURNCODE := 0;
            RETURNMESSAGE := 'Employee is required';
            RETURN;

        END IF;

        IF P_MANAGER_ID IS NULL THEN

            RETURNCODE := 0;
            RETURNMESSAGE := 'Manager is required';
            RETURN;

        END IF;

        IF P_REVIEW_MONTH IS NULL THEN

            RETURNCODE := 0;
            RETURNMESSAGE := 'Month is required';
            RETURN;

        END IF;

        IF P_WEEK IS NULL THEN

            RETURNCODE := 0;
            RETURNMESSAGE := 'Week is required';
            RETURN;

        END IF;

        IF P_REVIEW_DATE IS NULL THEN

            RETURNCODE := 0;
            RETURNMESSAGE := 'Review Date is required';
            RETURN;

        END IF;

        IF P_WEEKLY_CALL_AGENDA IS NULL THEN

            RETURNCODE := 0;
            RETURNMESSAGE := 'Weekly Call Agenda is required';
            RETURN;

        END IF;

        IF P_ACTION_OWNER IS NULL THEN

            RETURNCODE := 0;
            RETURNMESSAGE := 'Action Owner is required';
            RETURN;

        END IF;


        ------------------------------------------------
        -- MONTH VALIDATION
        ------------------------------------------------

        SELECT COUNT(*)
        INTO LN_COUNT
        FROM XXITS_O_OJT_LEAD_MONTH_V
        WHERE LOOKUPCODE = UPPER(TRIM(P_REVIEW_MONTH));

        IF LN_COUNT = 0 THEN

            RETURNCODE := 0;
            RETURNMESSAGE := 'Invalid Review Month';
            RETURN;

        END IF;


        ------------------------------------------------
        -- WEEK VALIDATION
        ------------------------------------------------

        SELECT COUNT(*)
        INTO LN_COUNT
        FROM XXITS_O_OJT_LEAD_WEEK_V
        WHERE LOOKUPCODE = UPPER(TRIM(P_WEEK));

        IF LN_COUNT = 0 THEN

            RETURNCODE := 0;
            RETURNMESSAGE := 'Invalid Review Week';
            RETURN;

        END IF;


        ------------------------------------------------
        -- MONTH AND DATE VALIDATION
        ------------------------------------------------

        LD_REVIEW_DATE := P_REVIEW_DATE;

        IF UPPER(TRIM(P_REVIEW_MONTH)) <>
           UPPER(TO_CHAR(LD_REVIEW_DATE, 'MON','NLS_DATE_LANGUAGE=ENGLISH')) THEN

            RETURNCODE := 0;
            RETURNMESSAGE :=
                'Selected Month does not match Review Date';

            RETURN;

        END IF;


        ------------------------------------------------
        -- WEEK AND DATE VALIDATION
        -- WK1 = 1 to 7
        -- WK2 = 8 to 14
        -- WK3 = 15 to 21
        -- WK4 = 22 to 31
        ------------------------------------------------

        LV_WEEK := 'WK' || CEIL(TO_NUMBER(TO_CHAR(LD_REVIEW_DATE, 'DD')) / 7);

        IF UPPER(TRIM(P_WEEK)) <> LV_WEEK THEN

            RETURNCODE := 0;
            RETURNMESSAGE :=
                'Selected Week does not match Review Date';

            RETURN;

        END IF;


        ------------------------------------------------
        -- SUBMIT VALIDATIONS
        ------------------------------------------------

        IF UPPER(P_ACTION_TYPE) = 'SUBMIT' THEN

            IF P_WEEKLY_CALL_STATUS IS NULL THEN

                RETURNCODE := 0;
                RETURNMESSAGE := 'Weekly Call Status is required';
                RETURN;

            END IF;

            IF P_DELIVERY_COMPLETED IS NULL THEN

                RETURNCODE := 0;
                RETURNMESSAGE := 'Delivery Completed is required';
                RETURN;

            END IF;

            IF P_TEAM_ACHIEVEMENTS IS NULL THEN

                RETURNCODE := 0;
                RETURNMESSAGE := 'Team Achievements is required';
                RETURN;

            END IF;

            IF P_WHAT_WAS_LEARNED IS NULL THEN

                RETURNCODE := 0;
                RETURNMESSAGE := 'What Was Learned is required';
                RETURN;

            END IF;

            IF P_TEAM_RISK_REGISTER IS NULL THEN

                RETURNCODE := 0;
                RETURNMESSAGE := 'Team Risk Register is required';
                RETURN;

            END IF;

            IF P_CONCERNS IS NULL THEN

                RETURNCODE := 0;
                RETURNMESSAGE := 'Concerns is required';
                RETURN;

            END IF;

            IF P_LEAD_ACTION IS NULL THEN

                RETURNCODE := 0;
                RETURNMESSAGE :=
                    'Lead Action for Concerns is required';

                RETURN;

            END IF;

        END IF;


        ------------------------------------------------
        -- SUCCESS
        ------------------------------------------------

        RETURNCODE := 1;
        RETURNMESSAGE := 'Lead Weekly Review Validation Successful';

    EXCEPTION

        WHEN OTHERS THEN

            RETURNCODE := 0;
            RETURNMESSAGE :=
                'Lead Weekly Review Validation Error: ' || SQLERRM;

    END REVIEW_VALIDATION;

END XXITS_LEAD_REVIEW_VALIDATION_PKG;
/

```


** Need Code for that in employee controller **



