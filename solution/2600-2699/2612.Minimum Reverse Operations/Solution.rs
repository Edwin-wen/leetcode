// ============================================================================
// 2612. 最少翻转操作数 - 方法一：有序集合 + BFS
// 【算法思路】
// 翻转包含下标 i 的长为 k 的子数组 [l, r] 后，新位置 j = l + r - i。窗口每平移 1 格，j 变化 2，故所有可达位置具有相同奇偶性。
// 结合数组左右边界约束，从 i 一步能到达的范围为 [mi, mx]，其中 mi = max(i - k + 1, k - i - 1)，mx = min(i + k - 1, 2n - k - i - 1)。
// 用两个有序集合分别维护尚未访问的偶数和奇数下标（排除起点 p 与 banned，并插入哨兵 n），BFS 每次二分定位 mi 并顺次删除所有 <= mx 的下标，确保每个位置至多入队一次。
// 【图示推演】
// n = 4, p = 0, banned = [1, 2], k = 4：
//   初始有序集合: ts[0] = {4}, ts[1] = {3, 4} (已删 0, 1, 2)
//   BFS 出队 i=0: mi = max(-3, 3) = 3, mx = min(3, 3) = 3
//   在 ts[1] 中找到 j=3 <= 3: ans[3] = 1, 入队 3 并从 ts[1] 删除 -> 返回 [0, -1, -1, 1]
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个位置至多在有序集合中插入和删除一次。
// 空间复杂度：O(n)，用于有序集合、队列与答案数组。
// ============================================================================

use std::collections::{BTreeSet, VecDeque};

impl Solution {
    pub fn min_reverse_operations(n: i32, p: i32, banned: Vec<i32>, k: i32) -> Vec<i32> {
        let mut ans = vec![-1; n as usize];
        // 使用两个 BTreeSet 按奇偶性维护尚未访问的位置
        let mut ts = [BTreeSet::new(), BTreeSet::new()];

        for i in 0..n {
            ts[(i % 2) as usize].insert(i);
        }
        ans[p as usize] = 0;
        ts[(p % 2) as usize].remove(&p);

        for &b in &banned {
            ts[(b % 2) as usize].remove(&b);
        }

        ts[0].insert(n);
        ts[1].insert(n);
        let mut q = VecDeque::new();
        q.push_back(p);

        while let Some(i) = q.pop_front() {
            // 计算一步翻转的可达下标范围 [mi, mx]
            let mi = (i - k + 1).max(k - i - 1);
            let mx = (i + k - 1).min(2 * n - k - i - 1);
            let s = &mut ts[(mi % 2) as usize];

            while let Some(&j) = s.range(mi..=mx).next() {
                q.push_back(j);
                ans[j as usize] = ans[i as usize] + 1;
                // 更新步数并从集合中移除，防止重复入队
                s.remove(&j);
            }
        }

        ans
    }
}
