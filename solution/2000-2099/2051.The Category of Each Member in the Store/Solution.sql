-- ============================================================================
-- 2051. 商店中每个成员的级别 - 方法一：左连接 + 分组统计
-- 【算法思路】
-- 需要保留从未到店的会员（归为 Bronze），因此以 Members 为主表依次左连接 Visits 与 Purchases。
-- 按 member_id 分组后，COUNT(v.visit_id) 为总访问次数，COUNT(charged_amount) 为有消费的访问次数；用 CASE WHEN 依次判断访问数为 0 或转化率 >= 80%、>= 50% 划分等级。
-- 【图示推演】
-- Members LEFT JOIN Visits LEFT JOIN Purchases -> 按 member_id 聚合：
--   访问数=0               -> Bronze
--   100*消费数/访问数 >= 80 -> Diamond
--   100*消费数/访问数 >= 50 -> Gold
--   其余                   -> Silver
-- 【复杂度分析】
-- 时间复杂度：O(M + V + P)，其中 M、V、P 分别为三张表的行数。
-- 空间复杂度：O(M + V + P)。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    m.member_id,
    name,
    CASE
        -- 未访问过商店的会员访问次数为 0，直接归类为 Bronze
        WHEN COUNT(v.visit_id) = 0 THEN 'Bronze'
        -- COUNT(charged_amount) 仅统计成功匹配消费记录的访问，据此计算转化率
        WHEN 100 * COUNT(charged_amount) / COUNT(v.visit_id) >= 80 THEN 'Diamond'
        WHEN 100 * COUNT(charged_amount) / COUNT(v.visit_id) >= 50 THEN 'Gold'
        ELSE 'Silver'
    END AS category
FROM Members AS m
-- 使用 LEFT JOIN 保留无访问或无消费记录的会员
LEFT JOIN Visits AS v ON m.member_id = v.member_id
LEFT JOIN Purchases AS p ON v.visit_id = p.visit_id
GROUP BY member_id;
