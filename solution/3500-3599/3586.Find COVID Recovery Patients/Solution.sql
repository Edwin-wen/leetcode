-- ============================================================================
-- 3586. 寻找 COVID 康复患者 - 方法一：分组统计 + 等值连接
-- 
-- 【算法思路】
-- 先从检测记录中筛选阳性记录，按患者分组取最小检测日期，得到每位患者的首次阳性日期 first_positive_date。
-- 再将检测记录与首次阳性表按患者连接，筛选检测日期严格晚于首次阳性日期的阴性记录，按患者分组取最小日期得到首次康复阴性日期。
-- 最后内连接两张汇总表与患者信息表，计算日期差作为康复天数，并按康复天数升序、患者姓名升序输出。
-- 
-- 【图示推演】
-- 患者 1 检测记录：(01-01 阴), (01-05 阳), (01-10 阳), (01-15 阴), (01-20 阴)
-- Step 1 首次阳性：first_positive_date = 01-05
-- Step 2 晚于 01-05 的首次阴性：first_negative_date = 01-15
-- Step 3 康复时间：DATEDIFF(01-15, 01-05) = 10 天
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为检测记录总数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    first_positive AS (
        SELECT
            patient_id,
            -- 按患者分组求得首次阳性检测日期
            MIN(test_date) AS first_positive_date
        FROM covid_tests
        WHERE result = 'Positive'
        GROUP BY patient_id
    ),
    first_negative_after_positive AS (
        SELECT
            t.patient_id,
            MIN(t.test_date) AS first_negative_date
        -- 连接首次阳性表，限定检测日期严格晚于首次阳性日期
        FROM covid_tests t
        JOIN first_positive p ON t.patient_id = p.patient_id AND t.test_date > p.first_positive_date
        -- 筛选阴性记录并取最小日期作为首次康复阴性日期
        WHERE t.result = 'Negative'
        GROUP BY t.patient_id
    )
SELECT
    p.patient_id,
    p.patient_name,
    p.age,
    -- 计算两次关键检测之间的天数差作为康复时间
    DATEDIFF(n.first_negative_date, f.first_positive_date) AS recovery_time
FROM first_positive f
JOIN first_negative_after_positive n ON f.patient_id = n.patient_id
JOIN patients p ON p.patient_id = f.patient_id
ORDER BY recovery_time ASC, patient_name ASC;
