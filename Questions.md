responsibility
--User
---menu


transient VO


```
PreparedStatement ps = "select user_name from emp_table"
						" where user_name = '" + userName  + "' and password = '" +  password+"'"
ResultSet rs = null;

rs = ps.executeQuery();

if(rs.next())
{
	sop
}
else
{
	throw new OAExcpetion("invalid user",OAExcpetion.ERROR)
}
```
