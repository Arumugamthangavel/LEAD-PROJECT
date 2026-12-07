CallableStatement cs = null;

try {

    String sql =
        "BEGIN " +
        "  YOUR_PACKAGE.YOUR_PROCEDURE( " +
        "    ?, ?, ?, ?, ?, ?, ?, ? " +
        "  ); " +
        "END;";

    cs = am.getOADBTransaction()
           .createCallableStatement(sql, 1);

    cs.setString(1, month);
    cs.setString(2, week);

    cs.setDate(3, reviewDate);

    cs.setString(4, agenda);
    cs.setString(5, actionOwner);
    cs.setString(6, status);

    cs.registerOutParameter(7, Types.VARCHAR);
    cs.registerOutParameter(8, Types.VARCHAR);

    cs.execute();

    String returnStatus = cs.getString(7);
    String message = cs.getString(8);

    if (!"S".equals(returnStatus)) {

        throw new OAException(
            message,
            OAException.ERROR
        );
    }

}
catch (SQLException e) {

    throw new OAException(
        "Weekly Review Validation Failed: " + e.getMessage(),
        OAException.ERROR
    );
}
finally {

    if (cs != null) {
        try {
            cs.close();
        }
        catch (SQLException e) {
            // Log exception
        }
    }
}
