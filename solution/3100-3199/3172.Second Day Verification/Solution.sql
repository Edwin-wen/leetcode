-- ============================================================================
-- 3172. 第二天验证 - 方法一：双表关联
-- 
-- 【算法思路】
-- 通过 email_id 将 emails 表与 texts 表进行内连接，把用户注册时间与短信验证记录关联起来。
-- 在连接条件中直接筛选 DATEDIFF(action_date, signup_date) = 1 且 signup_action = 'Verified' 的记录，即在注册次日完成验证的用户。
-- 最后按 user_id 升序输出查询结果。
-- 
-- 【图示推演】
--   emails: (email_id=125, user_id=7771, signup_date=2022-06-14)
--   texts : (email_id=125, signup_action='Verified', action_date=2022-06-15)
--   JOIN 条件匹配: email_id 相同，DATEDIFF = 1，状态为 Verified -> 保留 user_id=7771
--   ORDER BY user_id ASC 输出最终结果
-- 
-- 【复杂度分析】
-- 时间复杂度：取决于连接算法（通常为 O(n + m) 哈希连接或 O(n log m) 索引连接），空间复杂度：O(n + m)。
-- ============================================================================

# Write your MySQL query statement below
SELECT user_id
FROM Emails AS e
JOIN texts AS t
    -- 按 email_id 关联注册表与短信验证表
    ON e.email_id = t.email_id
    -- 筛选操作日期恰好为注册次日且验证成功的记录
    AND DATEDIFF(action_date, signup_date) = 1
    AND signup_action = 'Verified'
-- 按 user_id 升序排列结果
ORDER BY 1;
