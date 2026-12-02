-- ============================================================================
-- 1364. 顾客的可信联系人数量 - 方法一：多表左连接 + 分组计数
-- 【算法思路】
-- 从 Invoices 表出发，先左连接 Customers 获取顾客姓名，再左连接 Contacts 获取该顾客的所有联系人。
-- 再将联系人邮箱左连接 Customers 表：若匹配成功说明该联系人也是注册顾客（可信联系人），按 invoice_id 分组后分别 COUNT 联系人与可信联系人非空字段即可。
-- 【图示推演】
-- Invoices(t1) -> LEFT JOIN Customers(t2): 取 customer_name
--              -> LEFT JOIN Contacts(t3):  COUNT(t3.user_id) 得总联系人数
--              -> LEFT JOIN Customers(t4): COUNT(t4.email) 得可信联系人数
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为连接后的中间结果行数。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    invoice_id,
    t2.customer_name,
    price,
    -- 统计每个发票对应顾客的总联系人数与可信联系人数
    COUNT(t3.user_id) AS contacts_cnt,
    COUNT(t4.email) AS trusted_contacts_cnt
FROM Invoices AS t1
LEFT JOIN Customers AS t2 ON t1.user_id = t2.customer_id
-- 左连接 Contacts 表，再通过邮箱左连接 Customers 判断是否可信
LEFT JOIN Contacts AS t3 ON t1.user_id = t3.user_id
LEFT JOIN Customers AS t4 ON t3.contact_email = t4.email
GROUP BY invoice_id
ORDER BY invoice_id;
