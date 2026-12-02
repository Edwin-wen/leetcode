-- ============================================================================
-- 608. 树节点 - 方法一：条件判断 + 子查询
-- 
-- 【算法思路】
-- 树中节点分为三类：没有父节点（p_id IS NULL）的是根节点 Root；有父节点且本身作为其他节点父节点（id 出现在 p_id 列中）的是内部节点 Inner；其余节点为叶子节点 Leaf。
-- 使用 CASE WHEN 按优先级依次判定即可，先判空再查子查询可正确处理根节点同时也是父节点的情况，且避免 NULL 干扰 IN 判断。
-- 
-- 【图示推演】
-- Tree: (1,null), (2,1), (3,1), (4,2), (5,2)
-- p_id 集合 = {null, 1, 2}
--   id=1: p_id IS NULL -> Root
--   id=2: 2 IN {1, 2} -> Inner
--   id=3,4,5: 均不在 {1, 2} -> Leaf
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n)（若未优化子查询或无索引则为 O(n^2)），空间复杂度 O(n)，其中 n 为节点数。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    id,
    CASE
        -- 优先判断父节点为空的情况，判定为根节点 Root
        WHEN p_id IS NULL THEN 'Root'
        -- 非根节点若其 id 作为其他节点的 p_id 出现，则判定为内部节点 Inner
        WHEN id IN (SELECT p_id FROM Tree) THEN 'Inner'
        -- 既非根又无子节点的节点判定为叶子节点 Leaf
        ELSE 'Leaf'
    END AS type
FROM Tree;
