// ============================================================================
// 2432. 处理用时最长的那个任务的员工 - 方法二：直接记录上一结束时刻
//
// 【算法思路】
// 与方法一思路一致，在遍历每个任务 [uid, t] 时，直接计算 diff = t - last 并令 last = t，省去累加还原步骤。
// 若 diff > mx，或 diff == mx 且 uid < ans，则更新最长耗时与对应最小员工 id。
//
// 【图示推演】
// 示例：logs = [[0,3], [2,5], [0,9], [1,15]]
// uid=0, t=3:  diff=3-0=3,  last=3  -> mx=3, ans=0
// uid=2, t=5:  diff=5-3=2,  last=5  -> 保持 mx=3, ans=0
// uid=0, t=9:  diff=9-5=4,  last=9  -> mx=4, ans=0
// uid=1, t=15: diff=15-9=6, last=15 -> mx=6, ans=1
//
// 【复杂度分析】
// - 时间复杂度：O(m)，其中 m 为 logs 的长度。
// - 空间复杂度：O(1)，仅使用常数级变量。
// ============================================================================

impl Solution {
    pub fn hardest_worker(n: i32, logs: Vec<Vec<i32>>) -> i32 {
        let mut ans = 0;
        let mut mx = 0;
        let mut last = 0;

        for log in logs {
            let uid = log[0];
            let t = log[1];

            // 直接做差求得当前任务耗时 diff
            let diff = t - last;
            // 更新上一任务的结束时刻 last
            last = t;

            // 若耗时更长或并列且 id 更小则更新答案
            if diff > mx || (diff == mx && uid < ans) {
                ans = uid;
                mx = diff;
            }
        }

        ans
    }
}
