// clang-format off
// ============================================================================
// 2035. 将数组分成两个数组并最小化数组和的差 - 方法一：折半搜索 + 排序二分
//
// 【算法思路】
// 数组长度 2n <= 30，直接枚举 C(30, 15) 过高；将其均分为左右两半，每半长度 n <= 15，可分别用 2^n 二进制枚举所有子集。
// 对每一半，按选入第一个数组的元素个数 cnt 分组，记录「选入第一个数组的和 减去 选入第二个数组的和」的差值 s，分别存入 f[cnt] 与 g[cnt]。
// 若左半选 i 个，则右半必须选 n - i 个，总差值为 a + b；将 g[n - i] 排序后，对每个 a in f[i] 二分查找最接近 -a 的元素，用 |a + b| 更新最小绝对差。
//
// 【图示推演】
// 以 nums = [3, 9, 7, 3] (n = 2) 为例，左半 [3, 9]，右半 [7, 3]：
//   f[1] = {-6, 6} (选3减9=-6, 选9减3=6)
//   g[1] = {-4, 4} (选3减7=-4, 选7减3=4)
//   对 a=6 in f[1] 二分找 -6，最近为 -4 -> |6 + (-4)| = 2 ==> 最小差为 2
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，其中 2n 为数组长度，折半枚举与排序二分均为 O(n * 2^n)。
// 空间复杂度：O(2^n)。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumDifference(vector<int>& nums) {
        int n = nums.size() >> 1;
        vector<vector<int>> f(n + 1), g(n + 1);
        // 折半二进制枚举左右两半的所有选法，按选中个数分组记录差值
        for (int i = 0; i < (1 << n); ++i) {
            int s = 0, cnt = 0;
            int s1 = 0, cnt1 = 0;
            for (int j = 0; j < n; ++j) {
                if (i & (1 << j)) {
                    s += nums[j];
                    ++cnt;
                    s1 += nums[n + j];
                    ++cnt1;
                } else {
                    s -= nums[j];
                    s1 -= nums[n + j];
                }
            }
            f[cnt].push_back(s);
            g[cnt1].push_back(s1);
        }
        for (int i = 0; i <= n; ++i) {
            // 对各分组差值排序，便于后续二分查找最接近相反数的配对
            sort(f[i].begin(), f[i].end());
            sort(g[i].begin(), g[i].end());
        }
        int ans = INT_MAX;
        for (int i = 0; i <= n; ++i) {
            for (int a : f[i]) {
                int left = 0, right = g[n - i].size() - 1;
                int b = -a;
                while (left < right) {
                    int mid = (left + right) >> 1;
                    // 在 g[n - i] 中二分查找首个 >= -a 的值，并检查其左侧相邻元素
                    if (g[n - i][mid] >= b)
                        right = mid;
                    else
                        left = mid + 1;
                }
                ans = min(ans, abs(a + g[n - i][left]));
                if (left > 0) ans = min(ans, abs(a + g[n - i][left - 1]));
            }
        }
        return ans;
    }
};