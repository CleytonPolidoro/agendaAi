INSERT INTO tb_user(name, email, phone, password) VALUES ('Cleyton', 'cleyton@gmail.com', '999998888', '$2a$10$fQRZQ9h9ZwIyc5oRyaxE4.aNJkA2QzX8fWbRhZNbjn3q7sL/42iEC');
INSERT INTO tb_user(name, email, phone, password) VALUES ('Marcos', 'marcos@gmail.com', '999988888', '$2a$10$fQRZQ9h9ZwIyc5oRyaxE4.aNJkA2QzX8fWbRhZNbjn3q7sL/42iEC');
INSERT INTO tb_user(name, email, phone, password) VALUES ('Breno', 'breno@gmail.com', '999978888', '$2a$10$fQRZQ9h9ZwIyc5oRyaxE4.aNJkA2QzX8fWbRhZNbjn3q7sL/42iEC');
INSERT INTO tb_user(name, email, phone, password) VALUES ('Bruno', 'bruno@gmail.com', '999968888', '$2a$10$fQRZQ9h9ZwIyc5oRyaxE4.aNJkA2QzX8fWbRhZNbjn3q7sL/42iEC');
INSERT INTO tb_user(name, email, phone, password) VALUES ('Gabriel', 'gabriel@gmail.com', '999958888', '$2a$10$fQRZQ9h9ZwIyc5oRyaxE4.aNJkA2QzX8fWbRhZNbjn3q7sL/42iEC');


INSERT INTO tb_role (authority) VALUES ('SCOPE_ADMIN');
INSERT INTO tb_role (authority) VALUES ('SCOPE_CLIENT');

INSERT INTO tb_user_role (role_id, user_id) VALUES (1,1);
INSERT INTO tb_user_role (role_id, user_id) VALUES (2,2);
INSERT INTO tb_user_role (role_id, user_id) VALUES (2,3);
INSERT INTO tb_user_role (role_id, user_id) VALUES (2,4);
INSERT INTO tb_user_role (role_id, user_id) VALUES (2,5);

INSERT INTO tb_appoiments(date_time, client_id) VALUES('2026-11-10T18:00:00', 2);
INSERT INTO tb_appoiments(date_time, client_id) VALUES('2026-11-10T17:00:00', 1);
INSERT INTO tb_appoiments(date_time, client_id) VALUES('2026-11-12T16:00:00', 5);
INSERT INTO tb_appoiments(date_time, client_id) VALUES('2026-11-12T15:00:00', 4);
INSERT INTO tb_appoiments(date_time, client_id) VALUES('2026-11-13T14:00:00', 3)

