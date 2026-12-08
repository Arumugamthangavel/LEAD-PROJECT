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
  if lead login, it shoould display their profile in employee dashboard and their team dashboard and their manager dashboard(Who is lead for them.Lead have lead too)
  If director login, It should display their profile in employee, team member in team dash and thier lead(which would be default CEO)
  If ceo login, he can see everyone. but, we have to make best UI design for him. 


** Need Code for that in employee controller **



