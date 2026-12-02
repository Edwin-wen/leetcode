// clang-format off
// ============================================================================
// 918. 环形子数组的最大和 - 方法一：维护前缀最值
//
// 【算法思路】
// 1. 环形数组的最大非空子数组和分两种情况：① 不跨越首尾边界，即普通最大子数组和 ans；② 跨越首尾边界，等价于数组总和 s 减去中间的最小子数组和 smi。
// 2. 一次遍历维护当前前缀和 s、历史最小前缀和 pmi（初始 0，允许从下标 0 开始）、历史最大前缀和 pmx（初始 -inf，确保最小子数组不包含整个数组，从而跨越子数组非空）。
// 3. 每步依次更新 ans = max(ans, s - pmi)、smi = min(smi, s - pmx)，再更新 pmi 与 pmx；最终返回 max(ans, s - smi)。
//
// 【图示推演】
// 以 nums = [5, -3, 5] 为例（初始 pmi=0, pmx=-inf, ans=-inf, smi=inf）：
//   x=5 : s=5, ans=5, smi=inf, pmi=0, pmx=5
//   x=-3: s=2, ans=5, smi=min(inf, 2-5)=-3, pmi=0, pmx=5
//   x=5 : s=7, ans=7, smi=-3, pmi=0, pmx=7
//   返回 max(ans=7, s - smi = 7 - (-3) = 10) = 10。
//
// 【复杂度分析】
// - 时间复杂度：O(n)，单次遍历数组。
// - 空间复杂度：O(1)，仅维护常数个前缀统计变量。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxSubarraySumCircular(vector<int>& nums) {
        const int inf = 1 << 30;
        int pmi = 0, pmx = -inf;
        int ans = -inf, s = 0, smi = inf;
        for (int x : nums) {
            s += x;
            // 情况一：当前前缀和减去最小前缀和，更新普通最大子数组和
            ans = max(ans, s - pmi);
            // 情况二：当前前缀和减去最大前缀和，更新中间最小子数组和
            smi = min(smi, s - pmx);
            pmi = min(pmi, s);
            pmx = max(pmx, s);
        }
        // 取不跨越边界与跨越边界两种情况的较大值
        return max(ans, s - smi);
    }
};