// ============================================================================
// 2054. 两个最好的不重叠活动 - 方法一：排序 + 二分查找
// 【算法思路】
// 将所有活动按开始时间升序排序，预处理后缀最大价值数组 f，其中 f[i] 表示从第 i 个活动到最后一个活动中任选一个活动的最大价值。
// 枚举每个活动 e 作为第一个参加的活动，在排序后的数组中二分查找第一个开始时间严格大于 e[1]（当前结束时间）的活动下标 left；若 left < n，则加上后缀最大值 f[left]，更新全局最大价值和。
// 【图示推演】
// 示例：events = [[1,3,2], [2,4,3], [4,5,2]]（已按开始时间排序）
//   后缀最大值 f = [3, 3, 2, 0]
//   枚举 [1,3,2]：首个 start > 3 为下标 2([4,5,2]) -> 2 + f[2] = 4
//   枚举 [2,4,3]：无 start > 4 -> 仅选自身 3
//   枚举 [4,5,2]：无 start > 5 -> 仅选自身 2；最终答案 4。
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与 n 次二分查找均为 O(n log n)。
// 空间复杂度：O(n)，用于存储后缀最大值数组 f。
// ============================================================================

impl Solution {
    pub fn max_two_events(mut events: Vec<Vec<i32>>) -> i32 {
        // 按开始时间升序排序活动
        events.sort_by(|a, b| a[0].cmp(&b[0]));

        let n: usize = events.len();
        let mut f: Vec<i32> = vec![0; n + 1];

        for i in (0..n).rev() {
            // 倒序预处理后缀最大价值数组 f
            f[i] = f[i + 1].max(events[i][2]);
        }

        let mut ans: i32 = 0;

        for e in &events {
            let mut v: i32 = e[2];

            let mut left: usize = 0;
            let mut right: usize = n;
            while left < right {
                let mid = (left + right) >> 1;
                // 二分查找首个开始时间严格大于 e[1] 的活动位置
                if events[mid][0] > e[1] {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }

            if left < n {
                v += f[left];
            }

            ans = ans.max(v);
        }

        ans
    }
}
