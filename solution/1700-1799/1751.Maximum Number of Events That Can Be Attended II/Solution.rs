// ============================================================================
// 1751. 最多可以参加的会议数目 II - 方法一：记忆化搜索 + 二分查找
//
// 【算法思路】
// 先将所有会议按开始时间 startDay 升序排列，定义 dfs(i, k) 表示从第 i 个会议起最多再参加 k 个会议能获得的最大价值和：
// 1. 不参加第 i 个会议：转移到 dfs(i + 1, k)；
// 2. 参加第 i 个会议：在 [i + 1, n) 中二分查找第一个开始时间严格大于 events[i][1] 的会议 j，转移到 dfs(j, k - 1) + events[i][2]。
// 取两者较大值并记忆化存入 f[i][k]，最终答案为 dfs(0, k)。
//
// 【图示推演】
// 例：events = [[1,2,4], [2,3,1], [3,4,3]]（按开始时间排序）, k = 2
//   dfs(0, 2)：
//     不选 [1,2,4] -> dfs(1, 2)
//     选   [1,2,4] -> 二分首个 start > 2 为 j=2([3,4,3]) -> 4 + dfs(2, 1) = 4 + 3 = 7
//   取最大得 7
//
// 【复杂度分析】
// - 时间复杂度：O(n * (k + log n))，排序耗时 O(n log n)，共 O(nk) 个状态，每个状态二分耗时 O(log n)（可预处理每个 i 的后继 j）。
// - 空间复杂度：O(nk)，用于记忆化表 f 与递归栈。
// ============================================================================

impl Solution {
    pub fn max_value(mut events: Vec<Vec<i32>>, k: i32) -> i32 {
        // 按会议开始时间升序排列
        events.sort_by_key(|e| e[0]);
        let n = events.len();
        let mut f = vec![vec![0; (k + 1) as usize]; n];

        fn dfs(i: usize, k: i32, events: &Vec<Vec<i32>>, f: &mut Vec<Vec<i32>>, n: usize) -> i32 {
            if i >= n || k <= 0 {
                return 0;
            }
            if f[i][k as usize] != 0 {
                return f[i][k as usize];
            }
            // 二分查找首个不冲突的后继会议下标 j
            let j = search(events, events[i][1], i + 1, n);
            // 取不参加与参加当前会议的较大价值并记忆化
            let ans = dfs(i + 1, k, events, f, n).max(dfs(j, k - 1, events, f, n) + events[i][2]);
            f[i][k as usize] = ans;
            ans
        }

        fn search(events: &Vec<Vec<i32>>, x: i32, lo: usize, n: usize) -> usize {
            let mut l = lo;
            let mut r = n;
            while l < r {
                let mid = (l + r) / 2;
                if events[mid][0] > x {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            l
        }

        dfs(0, k, &events, &mut f, n)
    }
}
