insert into tbl_role (role_id, role) values (1,'ROLE_ADMIN');
insert into tbl_role (role_id, role) values (1, 'ROLE_USER');

insert into tbl_user (user_name, user_password, user_fk_role)
       values ('admin', '$2a$12$CzSP0g53CbIFjzcKpK6mWeSTh2JI/sJHWuE/.cRVisBIdd2lMrpZq', 1 );

insert into tbl_user (user_name, user_password, user_fk_role)
       values ('henrique', '$2a$12$W1/znHHu5xT8bJAPE7fmLeMaj16OYVkEiNTPOHazvskt6oQCLM.dG', 2 );
