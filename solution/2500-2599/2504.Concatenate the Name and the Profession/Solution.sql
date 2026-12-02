-- ============================================================================
-- 2504. 把名字和职业联系起来 - 方法一：字符串拼接与排序
-- 【算法思路】
-- 题目要求将每个人的姓名与职业首字母拼接为 name(X) 的格式，并按 person_id 降序返回。
-- 直接使用 SQL 的 SUBSTRING(profession, 1, 1) 提取职业首字母，再用 CONCAT 与姓名、括号拼接，最后通过 ORDER BY person_id DESC 排序即可。
-- 【图示推演】
-- 输入行：(person_id=1, name=「Alex」, profession=「Singer」)
--   ├─ SUBSTRING(「Singer」, 1, 1) -> 「S」
--   └─ CONCAT(「Alex」, 「(」, 「S」, 「)」) -> 「Alex(S)」
-- 最终按 person_id 降序输出所有拼接后的结果。
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，排序开销；空间复杂度：O(n)，其中 n 为表行数。
-- ============================================================================

# Write your MySQL query statement below
-- 提取职业首字母并与姓名、括号拼接为目标格式
SELECT person_id, CONCAT(name, "(", SUBSTRING(profession, 1, 1), ")") AS name
FROM Person
-- 按 person_id 降序排列输出结果
ORDER BY person_id DESC;
