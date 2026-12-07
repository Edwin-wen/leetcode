// clang-format off
// ============================================================================
// 3767. 选择 K 个任务的最大总分数 - 方法一：贪心 + 排序
//
// 【题目描述】
// 给你两个整数数组 technique1 和 technique2，长度均为 n，其中 n 代表需要完成的任务数量。
//
// - 如果第 i 个任务使用技巧 1 完成，你将获得 technique1[i] 分。
//
// - 如果使用技巧 2 完成，你将获得 technique2[i] 分。
//
// 此外给你一个整数 k，表示 必须 使用技巧 1 完成的 最少 任务数量。
//
// 你 必须 使用技巧 1 完成 至少 k 个任务（不需要是前 k 个任务）。
//
// 剩余的任务可以使用 任一 技巧完成。
//
// 返回一个整数，表示你能获得的 最大总分数。
//
// 示例 1：
//
// 输入：technique1 = [5,2,10], technique2 = [10,3,8], k = 2
//
// 输出：22
//
// 解释：
//
// 我们必须使用 technique1 完成至少 k = 2 个任务。
//
// 选择 technique1[1] 和 technique1[2]（使用技巧 1 完成），以及 technique2[0]（使用技巧 2 完成），可以获得最大分数：2 + 10 + 10 = 22。
//
// 示例 2：
//
// 输入：technique1 = [10,20,30], technique2 = [5,15,25], k = 2
//
// 输出：60
//
// 解释：
//
// 我们必须使用 technique1 完成至少 k = 2 个任务。
//
// 选择所有任务都使用技巧 1 完成，可以获得最大分数：10 + 20 + 30 = 60。
//
// 示例 3：
//
// 输入：technique1 = [1,2,3], technique2 = [4,5,6], k = 0
//
// 输出：15
//
// 解释：
//
// 由于 k = 0，我们不需要选择任何使用 technique1 的任务。
//
// 选择所有任务都使用技巧 2 完成，可以获得最大分数：4 + 5 + 6 = 15。
//
// 提示：
//
// - 1 <= n == technique1.length == technique2.length <= 10^5
//
// - 1 <= technique1[i], technique2[i] <= 10^5
//
// - 0 <= k <= n
//
// 【算法思路】
// 先假设所有 n 个任务都使用技巧 2 完成，得到基准总分 sum(technique2)。
// 将第 i 个任务改用技巧 1 完成带来的净收益为 diff[i] = technique1[i] - technique2[i]。将下标数组 idx 按 diff[i] 从大到小排序。
// 由于至少有 k 个任务必须使用技巧 1，先将净收益最大的前 k 个任务强制切换为技巧 1；对于剩余的 n - k 个任务，只要满足 technique1[i] >= technique2[i]（净收益非负），也切换为技巧 1。
//
// 【图示推演】
// 以 technique1 = [5, 2, 10], technique2 = [10, 3, 8], k = 2 为例：
// 初始全选技巧 2: ans = 10 + 3 + 8 = 21
// 各任务净收益 diff: idx=0 -> -5, idx=1 -> -1, idx=2 -> +2
// 按 diff 降序排序后的下标: [2, 1, 0]
// 强制切换前 k=2 个 (idx=2, 1): ans = 21 + 2 + (-1) = 22
// 检查剩余 idx=0: diff=-5 < 0 不切换 -> 最终返回 22。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，瓶颈在于对任务下标按净收益排序。
// 空间复杂度：O(n)，用于存储下标数组 idx。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maxPoints(vector<int>& technique1, vector<int>& technique2, int k) {
        int n = technique1.size();
        vector<int> idx(n);
        iota(idx.begin(), idx.end(), 0);

        // 按改用技巧 1 的净收益 technique1[i] - technique2[i] 降序排列下标
        sort(idx.begin(), idx.end(), [&](int i, int j) {
            return (technique1[j] - technique2[j]) < (technique1[i] - technique2[i]);
        });

        long long ans = 0;
        for (int x : technique2) {
            ans += x;
        }

        // 先将净收益最大的前 k 个任务强制切换为技巧 1
        for (int i = 0; i < k; i++) {
            int index = idx[i];
            ans -= technique2[index];
            ans += technique1[index];
        }

        for (int i = k; i < n; i++) {
            int index = idx[i];
            // 剩余任务中只要技巧 1 分数不低于技巧 2，也切换为技巧 1
            if (technique1[index] >= technique2[index]) {
                ans -= technique2[index];
                ans += technique1[index];
            }
        }

        return ans;
    }
};
