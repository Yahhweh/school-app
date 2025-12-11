INSERT INTO groups (group_id, group_name)
VALUES (1, 'Group A');
INSERT INTO groups (group_id, group_name)
VALUES (2, 'Group B');

INSERT INTO students (student_id, group_id, first_name,
                      last_name)
VALUES (1, 1, 'Student', 'One');

INSERT INTO students (student_id, group_id, first_name,
                      last_name)
VALUES (2, 1, 'Student', 'Two');

INSERT INTO students (student_id, group_id, first_name,
                      last_name)
VALUES (3, 2, 'Student', 'Three');

ALTER SEQUENCE groups_group_id_seq RESTART WITH 3;