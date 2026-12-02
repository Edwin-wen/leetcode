-- ============================================================================
-- 1159. 市场分析 II - 方法一：窗口函数 RANK + LEFT JOIN
-- 【算法思路】
-- 需要判断每位卖家按卖出日期排序后的第 2 笔订单商品品牌是否等于其最爱品牌（不足 2 笔则输出 no）。
-- 先在子查询中对 orders 按 seller_id 分区、order_date 升序计算 RANK() 排名 rk，再以 users 为主表左连 rk = 2 的记录及 items 表，比较品牌是否一致。
-- 【图示推演】
-- 子查询按 seller_id 分区排序：
--   seller 2: (2019-08-02, rk=1), (2019-08-03, rk=2, item=2)
--   seller 1: 仅 1 笔订单 -> 无 rk=2 记录 -> 左连后 item_brand 为 NULL -> 输出 「no」
--   seller 2: rk=2 的 item_brand == favorite_brand -> 输出 「yes」。
-- 【复杂度分析】
-- 时间复杂度：O(m log m + n)，窗口函数按卖家排序订单；空间复杂度：O(m + n)。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    u.user_id AS seller_id,
    CASE
        -- 比较卖家偏爱品牌与第二件售出商品的品牌
        WHEN u.favorite_brand = i.item_brand THEN 'yes'
        ELSE 'no'
    END AS 2nd_item_fav_brand
FROM users AS u
LEFT JOIN (
    SELECT
        order_date,
        item_id,
        seller_id,
        -- 按卖家分区、订单日期升序计算卖出次序排名
        RANK() OVER (
            PARTITION BY seller_id
            ORDER BY order_date
        ) AS rk
    FROM orders
) AS o
    -- 仅左连接每个卖家的第 2 笔卖出订单（rk = 2）
    ON u.user_id = o.seller_id AND o.rk = 2
LEFT JOIN items AS i ON o.item_id = i.item_id;
