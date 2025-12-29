CREATE SEQUENCE IF NOT EXISTS groups_id_seq START WITH 1 INCREMENT BY 10;
CREATE SEQUENCE IF NOT EXISTS courses_id_seq START WITH 1 INCREMENT BY 10;
CREATE SEQUENCE IF NOT EXISTS students_id_seq START WITH 1 INCREMENT BY 200;

CREATE TABLE IF NOT EXISTS groups (
    group_id integer PRIMARY KEY DEFAULT nextval('groups_id_seq'),
    group_name text NOT NULL
    );

CREATE TABLE IF NOT EXISTS courses (
    course_id integer PRIMARY KEY DEFAULT nextval('courses_id_seq'),
    course_name text NOT NULL,
    course_description text NOT NULL
    );

CREATE TABLE IF NOT EXISTS students (
    student_id integer PRIMARY KEY DEFAULT nextval('students_id_seq'),
    group_id integer REFERENCES groups(group_id) ON DELETE SET NULL,
    first_name text NOT NULL,
    last_name text NOT NULL
    );

CREATE TABLE IF NOT EXISTS student_courses (
    student_id integer REFERENCES students(student_id) ON DELETE CASCADE,
    course_id integer REFERENCES courses(course_id) ON DELETE CASCADE,
    PRIMARY KEY (student_id, course_id)
    );