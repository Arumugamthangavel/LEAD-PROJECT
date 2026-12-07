
import java.sql.CallableStatement;
import java.sql.Types;

import oracle.apps.fnd.framework.server.OADBTransaction;

public String validateWeeklyReview(
    String month,
    String week,
    java.sql.Date reviewDate,
    String agenda,
    Number actionOwner,
    String callStatus)
{
    CallableStatement cs = null;

    try
    {
        OADBTransaction txn = getOADBTransaction();

        String sql =
            "BEGIN " +
            "XXITS_VALIDATE_WEEKLY_REVIEW(" +
            "?, ?, ?, ?, ?, ?, ?, ?); " +
            "END;";

        cs = txn.createCallableStatement(sql, 1);

        cs.setString(1, month);
        cs.setString(2, week);

        if (reviewDate != null)
            cs.setDate(3, reviewDate);
        else
            cs.setNull(3, Types.DATE);

        cs.setString(4, agenda);

        if (actionOwner != null)
            cs.setLong(5, actionOwner.longValue());
        else
            cs.setNull(5, Types.NUMERIC);

        cs.setString(6, callStatus);

        cs.registerOutParameter(7, Types.VARCHAR);
        cs.registerOutParameter(8, Types.VARCHAR);

        cs.execute();

        String status = cs.getString(7);
        String message = cs.getString(8);

        if ("E".equals(status))
        {
            return message;
        }

        return null;
    }
    catch (Exception e)
    {
        throw new OAException(
            "Weekly Review Validation Error: " + e.getMessage(),
            OAException.ERROR);
    }
    finally
    {
        if (cs != null)
        {
            try
            {
                cs.close();
            }
            catch (Exception e)
            {
                // Log the exception if logging is configured.
            }
        }
    }
}
