-- ============================================================================
-- 1364. 顾客的可信联系人数量 - 方法一：多表左连接 + 分组计数
-- 【题目描述】
-- 顾客表：Customers
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | customer_id | int |
-- | customer_name | varchar |
-- | email | varchar |
-- +---------------+---------+
-- customer_id 是这张表具有唯一值的列。
-- 此表的每一行包含了某在线商店顾客的姓名和电子邮件。
-- 
-- 联系方式表：Contacts
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | user_id | int |
-- | contact_name | varchar |
-- | contact_email | varchar |
-- +---------------+---------+
-- (user_id, contact_email) 是这张表的主键（具有唯一值的列的组合）。
-- 此表的每一行表示编号为 user_id 的顾客的某位联系人的姓名和电子邮件。
-- 此表包含每位顾客的联系人信息，但顾客的联系人不一定存在于顾客表中。
-- 
-- 发票表：Invoices
-- 
-- +--------------+---------+
-- | Column Name | Type |
-- +--------------+---------+
-- | invoice_id | int |
-- | price | int |
-- | user_id | int |
-- +--------------+---------+
-- invoice_id 是这张表具有唯一值的列。
-- 此表的每一行分别表示编号为 user_id 的顾客拥有有一张编号为 invoice_id、价格为 price 的发票。
-- 
-- 为每张发票 invoice_id 编写一个查询方案以查找以下内容：
-- 
--  - customer_name：与发票相关的顾客名称。
-- 
--  - price：发票的价格。
-- 
--  - contacts_cnt：该顾客的联系人数量
-- 
--  - trusted_contacts_cnt：可信联系人的数量：既是该顾客的联系人又是商店顾客的联系人数量（即：可信联系人的电子邮件存在于 Customers 表中）。
-- 
-- 返回结果按照 invoice_id 排序。
-- 
-- 结果的格式如下例所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Customers table:
-- +-------------+---------------+--------------------+
-- | customer_id | customer_name | email |
-- +-------------+---------------+--------------------+
-- | 1 | Alice | alice@leetcode.com |
-- | 2 | Bob | bob@leetcode.com |
-- | 13 | John | john@leetcode.com |
-- | 6 | Alex | alex@leetcode.com |
-- +-------------+---------------+--------------------+
-- Contacts table:
-- +-------------+--------------+--------------------+
-- | user_id | contact_name | contact_email |
-- +-------------+--------------+--------------------+
-- | 1 | Bob | bob@leetcode.com |
-- | 1 | John | john@leetcode.com |
-- | 1 | Jal | jal@leetcode.com |
-- | 2 | Omar | omar@leetcode.com |
-- | 2 | Meir | meir@leetcode.com |
-- | 6 | Alice | alice@leetcode.com |
-- +-------------+--------------+--------------------+
-- Invoices table:
-- +------------+-------+---------+
-- | invoice_id | price | user_id |
-- +------------+-------+---------+
-- | 77 | 100 | 1 |
-- | 88 | 200 | 1 |
-- | 99 | 300 | 2 |
-- | 66 | 400 | 2 |
-- | 55 | 500 | 13 |
-- | 44 | 60 | 6 |
-- +------------+-------+---------+
-- 输出：
-- +------------+---------------+-------+--------------+----------------------+
-- | invoice_id | customer_name | price | contacts_cnt | trusted_contacts_cnt |
-- +------------+---------------+-------+--------------+----------------------+
-- | 44 | Alex | 60 | 1 | 1 |
-- | 55 | John | 500 | 0 | 0 |
-- | 66 | Bob | 400 | 2 | 0 |
-- | 77 | Alice | 100 | 3 | 2 |
-- | 88 | Alice | 200 | 3 | 2 |
-- | 99 | Bob | 300 | 2 | 0 |
-- +------------+---------------+-------+--------------+----------------------+
-- 解释：
-- Alice 有三位联系人，其中两位(Bob 和 John)是可信联系人。
-- Bob 有两位联系人, 他们中的任何一位都不是可信联系人。
-- Alex 只有一位联系人(Alice)，并是一位可信联系人。
-- John 没有任何联系人。
-- 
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
