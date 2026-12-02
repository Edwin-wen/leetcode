-- ============================================================================
-- 2253. 动态取消表的旋转 - 方法一：元数据查询 + UNION 动态 SQL
-- 【算法思路】
-- 商店列名在运行前未知，需从系统表 information_schema.columns 中查出当前数据库 Products 表中除 product_id 外的所有列名。
-- 利用 GROUP_CONCAT 为每个商店列生成一条 「SELECT product_id, 'store' store, store price FROM Products WHERE store IS NOT NULL」 子查询，并以 UNION 连接。
-- 最后通过 PREPARE / EXECUTE 动态执行拼接好的 SQL，实现行转列并自动过滤空价格。
-- 【图示推演】
-- 动态逆透视流程：
--   1. 从 information_schema.columns 读取非 product_id 的所有商店列名
--   2. 每列生成一条过滤 IS NOT NULL 的 SELECT 语句并用 UNION 拼接
--   3. PREPARE + EXECUTE 执行得到 (product_id, store, price) 结果表。
-- 【复杂度分析】
-- 时间复杂度：O(n * k)，其中 n 为商品数，k 为商店列数（<= 30）。
-- 空间复杂度：O(S)，其中 S 为动态拼接的 SQL 字符串长度。
-- ============================================================================

CREATE PROCEDURE UnpivotProducts()
BEGIN
    # Write your MySQL query statement below.
    SET group_concat_max_len = 5000;
    WITH
        t AS (
            -- 从元数据表 information_schema.columns 获取所有商店列名
            SELECT column_name
            FROM information_schema.columns
            WHERE
                table_schema = DATABASE()
                AND table_name = 'Products'
                AND column_name != 'product_id'
        )
    SELECT
        -- 为每个商店列拼接过滤非空价格的 SELECT 语句并用 UNION 连接
        GROUP_CONCAT(
            'SELECT product_id, \'',
            column_name,
            '\' store, ',
            column_name,
            ' price FROM Products WHERE ',
            column_name,
            ' IS NOT NULL' SEPARATOR ' UNION '
        ) INTO @sql from t;
    -- 预处理并执行动态生成的逆透视查询
    PREPARE stmt FROM @sql;
    EXECUTE stmt;
    DEALLOCATE PREPARE stmt;
END;
