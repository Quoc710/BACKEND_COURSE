-- =====================================================================
-- ASSIGNMENT DAY 04 - SQL CORE (MySQL)
-- Database: testing_system (tiếp tục từ Assignment Day 01 & Day 03)
-- Nội dung: 1. JOIN (Question 1 -> 16)  |  2. UNION (Question 17 -> 18)
-- =====================================================================

USE testing_system;

-- =====================================================================
-- PHẦN 1: JOIN
-- =====================================================================

-- Question 1: Viết lệnh để lấy ra danh sách nhân viên và thông tin phòng ban của họ
SELECT a.account_id,
       a.email,
       a.username,
       a.full_name,
       d.department_id,
       d.department_name
FROM account a
LEFT JOIN department d ON a.department_id = d.department_id;

-- Question 2: Viết lệnh để lấy ra thông tin các account được tạo sau ngày 20/12/2010
SELECT a.*,
       d.department_name,
       p.position_name
FROM account a
LEFT JOIN department d ON a.department_id = d.department_id
LEFT JOIN `position` p ON a.position_id = p.position_id
WHERE a.create_date > '2010-12-20';

-- Question 3: Viết lệnh để lấy ra tất cả các developer
SELECT a.account_id,
       a.email,
       a.username,
       a.full_name,
       p.position_name
FROM account a
INNER JOIN `position` p ON a.position_id = p.position_id
WHERE p.position_name = 'Dev';

-- Question 4: Viết lệnh để lấy ra danh sách các phòng ban có > 3 nhân viên
SELECT d.department_id,
       d.department_name,
       COUNT(a.account_id) AS total_employees
FROM department d
INNER JOIN account a ON d.department_id = a.department_id
GROUP BY d.department_id, d.department_name
HAVING COUNT(a.account_id) > 3;

-- Question 5: Viết lệnh để lấy ra danh sách câu hỏi được sử dụng trong đề thi nhiều nhất
SELECT q.question_id,
       q.content,
       COUNT(eq.exam_id) AS exam_count
FROM question q
INNER JOIN exam_question eq ON q.question_id = eq.question_id
GROUP BY q.question_id, q.content
HAVING COUNT(eq.exam_id) = (
    SELECT MAX(cnt)
    FROM (
        SELECT COUNT(exam_id) AS cnt
        FROM exam_question
        GROUP BY question_id
    ) AS stats
);

-- Question 6: Thống kê mỗi category Question được sử dụng trong bao nhiêu Question
SELECT c.category_id,
       c.category_name,
       COUNT(q.question_id) AS total_questions
FROM category_question c
LEFT JOIN question q ON c.category_id = q.category_id
GROUP BY c.category_id, c.category_name;

-- Question 7: Thống kê mỗi Question được sử dụng trong bao nhiêu Exam
SELECT q.question_id,
       q.content,
       COUNT(eq.exam_id) AS total_exams
FROM question q
LEFT JOIN exam_question eq ON q.question_id = eq.question_id
GROUP BY q.question_id, q.content;

-- Question 8: Lấy ra Question có nhiều câu trả lời nhất
SELECT q.question_id,
       q.content,
       COUNT(a.answer_id) AS total_answers
FROM question q
INNER JOIN answer a ON q.question_id = a.question_id
GROUP BY q.question_id, q.content
HAVING COUNT(a.answer_id) = (
    SELECT MAX(cnt)
    FROM (
        SELECT COUNT(answer_id) AS cnt
        FROM answer
        GROUP BY question_id
    ) AS stats
);

-- Question 9: Thống kê số lượng account trong mỗi group
SELECT g.groups_id,
       g.groups_name,
       COUNT(ga.account_id) AS total_accounts
FROM `groups` g
LEFT JOIN groups_account ga ON g.groups_id = ga.groups_id
GROUP BY g.groups_id, g.groups_name;

-- Question 10: Tìm chức vụ có ít người nhất
SELECT p.position_id,
       p.position_name,
       COUNT(a.account_id) AS total_employees
FROM `position` p
LEFT JOIN account a ON p.position_id = a.position_id
GROUP BY p.position_id, p.position_name
HAVING COUNT(a.account_id) = (
    SELECT MIN(cnt)
    FROM (
        SELECT COUNT(a2.account_id) AS cnt
        FROM `position` p2
        LEFT JOIN account a2 ON p2.position_id = a2.position_id
        GROUP BY p2.position_id
    ) AS stats
);

-- Question 11: Thống kê mỗi phòng ban có bao nhiêu dev, test, scrum master, PM
SELECT d.department_id,
       d.department_name,
       SUM(CASE WHEN p.position_name = 'Dev'          THEN 1 ELSE 0 END) AS total_dev,
       SUM(CASE WHEN p.position_name = 'Test'         THEN 1 ELSE 0 END) AS total_test,
       SUM(CASE WHEN p.position_name = 'Scrum Master' THEN 1 ELSE 0 END) AS total_scrum_master,
       SUM(CASE WHEN p.position_name = 'PM'           THEN 1 ELSE 0 END) AS total_pm
FROM department d
LEFT JOIN account a    ON d.department_id = a.department_id
LEFT JOIN `position` p ON a.position_id = p.position_id
GROUP BY d.department_id, d.department_name;

-- Question 12: Lấy thông tin chi tiết của câu hỏi bao gồm:
--              thông tin cơ bản của question, loại câu hỏi, ai là người tạo ra câu hỏi, câu trả lời là gì, ...
SELECT q.question_id,
       q.content          AS question_content,
       q.create_date,
       cq.category_name,
       tq.type_name,
       acc.full_name      AS creator_name,
       ans.answer_id,
       ans.content        AS answer_content,
       ans.is_correct
FROM question q
INNER JOIN category_question cq ON q.category_id = cq.category_id
INNER JOIN type_question tq     ON q.type_id     = tq.type_id
INNER JOIN account acc          ON q.creator_id  = acc.account_id
LEFT JOIN answer ans            ON q.question_id = ans.question_id
ORDER BY q.question_id, ans.answer_id;

-- Question 13: Lấy ra số lượng câu hỏi của mỗi loại tự luận hay trắc nghiệm
SELECT tq.type_id,
       tq.type_name,
       COUNT(q.question_id) AS total_questions
FROM type_question tq
LEFT JOIN question q ON tq.type_id = q.type_id
GROUP BY tq.type_id, tq.type_name;

-- Question 14: Lấy ra group không có account nào (cách 1: LEFT JOIN)
SELECT g.groups_id,
       g.groups_name
FROM `groups` g
LEFT JOIN groups_account ga ON g.groups_id = ga.groups_id
WHERE ga.account_id IS NULL;

-- Question 15: Lấy ra group không có account nào (đề trùng Q14 - làm cách 2: RIGHT JOIN)
SELECT g.groups_id,
       g.groups_name
FROM groups_account ga
RIGHT JOIN `groups` g ON ga.groups_id = g.groups_id
WHERE ga.account_id IS NULL;

-- Question 16: Lấy ra question không có answer nào
SELECT q.question_id,
       q.content
FROM question q
LEFT JOIN answer a ON q.question_id = a.question_id
WHERE a.answer_id IS NULL;

-- =====================================================================
-- PHẦN 2: UNION
-- =====================================================================

-- Question 17:
-- a) Lấy các account thuộc nhóm thứ 1
SELECT a.*
FROM account a
INNER JOIN groups_account ga ON a.account_id = ga.account_id
WHERE ga.groups_id = 1;

-- b) Lấy các account thuộc nhóm thứ 2
SELECT a.*
FROM account a
INNER JOIN groups_account ga ON a.account_id = ga.account_id
WHERE ga.groups_id = 2;

-- c) Ghép 2 kết quả từ câu a) và câu b) sao cho không có record nào trùng nhau
SELECT a.*
FROM account a
INNER JOIN groups_account ga ON a.account_id = ga.account_id
WHERE ga.groups_id = 1
UNION
SELECT a.*
FROM account a
INNER JOIN groups_account ga ON a.account_id = ga.account_id
WHERE ga.groups_id = 2;

-- Question 18:
-- a) Lấy các group có lớn hơn 5 thành viên
SELECT g.groups_id,
       g.groups_name,
       COUNT(ga.account_id) AS total_members
FROM `groups` g
INNER JOIN groups_account ga ON g.groups_id = ga.groups_id
GROUP BY g.groups_id, g.groups_name
HAVING COUNT(ga.account_id) > 5;

-- b) Lấy các group có nhỏ hơn 7 thành viên
SELECT g.groups_id,
       g.groups_name,
       COUNT(ga.account_id) AS total_members
FROM `groups` g
LEFT JOIN groups_account ga ON g.groups_id = ga.groups_id
GROUP BY g.groups_id, g.groups_name
HAVING COUNT(ga.account_id) < 7;

-- c) Ghép 2 kết quả từ câu a) và câu b)
-- (Dùng UNION ALL để giữ toàn bộ kết quả 2 truy vấn; đổi thành UNION nếu muốn bỏ trùng các group có đúng 6 thành viên)
SELECT g.groups_id,
       g.groups_name,
       COUNT(ga.account_id) AS total_members
FROM `groups` g
INNER JOIN groups_account ga ON g.groups_id = ga.groups_id
GROUP BY g.groups_id, g.groups_name
HAVING COUNT(ga.account_id) > 5
UNION ALL
SELECT g.groups_id,
       g.groups_name,
       COUNT(ga.account_id) AS total_members
FROM `groups` g
LEFT JOIN groups_account ga ON g.groups_id = ga.groups_id
GROUP BY g.groups_id, g.groups_name
HAVING COUNT(ga.account_id) < 7;
