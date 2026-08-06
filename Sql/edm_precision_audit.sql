create table if not exists edm_precision_audit(
precision_audit_id bigint not null,
precision_id bigint null,
audit_type varchar(255) null,
previous_precision_gb bigint null,
updated_precision_gb bigint null,
change_reason varchar(255) null,
changed_by varchar(255) null,
changed_date varchar(255) null,
businessjustification varchar(255) null,
audit_reference_number varchar(255) null,
compliance_status varchar(255) null,
constraint edm_precision_audit_pk primary key(precision_audit_id));