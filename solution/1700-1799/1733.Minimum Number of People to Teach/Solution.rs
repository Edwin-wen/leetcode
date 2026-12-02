// ============================================================================
// 1733. 需要教语言的最少人数 - 方法一：贪心 + 频次统计
//
// 【算法思路】
// 题目只允许选择一门语言进行教学，且好友关系无传递性，因此只需关注当前无法沟通的好友对。
// 1. 遍历所有好友关系 (u, v)，若两人掌握的语言集合没有交集，则将 u 和 v 加入待解决集合 s。
// 2. 贪心策略：为了让集合 s 中所有人都掌握同一门语言，应选择 s 中已有最多人掌握的那门语言（人数记为 mx），则只需教剩余的 |s| - mx 个人即可。
//
// 【图示推演】
// 例：n = 3, languages = [[2], [1,3], [1,2], [3]], friendships = [[1,4], [1,2], [3,4], [2,3]]
//   检查好友对：
//     (1,4): {2}∩{3}=∅ -> 加入 s
//     (1,2): {2}∩{1,3}=∅ -> 加入 s
//     (3,4): {1,2}∩{3}=∅ -> 加入 s
//     (2,3): {1,3}∩{1,2}={1} -> 可沟通，跳过
//   待解决集合 s = {1, 2, 3, 4}（|s|=4），各语言掌握人数：语言1:2, 语言2:2, 语言3:2
//   选任意掌握人数最多(mx=2)的语言，最少需教 4 - 2 = 2 人
//
// 【复杂度分析】
// - 时间复杂度：O(k * n + m * n)，其中 k 为好友对数，m 为用户数，n 为语言种数（检查每对好友交集最坏 O(n^2)，或 O(n) 若用哈希）。
// - 空间复杂度：O(m + n)，用于存储无法沟通的用户集合 s 与各语言掌握人数数组 cnt。
// ============================================================================

use std::collections::{HashMap, HashSet};

impl Solution {
    pub fn minimum_teachings(n: i32, languages: Vec<Vec<i32>>, friendships: Vec<Vec<i32>>) -> i32 {
        // 检查两名好友是否掌握共同语言
        fn check(u: usize, v: usize, languages: &Vec<Vec<i32>>) -> bool {
            for &x in &languages[u - 1] {
                for &y in &languages[v - 1] {
                    if x == y {
                        return true;
                    }
                }
            }
            false
        }

        let mut s: HashSet<usize> = HashSet::new();
        for edge in friendships.iter() {
            let u = edge[0] as usize;
            let v = edge[1] as usize;
            // 收集所有无法沟通的好友两端到集合 s
            if !check(u, v, &languages) {
                s.insert(u);
                s.insert(v);
            }
        }

        let mut cnt: HashMap<i32, i32> = HashMap::new();
        for &u in s.iter() {
            for &l in &languages[u - 1] {
                // 统计集合 s 中各语言的掌握人数
                *cnt.entry(l).or_insert(0) += 1;
            }
        }

        let mx = cnt.values().cloned().max().unwrap_or(0);
        // 贪心选择最普及的语言，返回 |s| - mx
        (s.len() as i32) - mx
    }
}
