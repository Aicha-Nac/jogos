insert into tbl_role (role_id, role) values (1,'ROLE_ADMIN');
insert into tbl_role (role_id, role) values (2, 'ROLE_USER');

insert into tbl_user (user_name, user_password, user_fk_role)
       values ('admin', '$2a$12$.YN06brYsxtBAHkY2pg8jOoIS8PkH5HPKqRks7PCikgdHGx.MJqR6', 1 );

insert into tbl_user (user_name, user_password, user_fk_role)
       values ('henrique', '$2a$12$FisvoNs.i7cN.ufMTjCehONorXPgrBxjLDgrzRF3W48UqnOfO3E8e', 2 );

