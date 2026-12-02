-- ============================================================================
-- 1174. 即时食物配送 II - 方法二：窗口函数排名
-- 
-- 【算法思路】
-- 在 CTE 临时表 T 中使用窗口函数 RANK() OVER (PARTITION BY customer_id ORDER BY order_date) 为每位顾客的订单按日期升序编号。
-- 外层过滤出排名 rk = 1 的记录即得到每位顾客的首次订单，再用 AVG(布尔表达式) * 100 配合 ROUND 计算百分比。
-- 
-- 【图示推演】
-- PARTITION BY customer_id ORDER BY order_date:
--   c=1: (08-01, rk=1, 即时=0), (08-11, rk=2)
--   c=2: (08-02, rk=1, 即时=1), (08-11, rk=2)
--   c=3: (08-21, rk=1, 即时=0)
--   c=4: (08-09, rk=1, 即时=1)
-- WHERE rk = 1 保留 4 条首单 -> AVG(0,1,0,1)*100 = 50.00
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，窗口排序按顾客分组对日期排序；空间复杂度 O(n)，用于存储中间结果集 T。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            *,
            -- 按顾客分区并按下单日期升序排名，rk=1 即为首次订单
            RANK() OVER (
                PARTITION BY customer_id
                ORDER BY order_date
            ) AS rk
        FROM Delivery
    )
-- 筛选首单后计算即时订单占比并保留两位小数
SELECT ROUND(AVG(order_date = customer_pref_delivery_date) * 100, 2) AS immediate_percentage
FROM T
WHERE rk = 1;
