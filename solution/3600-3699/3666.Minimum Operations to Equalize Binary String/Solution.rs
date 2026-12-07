// ============================================================================
// 3666. 使二进制字符串全为 1 的最少操作次数 - 方法一：BFS + 有序集合
// 【算法思路】
// 将状态抽象为当前字符串中 '0' 的个数 cur。若一次操作翻转 x 个 '0' 与 k - x 个 '1'，新状态为 cur + k - 2x；由于 x ∈ [max(k - n + cur, 0), min(cur, k)]，所有可达新状态构成同奇偶区间 [l, r]。
// 按奇偶性将未访问状态 0..n 存入两个有序集合 ts[0]、ts[1] 中，从初始 '0' 的个数 cnt0 出发做按层 BFS：每次在 ts[l % 2] 中二分定位到 >= l 的元素，将区间 [l, r] 内所有未访问状态入队并从集合删除，首次到达状态 0 的层数即为最少操作次数。
// 【图示推演】
// 示例 s = 「0101」, n = 4, k = 3, 初始 cnt0 = 2：
//   第 0 层 cur=2 -> x∈[1,2] -> 新状态区间 [1, 3] (奇数) -> 入队 1, 3
//   第 1 层 cur=3 -> x∈[2,3] -> 新状态区间 [0, 2] (偶数) -> 入队 0
//   第 2 层弹出 0 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个状态 0..n 至多入队并从有序集合删除一次；空间复杂度：O(n)。
// ============================================================================

use std::collections::{BTreeSet, VecDeque};

impl Solution {
    pub fn min_operations(s: String, k: i32) -> i32 {
        let n: i32 = s.len() as i32;
        let k: i32 = k;

        let mut ts: [BTreeSet<i32>; 2] = [BTreeSet::new(), BTreeSet::new()];
        for i in 0..=n {
            // 按奇偶性将所有未访问的 '0' 计数状态存入两个 BTreeSet
            ts[(i % 2) as usize].insert(i);
        }

        let cnt0: i32 = s.bytes().filter(|&c| c == b'0').count() as i32;
        ts[(cnt0 % 2) as usize].remove(&cnt0);

        let mut q: VecDeque<i32> = VecDeque::new();
        q.push_back(cnt0);

        let mut ans: i32 = 0;

        while !q.is_empty() {
            let size = q.len();
            for _ in 0..size {
                let cur = q.pop_front().unwrap();
                if cur == 0 {
                    return ans;
                }

                // 计算一次翻转 k 位后 '0' 个数的可达同奇偶区间 [l, r]
                let l = cur + k - 2 * cur.min(k);
                let r = cur + k - 2 * (k - n + cur).max(0);

                let parity = (l % 2) as usize;

                // 提取区间 [l, r] 内所有未访问状态入队并从集合删除
                let vals: Vec<i32> = ts[parity].range(l..=r).cloned().collect();

                for v in vals {
                    q.push_back(v);
                    ts[parity].remove(&v);
                }
            }
            ans += 1;
        }

        -1
    }
}
