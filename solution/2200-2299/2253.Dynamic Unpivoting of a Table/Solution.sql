-- ============================================================================
-- 2253. 动态取消表的旋转 - 方法一：元数据查询 + UNION 动态 SQL
-- 【题目描述】
-- 表: Products
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | product_id | int |
-- | store_name_1 | int |
-- | store_name_2 | int |
-- | : | int |
-- | : | int |
-- | : | int |
-- | store_name_n | int |
-- +-------------+---------+
-- product_id 是该表的主键。
-- 该表中的每一行都表示该商品在 n 个不同商店中的价格。
-- 如果商店中没有该商品，则该商店列中的价格将为 null。
-- 不同测试用例的商店名称可能会不同。至少有1家店，最多30家店。
-- 
-- 重要提示: 这个问题针对的是那些对 SQL 有丰富经验的人。如果你是初学者，我们建议你现在跳过它。
-- 
-- 实现 UnpivotProducts 过程来重新组织 Products 表，使每一行都有一个产品的 id、销售该商品的商店名称以及该商品在该商店中的价格。如果某个商品在某个商店中不可用，则不要在结果表中包含该 product_id 和 store 组合的行。结果应该有三列:product_id、store 和 price。
-- 
-- 过程应该在重新组织表之后返回它。
-- 
-- 以 任意顺序 返回结果表。
-- 
-- 查询结果格式如下所示。
-- 
-- 示例 1:
-- 
-- 输入:
-- Products 表:
-- +------------+----------+--------+------+------+
-- | product_id | LC_Store | Nozama | Shop | Souq |
-- +------------+----------+--------+------+------+
-- | 1 | 100 | null | 110 | null |
-- | 2 | null | 200 | null | 190 |
-- | 3 | null | null | 1000 | 1900 |
-- +------------+----------+--------+------+------+
-- 输出:
-- +------------+----------+-------+
-- | product_id | store | price |
-- +------------+----------+-------+
-- | 1 | LC_Store | 100 |
-- | 1 | Shop | 110 |
-- | 2 | Nozama | 200 |
-- | 2 | Souq | 190 |
-- | 3 | Shop | 1000 |
-- | 3 | Souq | 1900 |
-- +------------+----------+-------+
-- 解释:
-- 商品 1 在 LC_Store 和 Shop 销售，价格分别为 100 和 110。
-- 商品 2 在 Nozama 和 Souq 销售，价格分别为 200 和 190。
-- 商品 3 在 Shop 和 Souq 出售，价格分别为 1000 和 1900。
-- 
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
