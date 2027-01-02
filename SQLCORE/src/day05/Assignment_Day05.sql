
-- Question 3 (lấy các sản phẩm có ListPrice bằng giá thấp nhất của Touring Bike ProductSubcategoryID = 3):
SELECT Name
FROM Production.Product
WHERE ListPrice = (
    SELECT MIN(ListPrice)
    FROM Production.Product
    WHERE ProductSubcategoryID = 3
);
-- Question 1 (lấy Name các sản phẩm thuộc subcategory 'Saddles'):
SELECT Name
FROM Production.Product
WHERE ProductSubcategoryID = (
    SELECT ProductSubcategoryID
    FROM Production.ProductSubcategory
    WHERE Name = 'Saddles'
);
USE testing_system;

-- Question 1: Tạo view có chứa danh sách nhân viên thuộc phòng ban Sale
CREATE OR REPLACE VIEW vw_sale_employees AS
SELECT a.account_id,
       a.email,
       a.username,
       a.full_name,
       a.department_id,
       a.position_id,
       a.create_date
FROM account a
WHERE a.department_id = (
    SELECT d.department_id
    FROM department d
    WHERE d.department_name = 'Sale'
);


-- Question 2: Tạo view có chứa thông tin các account tham gia vào nhiều group nhất
-- (Sử dụng CTE + Subquery)
CREATE OR REPLACE VIEW vw_account_most_groups AS
WITH account_group_counts AS (
    SELECT a.account_id,
           a.email,
           a.username,
           a.full_name,
           COUNT(ga.groups_id) AS total_groups
    FROM account a
    INNER JOIN groups_account ga ON a.account_id = ga.account_id
    GROUP BY a.account_id, a.email, a.username, a.full_name
)
SELECT *
FROM account_group_counts
WHERE total_groups = (
    SELECT MAX(total_groups)
    FROM account_group_counts
);


-- Question 3: Tạo view có chứa câu hỏi có content quá dài (content quá 300 từ) và xóa nó đi
CREATE OR REPLACE VIEW vw_long_content_questions AS
SELECT *
FROM question
WHERE (
    CHAR_LENGTH(REGEXP_REPLACE(TRIM(content), '[[:space:]]+', ' '))
    - CHAR_LENGTH(REPLACE(REGEXP_REPLACE(TRIM(content), '[[:space:]]+', ' '), ' ', ''))
    + 1
) > 300;

-- Kiểm tra các câu hỏi dài trong view
SELECT * FROM vw_long_content_questions;
SET SQL_SAFE_UPDATES = 0;

DELETE FROM answer
WHERE question_id IN (
    SELECT question_id FROM vw_long_content_questions
);

DELETE FROM exam_question
WHERE question_id IN (
    SELECT question_id FROM vw_long_content_questions
);

DELETE FROM question
WHERE question_id IN (
    SELECT question_id
    FROM (SELECT question_id FROM vw_long_content_questions) AS tmp
);

SET SQL_SAFE_UPDATES = 1;

-- Xóa view sau khi hoàn thành yêu cầu
DROP VIEW IF EXISTS vw_long_content_questions;

-- Question 4: Tạo view có chứa danh sách các phòng ban có nhiều nhân viên nhất
-- (Sử dụng CTE + Subquery)
CREATE OR REPLACE VIEW vw_department_most_employees AS
WITH dept_employee_counts AS (
    SELECT d.department_id,
           d.department_name,
           COUNT(a.account_id) AS total_employees
    FROM department d
    INNER JOIN account a ON d.department_id = a.department_id
    GROUP BY d.department_id, d.department_name
)
SELECT *
FROM dept_employee_counts
WHERE total_employees = (
    SELECT MAX(total_employees)
    FROM dept_employee_counts
);


-- Question 5: Tạo view có chứa tất cả các câu hỏi do user họ Nguyễn tạo
-- (Sử dụng Subquery)
CREATE OR REPLACE VIEW vw_questions_by_nguyen AS
SELECT q.question_id,
       q.content,
       q.category_id,
       q.type_id,
       q.creator_id,
       a.full_name AS creator_name,
       q.create_date
FROM question q
INNER JOIN account a ON q.creator_id = a.account_id
WHERE q.creator_id IN (
    SELECT account_id
    FROM account
    WHERE full_name LIKE 'Nguyễn %'
);

