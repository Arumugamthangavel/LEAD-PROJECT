SELECT
    r.review_id,
    r.emp_id,
    e.name AS employee_name,
    r.manager_id,
    r.review_num,
    r.review_month,
    r.week,
    r.review_date,
    r.weekly_call_agenda,
    r.delivery_completed,
    r.team_achievements,
    r.team_risk_register,
    r.what_was_learned,
    r.concerns,
    r.lead_action_for_concerns,
    r.action_owner,
    r.weekly_call_status,
    r.approver1_remarks,
    r.approver2_remarks,
    r.approver1_action,
    r.approver2_action,
    r.status,
    r.approval_status
FROM
    xxitscust.xxits_o_ojt_lead_wk_rev_t r,
    xxits_emp_det_t e
WHERE
    r.emp_id = TO_CHAR(e.emp_id);
