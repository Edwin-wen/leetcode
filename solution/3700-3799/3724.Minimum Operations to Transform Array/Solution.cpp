// clang-format off
// ============================================================================
// 3724. 转换数组的最少操作次数 - 方法一：贪心
//
// 【算法思路】
// 前 n 个位置必须分别从 nums1[i] 调整到 nums2[i]，至少需要累加所有 |nums1[i] - nums2[i]|。
// 第 n+1 个元素 nums2[n] 必须通过一次追加操作产生（代价 1）。
// 若某对 (nums1[i], nums2[i]) 构成的闭区间 [y, x] 包含 nums2[n]，则在其变化途中顺便追加即可，无需额外增减代价；
// 否则需额外付出 nums2[n] 到所有区间端点的最小距离 d。
//
// 【图示推演】
// 以 nums1 = [2, 8], nums2 = [1, 7, 3] 为例，目标追加值 nums2[2] = 3：
// i = 0: 区间 [1, 2]，差值 1，距 3 最近端点为 2（d = 1），未覆盖 3
// i = 1: 区间 [7, 8]，差值 1，距 3 最近端点为 7（d = min(1, 4) = 1），未覆盖 3
// 最终：基础代价 1(追加) + 1 + 1 = 3，因 ok = false 额外加 d = 1，总计 4。
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历数组即可完成统计。
// 空间复杂度：O(1)，仅使用常数个辅助变量。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minOperations(vector<int>& nums1, vector<int>& nums2) {
        // 初始化为 1，计入必需的一次追加操作
        long long ans = 1;
        int n = nums1.size();
        bool ok = false;
        int d = 1 << 30;
        for (int i = 0; i < n; ++i) {
            int x = max(nums1[i], nums2[i]);
            int y = min(nums1[i], nums2[i]);
            // 累加将 nums1[i] 变为 nums2[i] 的基础操作次数
            ans += x - y;
            // 维护 nums2[n] 到当前区间端点的最小额外调整距离
            d = min(d, min(abs(x - nums2[n]), abs(y - nums2[n])));
            // 若 nums2[n] 落在 [y, x] 内，可在变化途中顺便追加
            ok = ok || (nums2[n] >= y && nums2[n] <= x);
        }
        if (!ok) {
            // 若没有任何区间覆盖 nums2[n]，补加最小额外距离 d
            ans += d;
        }
        return ans;
    }
};
