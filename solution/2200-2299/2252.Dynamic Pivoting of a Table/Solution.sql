-- ============================================================================
-- 2252. 表的动态旋转 - 方法一：GROUP_CONCAT 动态拼装 SQL
-- 【算法思路】
-- 商店名称在运行前未知，无法编写静态 CASE WHEN，需要借助 MySQL 存储过程动态构造 SQL 语句。
-- 先调大 group_concat_max_len 防止拼接字符串被截断，再用 GROUP_CONCAT 按 store 字典序生成所有 「MAX(CASE WHEN store = ... THEN price ELSE NULL END) AS store」 列片段。
-- 最后拼出完整的 SELECT ... FROM Products GROUP BY product_id 语句，通过 PREPARE / EXECUTE 执行并释放。
-- 【图示推演】
-- 动态 SQL 生成流程：
--   1. 查询 DISTINCT store ORDER BY store -> 拼出各商店的条件聚合列
--   2. 包装为：SELECT product_id, <各商店列> FROM Products GROUP BY product_id
--   3. PREPARE + EXECUTE 动态执行返回透视表。
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，其中 n 为 Products 表行数，用于去重排序商店名及按 product_id 分组。
-- 空间复杂度：O(S)，其中 S 为生成的动态 SQL 字符串长度。
-- ============================================================================

CREATE PROCEDURE PivotProducts()
BEGIN
	# Write your MySQL query statement below.
	-- 调大 GROUP_CONCAT 最大长度限制，避免商店较多时 SQL 被截断
	SET group_concat_max_len = 5000;
    -- 按商店名字典序动态拼接每个商店的 CASE WHEN 条件聚合列
    SELECT GROUP_CONCAT(DISTINCT 'MAX(CASE WHEN store = \'',
               store,
               '\' THEN price ELSE NULL END) AS ',
               store
               ORDER BY store) INTO @sql
    FROM Products;
    SET @sql =  CONCAT('SELECT product_id, ',
                    @sql,
                    ' FROM Products GROUP BY product_id');
    -- 预处理并执行动态生成的透视查询语句
    PREPARE stmt FROM @sql;
    EXECUTE stmt;
    DEALLOCATE PREPARE stmt;
END
