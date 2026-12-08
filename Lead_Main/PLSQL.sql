
CREATE OR REPLACE PROCEDURE XXITS_VALIDATE_WEEKLY_REVIEW
(
    P_MONTH          IN  VARCHAR2,
    P_WEEK           IN  VARCHAR2,
    P_REVIEW_DATE    IN  DATE,
    P_AGENDA         IN  VARCHAR2,
    P_ACTION_OWNER   IN  NUMBER,
    P_CALL_STATUS    IN  VARCHAR2,
    P_RETURN_STATUS  OUT VARCHAR2,
    P_ERROR_MESSAGE  OUT VARCHAR2
)
AS
BEGIN
    P_RETURN_STATUS := 'S';
    P_ERROR_MESSAGE := NULL;

    -- Month validation
    IF P_MONTH IS NULL THEN
        P_RETURN_STATUS := 'E';
        P_ERROR_MESSAGE := 'Month is mandatory.';
        RETURN;
    END IF;

    IF UPPER(P_MONTH) NOT IN
       ('JANUARY', 'FEBRUARY', 'MARCH', 'APRIL',
        'MAY', 'JUNE', 'JULY', 'AUGUST',
        'SEPTEMBER', 'OCTOBER', 'NOVEMBER', 'DECEMBER')
    THEN
        P_RETURN_STATUS := 'E';
        P_ERROR_MESSAGE := 'Invalid Month.';
        RETURN;
    END IF;

    -- Week validation
    IF P_WEEK IS NULL OR
       P_WEEK NOT IN ('1st', '2nd', '3rd', '4th')
    THEN
        P_RETURN_STATUS := 'E';
        P_ERROR_MESSAGE := 'Select a valid Week.';
        RETURN;
    END IF;

    -- Review date validation
    IF P_REVIEW_DATE IS NULL THEN
        P_RETURN_STATUS := 'E';
        P_ERROR_MESSAGE := 'Review Date is mandatory.';
        RETURN;
    END IF;

    -- Agenda validation
    IF TRIM(P_AGENDA) IS NULL THEN
        P_RETURN_STATUS := 'E';
        P_ERROR_MESSAGE := 'Weekly Call Agenda is mandatory.';
        RETURN;
    END IF;

    -- Action Owner validation
    IF P_ACTION_OWNER IS NULL THEN
        P_RETURN_STATUS := 'E';
        P_ERROR_MESSAGE := 'Please select an Action Owner.';
        RETURN;
    END IF;

    -- Weekly Call Status validation
    IF P_CALL_STATUS IS NULL OR
       P_CALL_STATUS NOT IN ('Yet to Call', 'Completed')
    THEN
        P_RETURN_STATUS := 'E';
        P_ERROR_MESSAGE := 'Invalid Weekly Call Status.';
        RETURN;
    END IF;

    P_RETURN_STATUS := 'S';
    P_ERROR_MESSAGE := 'Validation successful.';

EXCEPTION
    WHEN OTHERS THEN
        P_RETURN_STATUS := 'E';
        P_ERROR_MESSAGE := 'Validation failed: ' || SQLERRM;
END;
/
