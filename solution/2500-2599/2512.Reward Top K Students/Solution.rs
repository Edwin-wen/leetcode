// ============================================================================
// 2512. 奖励最顶尖的 K 名学生 - 方法一：哈希表 + 排序
// 【算法思路】
// 将正面词汇和负面词汇分别存入哈希集合 ps 和 ns，以实现 O(1) 的词汇查询。
// 遍历每位学生的评语，按空格分词后统计总分：正面词加 3 分，负面词减 1 分，将 (得分, 学生ID) 存入数组。
// 最后按「得分降序、得分相同时 ID 升序」的规则排序，取出前 k 名学生的 ID 即可。
// 【图示推演】
// 以 positive=[「smart」,「studious」], negative=[「not」], k=2 为例：
//   学生 1：「this student is not studious」 -> -1 + 3 = 2 分 -> (2, 1)
//   学生 2：「the student is smart」         -> +3     = 3 分 -> (3, 2)
//   按 (-score, id) 排序：[(3, 2), (2, 1)] -> 取前 2 名 ID：[2, 1]。
// 【复杂度分析】
// 时间复杂度：O(n log n + L)，L 为所有词表与评语的总字符数；空间复杂度：O(L + n)。
// ============================================================================

use std::collections::{HashMap, HashSet};
impl Solution {
    pub fn top_students(
        positive_feedback: Vec<String>,
        negative_feedback: Vec<String>,
        report: Vec<String>,
        student_id: Vec<i32>,
        k: i32,
    ) -> Vec<i32> {
        let n = student_id.len();
        // 将正面词与负面词转为哈希集合
        let ps = positive_feedback.iter().collect::<HashSet<&String>>();
        let ns = negative_feedback.iter().collect::<HashSet<&String>>();
        let mut map = HashMap::new();
        for i in 0..n {
            let id = student_id[i];
            let mut count = 0;
            for s in report[i].split(' ') {
                let s = &s.to_string();
                // 正面词加 3 分，负面词减 1 分
                if ps.contains(s) {
                    count += 3;
                } else if ns.contains(s) {
                    count -= 1;
                }
            }
            map.insert(id, count);
        }
        let mut t = map.into_iter().collect::<Vec<(i32, i32)>>();
        // 按得分降序、得分相同时按 ID 升序排列
        t.sort_by(|a, b| {
            if a.1 == b.1 {
                return a.0.cmp(&b.0);
            }
            b.1.cmp(&a.1)
        });
        t.iter().map(|v| v.0).collect::<Vec<i32>>()[0..k as usize].to_vec()
    }
}
