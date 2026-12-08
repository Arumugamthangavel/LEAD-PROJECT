select * from fnd_lookup_values
where lookup_type = 'XXITS_OAF_OJT_LEAD_WORK_TYPE';
order by 1 desc;


Create or replace view xxits_ims_header_lkp_v
(
    meaning, lookup_code
)
as
(
    select meaning, lookup_code
    from fnd_lookup_values
    where LOOKUP_TYPE = 'XXITS_IMS_HEADER_LKP'
);


select meaning, lookup_code
from xxits_ims_header_lkp_v;

select  b.file_name     ,       file_data       ,       a.seq_num   ,       lc_request_id
from    fnd_attached_documents  a   ,
        fnd_documents           b   ,
        fnd_lobs                c   ,
        xxsify_lc_request_hdr_t d  -- cust table
where   a.document_id   =   b.document_id
and     b.media_id      =   c.file_id
and     a.entity_name   =   'XXSIFY_LC_REQUEST_HDR_T' --entity
and     a.pk1_value     =   d.lc_request_id; --primary key
 
 
