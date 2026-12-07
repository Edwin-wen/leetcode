// ============================================================================
// 4012. 统计每个班次结束后的未完成任务数 - 方法一：前缀和 + 二分查找
// 【算法思路】
// 预处理任务耗时的前缀和数组 s，并用指针 i 表示当前任务下标、cur 表示该任务已完成的进度。
// 对每个班次 shifts[j]：若不足以完成当前任务剩余量 tasks[i]-cur，直接推进 cur；否则先完成当前任务，用剩余时间 t 判断能否清空后续全部任务（能则重置 i=0, cur=0），不能则在前缀和上二分定位本班次停止的新任务下标 l 并更新 cur。
// 【图示推演】
// tasks = [1, 4, 4] -> 前缀和 s = [0, 1, 5, 9]; shifts = [9, 1, 4]
// 班次0 (9): 完成任务0剩 t=8 >= s[3]-s[1]=8 -> 全部完成，重置 i=0, cur=0, ans[0]=0
// 班次1 (1): 完成任务0剩 t=0 < 8 -> 二分停在 l=1, cur=0, ans[1]=3-1=2
// 班次2 (4): 完成任务1剩 t=0 < 4 -> 二分停在 l=2, cur=0, ans[2]=3-2=1
// 【复杂度分析】
// 时间复杂度 O((m + n) log m)，空间复杂度 O(m)，m、n 分别为 tasks 和 shifts 的长度。
// ============================================================================

impl Solution {
    pub fn count_tasks(tasks: Vec<i32>, shifts: Vec<i32>) -> Vec<i32> {
        let m = tasks.len();
        let n = shifts.len();

        let mut s = vec![0i64; m + 1];
        for i in 0..m {
            s[i + 1] = s[i] + tasks[i] as i64;
        }

        let mut ans = vec![0i32; n];

        let mut i = 0usize;
        let mut cur = 0i64;

        for j in 0..n {
            // 当前班次不足以完成任务 i，仅推进进度 cur
            if (shifts[j] as i64) < tasks[i] as i64 - cur {
                cur += shifts[j] as i64;
                ans[j] = (m - i) as i32;
            } else {
                let t = shifts[j] as i64 - (tasks[i] as i64 - cur);

                // 剩余时间足够完成后续所有任务，重置回任务 0
                if t >= s[m] - s[i + 1] {
                    i = 0;
                    cur = 0;
                } else {
                    let mut l = i + 1;
                    let mut r = m;

                    while l < r {
                        let mid = (l + r) >> 1;
                        // 二分寻找首个前缀和增量超过剩余时间 t 的任务下标
                        if t < s[mid + 1] - s[i + 1] {
                            r = mid;
                        } else {
                            l = mid + 1;
                        }
                    }

                    cur = t - (s[l] - s[i + 1]);
                    i = l;
                    ans[j] = (m - i) as i32;
                }
            }
        }

        ans
    }
}
