// ============================================================================
// 767. 重构字符串 - 方法二：贪心 + 哈希表 + 优先队列（大根堆）
//
// 【题目描述】
// 给定一个字符串 s ，检查是否能重新排布其中的字母，使得任意两个相邻字符不相同。
//
// 返回 s 的任意可能的重新排列。若不可行，返回空字符串 "" 。
//
// 示例 1:
//
// 输入: s = "aab"
// 输出: "aba"
//
// 示例 2:
//
// 输入: s = "aaab"
// 输出: ""
//
// 提示:
//
// - 1 <= s.length <= 500
//
// - s 只包含小写字母
//
// 【算法思路】
// 本题等价于「间隔 k = 2 重排字符串」的特例。先统计各字符出现次数，将所有 (频次, 字符) 放入大根堆，并维护一个冷却队列 q。
// 每次从堆顶取出当前剩余频次最高的字符拼接到结果末尾，随后将其剩余次数减 1 并压入冷却队列 q。
// 当冷却队列长度达到 k（本题 k = 2）时弹出队首，若其剩余频次仍大于 0 则重新放回大根堆；循环结束后若结果长度等于 n 则返回结果，否则返回空串。
//
// 【图示推演】
// 示例：s = 「aab」，k = 2，堆初始为 [(2, 'a'), (1, 'b')]
// 第1步：弹出 (2, 'a') -> ans=「a」，q=[(1, 'a')]
// 第2步：弹出 (1, 'b') -> ans=「ab」，q=[(1, 'a'), (0, 'b')]，队满2弹出 (1, 'a') 回堆
// 第3步：弹出 (1, 'a') -> ans=「aba」，q=[(0, 'b'), (0, 'a')]，堆空且 len(ans)==3 -> 返回 「aba」
//
// 【复杂度分析】
// - 时间复杂度：O(n log |Sigma|)，其中 n 为字符串长度，|Sigma| <= 26，每次堆操作耗时 O(log |Sigma|)。
// - 空间复杂度：O(|Sigma|)，用于频次表、大根堆与冷却队列（不计结果字符串）。
//
// 【语言实现说明】
// Rust 版本实际采用大根堆（BinaryHeap）与长度为 2 的冷却队列（VecDeque）实现，对应方法二。
// ============================================================================

use std::collections::{BinaryHeap, HashMap, VecDeque};

impl Solution {
    #[allow(dead_code)]
    pub fn reorganize_string(s: String) -> String {
        let mut map = HashMap::new();
        let mut pq = BinaryHeap::new();
        let mut ret = String::new();
        let mut queue = VecDeque::new();
        let n = s.len();

        // Initialize the HashMap
        // 统计各字符出现频次存入哈希表
        for c in s.chars() {
            map.entry(c)
                .and_modify(|e| {
                    *e += 1;
                })
                .or_insert(1);
        }

        // Initialize the binary heap
        // 校验最大频次满足 2 * v - 1 <= n，否则无解，合法则入大根堆
        for (k, v) in map.iter() {
            if 2 * *v - 1 > n {
                return "".to_string();
            } else {
                pq.push((*v, *k));
            }
        }

        // 每次弹出剩余次数最多的字符追加到结果，并加入冷却队列
        while !pq.is_empty() {
            let (v, k) = pq.pop().unwrap();
            ret.push(k);
            queue.push_back((v - 1, k));
            // 冷却队列长度达到 2 时释放队首元素，若仍有剩余次数则放回堆中
            if queue.len() == 2 {
                let (v, k) = queue.pop_front().unwrap();
                if v != 0 {
                    pq.push((v, k));
                }
            }
        }

        if ret.len() == n {
            ret
        } else {
            "".to_string()
        }
    }
}
