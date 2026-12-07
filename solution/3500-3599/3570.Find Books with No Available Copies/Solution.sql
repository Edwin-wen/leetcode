-- ============================================================================
-- 3570. 查找无可用副本的书籍 - 方法一：分组统计 + 连接查询
-- 【算法思路】
-- 「无可用副本」等价于某本书当前未归还（return_date 为 NULL）的借阅记录数恰好等于该书的总副本数 total_copies。
-- 先筛选未归还记录并按 book_id 分组计数得到 current_borrowers，再与 library_books 内连接并过滤 current_borrowers == total_copies，最后按借阅数降序、书名升序排序输出。
-- 【图示推演】
-- borrowing_records 过滤 return_date IS NULL -> 按 book_id 分组计数得 T(book_id, current_borrowers)
-- library_books ⋈ T (ON book_id) -> 筛 current_borrowers = total_copies
-- 按 current_borrowers DESC, title ASC 排序输出指定 6 列。
-- 【复杂度分析】
-- 时间复杂度：O(M + N log N)，M 为借阅记录数，N 为书籍数（主要开销在分组聚合、连接与结果排序）。
-- 空间复杂度：O(N)，用于存储按书籍聚合后的借阅计数中间结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        -- CTE 统计每本书当前未归还（return_date IS NULL）的借阅人数
        SELECT book_id, COUNT(1) current_borrowers
        FROM borrowing_records
        WHERE return_date IS NULL
        GROUP BY 1
    )
SELECT book_id, title, author, genre, publication_year, current_borrowers
FROM library_books
-- 与图书表内连接并筛选借阅人数等于总副本数的书籍
JOIN T USING (book_id)
WHERE current_borrowers = total_copies
-- 按第 6 列 current_borrowers 降序、第 2 列 title 升序排序
ORDER BY 6 DESC, 2;
