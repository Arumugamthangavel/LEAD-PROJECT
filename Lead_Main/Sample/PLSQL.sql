procedure xxits_validate_weekly_review  (
                                            p_month          in  varchar2,
                                            p_week           in  varchar2,
                                            p_review_date    in  date,
                                            p_agenda         in  varchar2,
                                            p_action_owner   in  number,
                                            p_call_status    in  varchar2,
                                            p_return_status  out varchar2,
                                            p_error_message  out varchar2
                                        )
as
begin
    p_return_status := 'S';
    p_error_message := null;

    -- Month validation
    if p_month is null then
        p_return_status := 'E';
        p_error_message := 'Month is mandatory.';
        return;
    end if;

    if upper(p_month) not in
       ('JANUARY', 'FEBRUARY', 'MARCH', 'APRIL',
        'MAY', 'JUNE', 'JULY', 'AUGUST',
        'SEPTEMBER', 'OCTOBER', 'NOVEMBER', 'DECEMBER')
    then
        p_return_status := 'E';
        p_error_message := 'Invalid Month.';
        return;
    end if;

    -- Week validation
    if p_week is null or
       p_week not in ('1st', '2nd', '3rd', '4th')
    then
        p_return_status := 'E';
        p_error_message := 'Select a valid Week.';
        return;
    end if;

    -- Review date validation
    if p_review_date is null then
        p_return_status := 'E';
        p_error_message := 'Review Date is mandatory.';
        return;
    end if;

    -- Agenda validation
    if trim(p_agenda) is null then
        p_return_status := 'E';
        p_error_message := 'Weekly Call Agenda is mandatory.';
        return;
    end if;

    -- Action Owner validation
    if p_action_owner is null then
        p_return_status := 'E';
        p_error_message := 'Please select an Action Owner.';
        return;
    end if;

    -- Weekly Call Status validation
    if p_call_status is null or
       p_call_status not in ('Yet to Call', 'Completed')
    then
        p_return_status := 'E';
        p_error_message := 'Invalid Weekly Call Status.';
        return;
    end if;

    p_return_status := 'S';
    p_error_message := 'Validation successful.';

exception
    when others then
        p_return_status := 'E';
        p_error_message := 'Validation failed: ' || sqlerrm;
end;
