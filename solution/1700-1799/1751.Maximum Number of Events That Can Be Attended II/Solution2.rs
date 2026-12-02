// ============================================================================
// 1751. 最多可以参加的会议数目 II - 方法二：按结束时间排序 + 前缀动态规划 + 二分查找
//
// 【算法思路】
// 将所有会议按结束时间 endDay 升序排列，定义 f[i][j] 表示在前 i 个会议中最多参加 j 个会议能获得的最大价值和。
// 考虑第 i 个会议 events[i - 1] = [st, ed, val]：
// 1. 不参加：价值为 f[i - 1][j]；
// 2. 参加：在前缀 [0, i - 1) 中二分查找第一个结束时间 >= st 的位置 p，则前 p 个会议均满足 endDay < st，转移为 f[p][j - 1] + val。
// 状态转移：f[i][j] = max(f[i - 1][j], f[p][j - 1] + val)，最终返回 f[n][k]。
//
// 【图示推演】
// 例：events = [[1,2,4], [2,3,1], [3,4,3]]（按结束时间排序）, k = 2
//   i=1([1,2,4]): p=0 -> f[1][1]=4, f[1][2]=4
//   i=2([2,3,1]): p=0 -> f[2][1]=4, f[2][2]=4
//   i=3([3,4,3]): 二分首个 end>=3 得 p=1([1,2,4] 结束于 2<3) -> f[3][2] = max(4, f[1][1]+3) = 7
//
// 【复杂度分析】
// - 时间复杂度：O(n * (k + log n))，排序 O(n log n)，外层枚举 i 做一次二分 O(log n)，内层枚举 j 耗时 O(k)。
// - 空间复杂度：O(nk)，用于二维 DP 数组 f。
// ============================================================================

impl Solution {
    pub fn max_value(mut events: Vec<Vec<i32>>, k: i32) -> i32 {
        // 按会议结束时间升序排列
        events.sort_by_key(|e| e[1]);
        let n = events.len();
        let mut f = vec![vec![0; (k + 1) as usize]; n + 1];

        for i in 1..=n {
            let st = events[i - 1][0];
            let val = events[i - 1][2];
            // 二分查找首个结束时间 >= st 的位置 p
            let p = search(&events, st, i - 1);
            for j in 1..=k as usize {
                // 状态转移：不参加或参加当前会议
                f[i][j] = f[i - 1][j].max(f[p][j - 1] + val);
            }
        }

        f[n][k as usize]
    }
}

fn search(events: &Vec<Vec<i32>>, x: i32, hi: usize) -> usize {
    let mut l = 0;
    let mut r = hi;
    while l < r {
        let mid = (l + r) / 2;
        if events[mid][1] >= x {
            r = mid;
        } else {
            l = mid + 1;
        }
    }
    l
}
