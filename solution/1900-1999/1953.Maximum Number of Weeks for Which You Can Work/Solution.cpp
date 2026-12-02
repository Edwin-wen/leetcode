// clang-format off
// ============================================================================
// 1953. 你可以工作的最大周数 - 方法一：贪心
//
// 【算法思路】
// 记所有项目的阶段任务总数为 s，任务数最多的单个项目为 mx，其余所有项目的任务数之和为 rest = s - mx。
// 由于不能连续两周做同一个项目，最多只能用其余项目的 rest 个任务去隔开最多项目的任务。
// 若 mx > rest + 1，则最多项目无法全部插入，最多工作 rest * 2 + 1 周；否则一定能交错排完所有任务，共工作 s 周。
//
// 【图示推演】
// 以 milestones = [5, 2, 1] 为例：
//   mx = 5, s = 8, rest = 8 - 5 = 3
//   mx(5) > rest + 1(4)，交错排列：0, 1, 0, 1, 0, 2, 0（共 7 周），剩余 1 个项目 0 无法继续
// 返回 rest * 2 + 1 = 7。
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历求最大值与总和。
// 空间复杂度：O(1)，仅使用常数个变量。
// ============================================================================
// clang-format on

class Solution {
public:
    long long numberOfWeeks(vector<int>& milestones) {
        int mx = *max_element(milestones.begin(), milestones.end());
        long long s = accumulate(milestones.begin(), milestones.end(), 0LL);
        // 计算除最大项目外的其余所有项目任务数之和 rest
        long long rest = s - mx;
        // 最大项目超过 rest + 1 时最多交错完成 2 * rest + 1 周，否则全部完成
        return mx > rest + 1 ? rest * 2 + 1 : s;
    }
};