-- ============================================================================
-- 3054. 二叉树节点 - 方法一：左连接
-- 
-- 【算法思路】
-- 节点类型由「是否有父节点」和「是否有子节点」共同决定：父节点信息在当前行的 P 列，
-- 而子节点信息可通过将 Tree 表自左连接（t1.N = t2.P）获得。
-- 若 t1.P IS NULL，则该节点无父节点，为 Root；否则若 t2.P IS NULL，说明没有任何节点以 t1.N 为父，为 Leaf；
-- 否则为 Inner。因一个节点可能有两个子节点导致连接产生重复行，用 DISTINCT 去重后按 N 升序输出。
-- 
-- 【图示推演】
-- 以节点 5(P=null), 2(P=5), 1(P=2), 3(P=2) 为例，左连接 t1.N = t2.P：
--   t1=(5, null) -> t1.P IS NULL -> Root
--   t1=(2, 5)    -> 匹配到 t2=(1,2),(3,2)，t2.P 非空 -> Inner（DISTINCT 去重）
--   t1=(1, 2)    -> 无匹配，t2.P IS NULL -> Leaf
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，其中 n 为节点数，连接与排序去重耗时。
-- 空间复杂度：O(n)，用于连接结果去重与排序。
-- ============================================================================

# Write your MySQL query statement below
SELECT DISTINCT
    t1.N AS N,
    -- 无父节点为 Root，无子节点（左连接未命中）为 Leaf，否则为 Inner
    IF(t1.P IS NULL, 'Root', IF(t2.P IS NULL, 'Leaf', 'Inner')) AS Type
FROM Tree AS t1
-- 自左连接查找每个节点是否存在子节点
LEFT JOIN Tree AS t2 ON t1.N = t2.p
ORDER BY 1;
