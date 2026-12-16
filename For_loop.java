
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
