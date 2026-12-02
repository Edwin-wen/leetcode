// clang-format off
// ============================================================================
// 2143. 在两个数组的区间中选取数字 - 方法一：动态规划
// 【算法思路】
// 定义 f[i][j] 表示以位置 i 结尾、且从 nums1 选出的和减去从 nums2 选出的和为 j - s2 的方案数（平移 s2 = sum(nums2) 保证下标非负）。
// 每个位置 i 既可以单独作为新区间起点（贡献 f[i][a + s2] += 1 与 f[i][-b + s2] += 1），也可以接在 i - 1 的区间后（选 nums1[i] 从 j - a 转移，选 nums2[i] 从 j + b 转移）；最终累加所有 f[i][s2]（即差值为 0）。
// 【图示推演】
// 以 nums1 = [1, 2, 5], nums2 = [2, 6, 3] 为例 (s2 = 11，平衡态对应下标 11)：
//   i = 0: 差值 +1 (选1) 与 -2 (选2)
//   i = 1: 选 nums1[1]=2 接在 -2 后 -> 差值 0 (计数 +1)
//   i = 2: 两条路径在 i=2 处差值归 0 (计数 +2) -> 总计 3 个平衡区间
// 【复杂度分析】
// 时间复杂度：O(n * (s1 + s2))，空间复杂度：O(n * (s1 + s2))，其中 s1、s2 分别为两数组元素之和。
// ============================================================================
// clang-format on

class Solution {
public:
    int countSubranges(vector<int>& nums1, vector<int>& nums2) {
        int n = nums1.size();
        int s1 = accumulate(nums1.begin(), nums1.end(), 0);
        int s2 = accumulate(nums2.begin(), nums2.end(), 0);
        int f[n][s1 + s2 + 1];
        memset(f, 0, sizeof(f));
        int ans = 0;
        const int mod = 1e9 + 7;
        for (int i = 0; i < n; ++i) {
            int a = nums1[i], b = nums2[i];
            // 位置 i 单独作为新区间起点，分别选 nums1[i] 和 nums2[i]
            f[i][a + s2]++;
            f[i][-b + s2]++;
            if (i) {
                for (int j = 0; j <= s1 + s2; ++j) {
                    if (j >= a) {
                        // 将位置 i 接在以 i-1 结尾的区间后，选 nums1[i] 使差值增加 a
                        f[i][j] = (f[i][j] + f[i - 1][j - a]) % mod;
                    }
                    if (j + b <= s1 + s2) {
                        f[i][j] = (f[i][j] + f[i - 1][j + b]) % mod;
                    }
                }
            }
            // 累加所有以 i 结尾且差值为 0（平移后为 s2）的平衡区间数
            ans = (ans + f[i][s2]) % mod;
        }
        return ans;
    }
};