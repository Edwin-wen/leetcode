-- ============================================================================
-- 1495. 上月播放的儿童适宜电影 - 方法一：等值连接 + 条件筛选
-- 【算法思路】
-- 将节目播放表 TVProgram 与内容信息表 Content 按 content_id 进行等值连接。
-- 在 WHERE 子句中同时筛选播放月份为 2020 年 6 月、儿童适宜标记为 'Y' 且内容类型为 'Movies' 的记录，并对电影标题使用 DISTINCT 去重。
-- 【图示推演】
-- TVProgram JOIN Content ON content_id
-- 过滤条件: program_date 在 2020-06 AND kids_content='Y' AND content_type='Movies'
-- 对筛选出的 title 使用 DISTINCT 去重后输出
-- 【复杂度分析】
-- 时间复杂度：O(n + m)，空间复杂度：O(n)，其中 n、m 分别为两表记录数。
-- ============================================================================

# Write your MySQL query statement below
SELECT DISTINCT title
FROM TVProgram
-- 按 content_id 连接节目播放表与内容表
JOIN Content USING (content_id)
WHERE
    -- 筛选 2020 年 6 月播放且为儿童适宜的电影
    DATE_FORMAT(program_date, '%Y%m') = '202006'
    AND kids_content = 'Y'
    AND content_type = 'Movies';
