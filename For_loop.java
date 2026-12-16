
if ("save".equals(event))
{
    writeLog(pageContext, "Inside Save Event", 4);

    // Temporary VO
    OAViewObject tmpEVO = (OAViewObject)leadReviewAM.findViewObject("TmpEVO");

    // Actual database VO
    OAViewObject riskEVO =(OAViewObject)leadReviewAM.findViewObject("LrEVO");

    // Prepare actual VO
    if (!riskEVO.isPreparedForExecution())
    {
        riskEVO.setMaxFetchSize(0);
        riskEVO.executeQuery();
    }

    // Iterate through temporary VO records
    for (Row tmpRow = tmpEVO.first();
         tmpRow != null;
         tmpRow = tmpEVO.next())
    {
        writeLog(pageContext, "Inside For Loop", 4);

        // Retrieve attributes from temporary VO
        String callagenda = (String)tmpRow.getAttribute("WeeklyCallAgenda");
        String month = (String)tmpRow.getAttribute("ReviewMonth");
        String week = (String)tmpRow.getAttribute("Week");
        String date = (String)tmpRow.getAttribute("MeetingDate");

        String teamAchive = (String)tmpRow.getAttribute("TeamAchievements");
        String teamRisk = (String)tmpRow.getAttribute("TeamRiskRegister");
        String whatwas = (String)tmpRow.getAttribute("WhatWasLearned");
        String concern = (String)tmpRow.getAttribute("Concerns");

        String leadAction = (String)tmpRow.getAttribute("LeadActionForConcerns");
        String deliveryCom = (String)tmpRow.getAttribute("DeliveryCompleted");
        String actionOwn = (String)tmpRow.getAttribute("ActionOwner");
        String status = (String)tmpRow.getAttribute("WeeklyCallStatus");

        String empId = (String)tmpRow.getAttribute("EmpId");
        String managerId = (String)tmpRow.getAttribute("ManagerId");

        // Create actual database row
        createRiskRow(
            riskEVO,
            callagenda,
            month,
            week,
            date,
            teamAchive,
            teamRisk,
            whatwas,
            concern,
            leadAction,
            deliveryCom,
            actionOwn,
            status,
            empId,
            managerId
        );
    }

    // Commit after inserting all records
    leadReviewAM.getOADBTransaction().commit();

    writeLog(pageContext, "Save Completed Successfully", 4);

    pageContext.setForwardURL(
        "OA.jsp?page=/xxits/oracle/apps/xxitscust/lead/leadreview/webui/SearchPG",
        null,
        OAWebBeanConstants.KEEP_MENU_CONTEXT,
        null,
        null,
        false,
        OAWebBeanConstants.ADD_BREAD_CRUMB_YES,
        OAWebBeanConstants.IGNORE_MESSAGES
    );
}





----------------------------------------------------------


    
public void createRiskRow(
    OAViewObject riskEVO,
    String callagenda,
    String month,
    String week,
    String date,
    String teamAchive,
    String teamRisk,
    String whatwas,
    String concern,
    String leadAction,
    String deliveryCom,
    String actionOwn,
    String status,
    String empId,
    String managerId)
{
    // Prepare VO if required
    if (!riskEVO.isPreparedForExecution())
    {
        riskEVO.setMaxFetchSize(0);
        riskEVO.executeQuery();
    }

    // Create new row
    OARow row = (OARow)riskEVO.createRow();

    riskEVO.insertRow(row);

    row.setNewRowState(row.STATUS_INITIALIZED);

    // Generate sequence
    String reviewID = leadReviewAM.getOADBTransaction()
        .getSequenceValue("XXITS_O_OTO_REVIEW_S").toString();

    // Assign attributes
    row.setAttribute("ReviewId", reviewID);
    row.setAttribute("ReviewNum", "ITS-REV-00" + reviewID);

    row.setAttribute("WeeklyCallAgenda", callagenda);
    row.setAttribute("ReviewMonth", month);
    row.setAttribute("Week", week);
    row.setAttribute("MeetingDate", date);

    row.setAttribute("TeamAchievements", teamAchive);
    row.setAttribute("TeamRiskRegister", teamRisk);
    row.setAttribute("WhatWasLearned", whatwas);
    row.setAttribute("Concerns", concern);

    row.setAttribute("LeadActionForConcerns", leadAction);
    row.setAttribute("DeliveryCompleted", deliveryCom);
    row.setAttribute("ActionOwner", actionOwn);
    row.setAttribute("WeeklyCallStatus", status);

    row.setAttribute("EmpId", empId);
    row.setAttribute("ManagerId", managerId);

    row.setAttribute("Status", "Save");
}

