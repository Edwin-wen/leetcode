// clang-format off
// ============================================================================
// 3269. 构建两个递增数组 - 方法一：动态规划
// 【算法思路】
// 定义 f[i][j] 表示已填好 nums1 前 i 个元素与 nums2 前 j 个元素时，已使用过的最大正整数的最小值（初始 f[0][0] = 0）。
// 辅助函数 nxt(x, y) 返回严格大于 x 且奇偶性与 y 相同的最小正整数：若 (x & 1) ^ y == 1 则为 x + 1，否则为 x + 2。状态转移时，最后一个填入的数要么来自 nums1[i-1]，要么来自 nums2[j-1]，两者取较小值。
// 【图示推演】
// 以 nums1 = [0, 1], nums2 = [1] 为例（0 填偶数，1 填奇数）：
// f[0][0] = 0 -> f[1][0] = nxt(0,0) = 2, f[0][1] = nxt(0,1) = 1
// f[1][1] = min(nxt(1,0)=2, nxt(2,1)=3) = 2
// f[2][1] = min(nxt(f[1][1]=2,1)=3, nxt(f[2][0]=3,1)=5) = 3。
// 【复杂度分析】
// 时间复杂度 O(mn)，空间复杂度 O(mn)，其中 m、n 分别为 nums1 和 nums2 的长度。
// ============================================================================
// clang-format on

class Solution {
public:
    int minLargest(vector<int>& nums1, vector<int>& nums2) {
        int m = nums1.size(), n = nums2.size();
        int f[m + 1][n + 1];
        memset(f, 0, sizeof(f));
        auto nxt = [](int x, int y) -> int {
            // 求大于 x 且奇偶性与 y 相同的最小正整数
            return (x & 1 ^ y) == 1 ? x + 1 : x + 2;
        };
        for (int i = 1; i <= m; ++i) {
            // 边界初始化：仅填充 nums1 前 i 个元素
            f[i][0] = nxt(f[i - 1][0], nums1[i - 1]);
        }
        for (int j = 1; j <= n; ++j) {
            f[0][j] = nxt(f[0][j - 1], nums2[j - 1]);
        }
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                int x = nxt(f[i - 1][j], nums1[i - 1]);
                // 最后一个元素来自 nums1[i-1] 或 nums2[j-1]，取最大值的较小者
                int y = nxt(f[i][j - 1], nums2[j - 1]);
                f[i][j] = min(x, y);
            }
        }
        return f[m][n];
    }
};
