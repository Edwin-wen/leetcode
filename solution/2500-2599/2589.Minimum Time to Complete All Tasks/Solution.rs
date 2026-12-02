// ============================================================================
// 2589. 完成所有任务的最少时间 - 方法一：贪心 + 排序
//
// 【算法思路】
// 1. 将所有任务按结束时间 end 升序排序；对于每个任务，尽量将新开机的时间点安排在区间最右侧，以最大化被后续任务复用的机会。
// 2. 用标记数组 vis 记录每个整数时间点是否已开机；处理任务 [start, end, duration] 时，先扣除区间内已开机的时间点数。
// 3. 若仍有剩余时长 duration > 0，则从 end 向 start 倒序扫描未开机的时间点并标记开机，同时累加总运行时间 ans。
//
// 【图示推演】
// 示例: tasks = [[2,3,1], [4,5,1], [1,5,2]]
// 按 end 排序: [2,3,1], [4,5,1], [1,5,2]
// [2,3,1]: 已选0，从右选 t=3 -> vis={3}, ans=1
// [4,5,1]: 已选0，从右选 t=5 -> vis={3,5}, ans=2
// [1,5,2]: 区间内 t=3,5 已选，剩余 duration=0 -> 最终 ans=2
//
// 【复杂度分析】
// 时间复杂度：O(n log n + n * M)，空间复杂度：O(M)，其中 M = 2010 为时间轴上界。
// ============================================================================

impl Solution {
    pub fn find_minimum_time(tasks: Vec<Vec<i32>>) -> i32 {
        let mut tasks = tasks;
        // 按任务结束时间升序排序
        tasks.sort_by(|a, b| a[1].cmp(&b[1]));
        let mut vis = vec![0; 2010];
        let mut ans = 0;

        for task in tasks {
            let start = task[0] as usize;
            let end = task[1] as usize;
            // 扣除区间内已开机的时间点数，得到剩余需求
            let mut duration = task[2] - vis[start..=end].iter().sum::<i32>();
            let mut i = end;

            // 从区间右端向左贪心补足剩余开机时间
            while i >= start && duration > 0 {
                if vis[i] == 0 {
                    duration -= 1;
                    vis[i] = 1;
                    ans += 1;
                }
                i -= 1;
            }
        }

        ans
    }
}
