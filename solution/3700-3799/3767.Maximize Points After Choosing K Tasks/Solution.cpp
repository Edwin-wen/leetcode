// clang-format off
// ============================================================================
// 3767. 选择 K 个任务的最大总分数 - 方法一：贪心 + 排序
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
