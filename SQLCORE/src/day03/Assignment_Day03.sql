
-- 1. department (10 records)
INSERT INTO department (department_name) VALUES
    ('Sale'),
    ('Marketing'),
    ('Engineering'),
    ('Human Resources'),
    ('Finance'),
    ('Accounting'),
    ('Customer Support'),
    ('Security'),
    ('Research & Development'),
    ('Board of Directors');

-- 2. position (10 records)
INSERT INTO `position` (position_name) VALUES
    ('Dev'),
    ('Test'),
    ('Scrum Master'),
    ('PM'),
    ('BA'),
    ('QA'),
    ('Tech Lead'),
    ('DevOps'),
    ('UI/UX Designer'),
    ('Intern');

-- 3. account 
INSERT INTO account (email, username, full_name, department_id, position_id, create_date) VALUES
    ('nguyenvana@gm.com.vn','nguyenvana','Nguyễn Văn An',1, 1,'2010-05-10 08:00:00'),
    ('tranvanb@gm.com.vn','tranvanb','Trần Văn Bình',1, 2,'2018-03-15 09:30:00'),
    ('lethic@gm.com.vn','lethic','Lê Thị Cúc',2, 1,'2019-06-20 10:15:00'),
    ('duongvanbao@gm.com.vn','duongvanbao','Duong Van Bao',2, 3,'2019-11-01 11:00:00'),
    ('phamvane@gm.vn','phamvane','Phạm Văn Em',2, 4,'2020-01-10 08:45:00'),
    ('nguyenhoangminh@gm.com.vn','hoangminh','Nguyễn Hoàng Minh',3, 1,'2020-04-22 14:00:00');

-- 4. groups 
INSERT INTO `groups` (groups_name, creator_id, create_date) VALUES
    ('Java Fresher',       1, '2018-05-10 09:00:00'),
    ('SQL Mastery',        2, '2019-03-12 10:00:00'),
    ('C# Developers',      3, '2019-11-25 14:30:00'),
    ('VTI Backend Team',   4, '2020-02-15 08:00:00'),
    ('Testing Automation', 5, '2020-08-20 11:15:00'),
    ('Frontend React',     6, '2021-05-01 09:45:00'),
    ('DevOps Club',        7, '2022-01-18 13:00:00'),
    ('AI & Big Data',      8, '2023-04-10 15:00:00'),
    ('Mobile Flutter',     9, '2024-01-05 10:30:00'),
    ('Cloud AWS',         10, '2024-06-20 16:00:00');

-- 5. groups_account 
INSERT INTO groups_account (groups_id, account_id, join_date) VALUES
    (1,  1, '2018-05-11 09:00:00'),
    (1,  2, '2018-06-01 10:00:00'),
    (1,  3, '2019-01-15 11:00:00'),
    (1,  6, '2020-05-01 09:00:00'),
    (1,  7, '2021-03-01 09:30:00'),
    (1,  8, '2021-08-10 14:00:00'),
    (2,  2, '2019-03-15 10:00:00'),
    (2,  4, '2019-11-10 08:30:00'),
    (2,  5, '2020-01-15 09:00:00'),
    (2,  9, '2022-03-10 10:00:00'),
    (3,  1, '2019-12-01 09:00:00'),
    (3,  3, '2019-12-05 09:30:00'),
    (3,  4, '2020-01-20 10:00:00'),
    (3,  6, '2020-06-01 11:00:00'),
    (3,  7, '2021-04-01 14:00:00'),
    (3, 10, '2022-10-01 15:00:00'),
    (3, 11, '2023-02-01 08:00:00'),
    (4, 12, '2024-03-01 09:00:00');

-- 6. type_question (2 records)
INSERT INTO type_question (type_name) VALUES
    ('essay'),
    ('multiple-choice');

-- 7. category_question 
INSERT INTO category_question (category_name) VALUES
    ('Java'),
    ('SQL'),
    ('.NET'),
    ('Postman'),
    ('Ruby'),
    ('Python'),
    ('JavaScript'),
    ('Spring Boot'),
    ('Docker'),
    ('Git');

-- 8. question 
INSERT INTO question (content, category_id, type_id, creator_id, create_date) VALUES
    ('JVM là viết tắt của từ gì?',                                1, 2,  1, '2019-05-01 09:00:00'),
    ('Phân biệt INNER JOIN và LEFT JOIN trong SQL?',              2, 1,  2, '2019-08-10 10:00:00'),
    ('4 tính chất cơ bản của OOP trong Java là gì?',              1, 1,  3, '2020-01-12 11:00:00'),
    ('Primary Key khác Unique Key ở điểm nào?',                   2, 1,  4, '2020-03-20 14:00:00'),
    ('ASP.NET Core chạy được trên hệ điều hành nào?',             3, 2,  5, '2020-06-15 08:30:00'),
    ('HTTP Status Code 404 có ý nghĩa gì?',                       4, 2,  6, '2021-01-10 09:15:00'),
    ('Sự khác nhau giữa ArrayList và LinkedList?',                1, 1,  7, '2021-05-22 10:45:00'),
    ('Lệnh tạo nhánh mới trong Git là gì?',                      10, 2,  8, '2022-02-14 13:20:00'),
    ('Docker Container khác gì Virtual Machine?',                 9, 1,  9, '2022-07-08 15:00:00'),
    ('Dependency Injection trong Spring Boot hoạt động ra sao?',  8, 1, 10, '2023-03-19 16:00:00'),
    ('Câu hỏi về chuẩn hóa cơ sở dữ liệu 3NF',                    2, 1, 11, '2023-09-01 09:00:00'),
    ('Câu hỏi trắc nghiệm nhanh về cú pháp Python',               6, 2, 12, '2024-01-15 10:00:00');

-- 9. answer 
INSERT INTO answer (content, question_id, is_correct) VALUES
    ('Java Virtual Machine',                              1, TRUE),
    ('Java Visual Model',                                 1, FALSE),
    ('Java Variable Manager',                             1, FALSE),
    ('Java Version Module',                               1, FALSE),
    ('INNER JOIN lấy phần chung, LEFT JOIN giữ bảng trái', 2, TRUE),
    ('Hai loại JOIN này giống hệt nhau',                  2, FALSE),
    ('Đóng gói, Kế thừa, Đa hình, Trừu tượng',            3, TRUE),
    ('Primary Key không nhận NULL, Unique nhận NULL',     4, TRUE),
    ('Windows, Linux và macOS',                           5, TRUE),
    ('Not Found - Không tìm thấy tài nguyên',             6, TRUE),
    ('ArrayList dùng mảng động, LinkedList dùng node',    7, TRUE),
    ('git checkout -b <branch_name>',                     8, TRUE),
    ('Container chia sẻ OS kernel nên nhẹ hơn VM',        9, TRUE);

-- 10. exam
INSERT INTO exam (code, title, category_id, duration, creator_id, create_date) VALUES
    ('VTI001', 'Java Core Basic Exam',       1,  60,  1, '2019-06-15 09:00:00'),
    ('VTI002', 'SQL Query Practice Exam',    2,  90,  2, '2019-10-20 10:00:00'),
    ('VTI003', 'Short SQL Quiz',             2,  30,  3, '2019-11-30 14:00:00'),
    ('VTI004', 'Java OOP Final Exam',        1,  60,  4, '2020-03-10 08:30:00'),
    ('VTI005', '.NET Core Fundamentals',     3,  45,  5, '2020-09-18 11:00:00'),
    ('VTI006', 'API Testing with Postman',   4,  60,  6, '2021-04-25 13:30:00'),
    ('VTI007', 'Java Collections Exam',      1,  75,  7, '2022-01-12 09:00:00'),
    ('VTI008', 'Git & CI/CD Basics',        10,  45,  8, '2022-08-05 15:00:00'),
    ('VTI009', 'Docker Essentials',          9,  60,  9, '2023-05-20 10:30:00'),
    ('VTI010', 'Spring Boot Backend Exam',   8, 120, 10, '2024-02-28 08:00:00');

-- 11. exam_question
INSERT INTO exam_question (exam_id, question_id) VALUES
    (1, 1),
    (1, 3),
    (2, 2),
    (2, 4),
    (3, 2),
    (4, 1),
    (4, 3),
    (4, 7),
    (5, 5),
    (6, 6),
    (7, 1),
    (7, 7),
    (8, 8),
    (9, 1),
    (9, 9);

-- Question 2: Lấy ra tất cả các phòng ban
SELECT *
FROM department;

-- Question 3: Lấy ra id của phòng ban "Sale"
SELECT department_id
FROM department
WHERE department_name = 'Sale';

-- Question 4: Lấy ra thông tin account có full name dài nhất
-- (Dùng CHAR_LENGTH để đếm đúng số ký tự tiếng Việt có dấu)
SELECT *
FROM account
WHERE CHAR_LENGTH(full_name) = (
    SELECT MAX(CHAR_LENGTH(full_name))
    FROM account
);

-- Question 5: Lấy ra thông tin account có full name dài nhất và thuộc phòng ban có id = 3
SELECT *
FROM account
WHERE department_id = 3
  AND CHAR_LENGTH(full_name) = (
      SELECT MAX(CHAR_LENGTH(full_name))
      FROM account
      WHERE department_id = 3
  );

-- Question 6: Lấy ra tên group đã tham gia trước ngày 20/12/2019
SELECT groups_name
FROM `groups`
WHERE create_date < '2019-12-20';


-- Question 7: Lấy ra ID của question có >= 4 câu trả lời
SELECT question_id, COUNT(answer_id) AS total_answers
FROM answer
GROUP BY question_id
HAVING COUNT(answer_id) >= 4;

-- Question 8: Lấy ra các mã đề thi có thời gian thi >= 60 phút và được tạo trước ngày 20/12/2019
SELECT code
FROM exam
WHERE duration >= 60
  AND create_date < '2019-12-20';

-- Question 9: Lấy ra 5 group được tạo gần đây nhất
SELECT *
FROM `groups`
ORDER BY create_date DESC
LIMIT 5;

-- Question 10: Đếm số nhân viên thuộc department có id = 2
SELECT COUNT(account_id) AS total_employees
FROM account
WHERE department_id = 2;

-- Question 11: Lấy ra nhân viên có tên bắt đầu bằng chữ "D" và kết thúc bằng chữ "o"
SELECT *
FROM account
WHERE full_name LIKE 'D%o';

-- Question 12: Xóa tất cả các exam được tạo trước ngày 20/12/2019
-- (Xóa bản ghi tham chiếu trong exam_question trước để không lỗi khóa ngoại)
SET SQL_SAFE_UPDATES = 0;

DELETE FROM exam_question
WHERE exam_id IN (
    SELECT exam_id
    FROM exam
    WHERE create_date < '2019-12-20'
);

DELETE FROM exam
WHERE create_date < '2019-12-20';

-- Question 13: Xóa tất cả các question có nội dung bắt đầu bằng từ "câu hỏi"
-- (Xóa bản ghi tham chiếu ở answer và exam_question trước để không lỗi khóa ngoại)
DELETE FROM answer
WHERE question_id IN (
    SELECT question_id
    FROM question
    WHERE content LIKE 'câu hỏi%'
);

DELETE FROM exam_question
WHERE question_id IN (
    SELECT question_id
    FROM question
    WHERE content LIKE 'câu hỏi%'
);

DELETE FROM question
WHERE content LIKE 'câu hỏi%';

-- Question 14: Update thông tin của account có id = 5 thành tên "Nguyễn Bá Lộc" và email thành loc.nguyenba@vti.com.vn
-- =====================================================================
UPDATE account
SET full_name = 'Nguyễn Bá Lộc',
    email     = 'loc.nguyenba@vti.com.vn'
WHERE account_id = 5;

-- Question 15: Update account có id = 5 sẽ thuộc group có id = 4
UPDATE groups_account
SET groups_id = 4
WHERE account_id = 5;

SET SQL_SAFE_UPDATES = 1;
