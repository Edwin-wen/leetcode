// clang-format off
// ============================================================================
// 1723. 完成所有工作的最短时间 - 方法一：DFS 回溯 + 降序剪枝
//
// 【算法思路】
// 由于工作数量 n <= 12、工人数 k <= 12，可通过回溯搜索所有分配方案并配合强剪枝求最小的最大工作时间：
// 1. 降序排序优化：优先分配耗时最长的工作，能更早达到较紧的上界 ans，大幅提前触发剪枝。
// 2. 最优性剪枝：若当前工人 j 接下 jobs[i] 后的总耗时 cnt[j] + jobs[i] >= ans，则不可能得到更优解，直接跳过。
// 3. 对称性剪枝：若回溯后 cnt[j] == 0，说明工人 j 原本空闲；后续未分配工作的空闲工人与之完全等价，直接 break 避免重复搜索。
//
// 【图示推演】
// 例：jobs = [1, 2, 4, 7, 8], k = 2
//   降序排列：jobs = [8, 7, 4, 2, 1]
//   i=0(8): 仅分给工人0 -> cnt=[8, 0]（回溯后 cnt[0]==0 触发对称剪枝，不再试工人1）
//   i=1(7): 试工人0 -> [15, 0]；试工人1 -> [8, 7]
//   在 [8, 7] 分支下继续分配 4, 2, 1 可得 [8+2+1, 7+4] = [11, 11]，更新 ans = 11
//   后续任何使某工人 >= 11 的分支均被剪枝，最终返回 11
//
// 【复杂度分析】
// - 时间复杂度：最坏情况 O(k^n)，配合降序排序、最优性剪枝与空闲工人对称剪枝，实际搜索状态远小于上界。
// - 空间复杂度：O(n + k)，用于存储工人工作量数组 cnt 与深度为 n 的递归栈。
// ============================================================================
// clang-format on

class Solution {
    private int[] cnt;
    private int ans;
    private int[] jobs;
    private int k;

    public int minimumTimeRequired(int[] jobs, int k) {
        this.k = k;
        Arrays.sort(jobs);
        // 反转数组实现降序排列，优先分配耗时大的工作
        for (int i = 0, j = jobs.length - 1; i < j; ++i, --j) {
            int t = jobs[i];
            jobs[i] = jobs[j];
            jobs[j] = t;
        }
        this.jobs = jobs;
        cnt = new int[k];
        ans = 0x3f3f3f3f;
        dfs(0);
        return ans;
    }

    private void dfs(int i) {
        if (i == jobs.length) {
            int mx = 0;
            for (int v : cnt) {
                mx = Math.max(mx, v);
            }
            // 分配完所有工作，更新最小的最大工作时间
            ans = Math.min(ans, mx);
            return;
        }
        for (int j = 0; j < k; ++j) {
            // 最优性剪枝：不优于当前答案则跳过
            if (cnt[j] + jobs[i] >= ans) {
                continue;
            }
            cnt[j] += jobs[i];
            dfs(i + 1);
            cnt[j] -= jobs[i];
            // 对称性剪枝：当前工人原本为空，后续空工人等价直接跳出
            if (cnt[j] == 0) {
                break;
            }
        }
    }
}