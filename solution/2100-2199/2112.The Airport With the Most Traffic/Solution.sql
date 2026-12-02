-- ============================================================================
-- 2112. 最繁忙的机场 - 方法一：UNION 合并出入流量 + 聚合筛选
-- 【算法思路】
-- 每条航班记录同时为出发机场和到达机场贡献 flights_count 的客流量。
-- 利用 CTE 将原表 Flights 与起降机场互换后的查询结果做 UNION，把每个机场的出发与到达航班统一归集到第一列；
-- 随后按机场 ID 分组求和得到各机场总流量，最后筛选出总流量等于全局最大值的全部机场 ID。
-- 【图示推演】
-- Flights: (1->2: 4), (2->1: 5), (2->4: 5)
-- CTE T (合并双向): 机场1(4,5), 机场2(4,5,5), 机场4(5)
-- CTE P (按机场求和): 机场1=9, 机场2=14, 机场4=5
-- 最大流量为 14 -> 返回 airport_id = 2
-- 【复杂度分析】
-- 时间复杂度：O(N log N)，其中 N 为 Flights 表行数，用于 UNION 去重与 GROUP BY 聚合。
-- 空间复杂度：O(N)，用于存储中间临时表 T 与 P。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        -- 将原表与对调起降机场后的记录合并，使每个机场的出入流量统一计入第一列
        SELECT * FROM Flights
        UNION
        SELECT arrival_airport, departure_airport, flights_count FROM Flights
    ),
    P AS (
        SELECT departure_airport, SUM(flights_count) AS cnt
        FROM T
        GROUP BY 1
    )
SELECT departure_airport AS airport_id
FROM P
-- 筛选总流量等于全局最大值的机场（支持并列第一）
WHERE cnt = (SELECT MAX(cnt) FROM P);
