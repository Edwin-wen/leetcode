-- ============================================================================
-- 2153. 每辆车的乘客人数 II - 方法一：事件合并与用户变量模拟
-- 
-- 【算法思路】
-- 将公交车到站（记 bus_id > 0，cnt = capacity）与乘客到达（记 bus_id = -1，cnt = -1）合并为同一事件流，按 (arrival_time, bus_id) 升序排列，保证同一时刻到达的乘客先于公交车被处理。
-- 借助用户变量 @t 模拟车站剩余空位/积压人数：若前一步 @t > 0 说明此前无积压乘客（上一辆车有多余空位），当前事件直接重置 @t = cnt；否则累加 @t = @t + cnt。对每辆车，若最终 cur_sum > 0 表示有剩余空位，上车人数为 cnt - cur_sum，否则整车坐满为 cnt。
-- 
-- 【图示推演】
-- 假设事件按 (dt, bus_id) 排序后：
--   dt=2, bus=-1 (乘客): @t = 0 + (-1) = -1  (积压1人)
--   dt=3, bus=-1 (乘客): @t = -1 + (-1) = -2 (积压2人)
--   dt=4, bus= 1 (容3) : @t = -2 + 3 = 1 (>0) -> 上车 3-1=2人，空位不延续
--   dt=5, bus=-1 (乘客): 因上步@t>0，重置 @t = -1 (新积压1人)
--   dt=6, bus= 2 (容1) : @t = -1 + 1 = 0 (<=0) -> 上车 1人
-- 
-- 【复杂度分析】
--  - 时间复杂度：O((B + P) log(B + P))，其中 B、P 分别为公交车与乘客数量，主要开销在合并排序。
--  - 空间复杂度：O(B + P)，用于存储合并后的临时事件表。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            *,
            -- 借窗口函数触发按 (dt, bus_id) 升序排列，保证同时间乘客先于车辆处理
            SUM(cnt) OVER (ORDER BY dt, bus_id) AS cur,
            -- 若上一步无积压(@t>0)则重置为当前 cnt，否则累加模拟乘客积压与上车抵消
            IF(@t > 0, @t := cnt, @t := @t + cnt) AS cur_sum
        FROM (
            SELECT bus_id, arrival_time AS dt, capacity AS cnt FROM Buses
            UNION ALL
            -- 将乘客编码为 bus_id=-1、cnt=-1，与公交车事件合并
            SELECT -1, arrival_time AS dt, -1 FROM Passengers
        ) AS a
        JOIN (SELECT @t := 0 AS x) AS b
    )
SELECT
    bus_id,
    -- cur_sum>0 说明有剩余空位，实际载客为 cnt-cur_sum，否则满载为 cnt
    IF(cur_sum > 0, cnt - cur_sum, cnt) AS passengers_cnt
FROM T
WHERE bus_id > 0
ORDER BY bus_id;
