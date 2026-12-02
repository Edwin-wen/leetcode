// clang-format off
// ============================================================================
// 644. 子数组最大平均数 II - 方法一：二分查找 + 前缀和判定
//
// 【算法思路】
// 题目要求长度至少为 k 的连续子数组的最大平均数，平均值具备单调性：若存在某个长度 >= k 的子数组平均数 >= v，则最大平均数 >= v；反之最大平均数 < v。因此可以在 [min(nums), max(nums)] 区间内对答案 v 进行实数二分，直到区间长度小于精度阈值 eps = 1e-5。
// 判定函数 check(v) 判断是否存在长度 >= k 的子数组使得其均值 >= v：将每个元素减去 v，问题转化为是否存在长度 >= k 的子数组其元素和 >= 0。
// 具体做法是：先计算前 k 项减去 v 的和 s，若 s >= 0 则直接成立；之后从 i = k 开始向后推进，s 维护前缀和 pre[i]，t 维护前缀和 pre[i - k]，mi 记录 pre[0..i-k] 的最小值（初值为 0 对应空前缀）。只要存在 s >= mi，即 pre[i] - mi >= 0，就说明存在长度 >= k 的非负和子数组。
//
// 【图示推演】
// 示例：nums = [1, 12, -5, -6, 50, 3], k = 4，检验 v = 12.75：
// 差值序列 nums[i] - 12.75 = [-11.75, -0.75, -17.75, -18.75, 37.25, -9.75]
// 前 4 项和 s = -49.0 < 0，初值 t = 0, mi = 0
// i = 4: s = -49.0 + 37.25 = -11.75, t = -11.75, mi = min(0, -11.75) = -11.75
// 此时 s = -11.75 >= mi = -11.75，对应子数组 [12, -5, -6, 50] 的和为 0，check(12.75) 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n log((M - m) / eps))，其中 n 为数组长度，M、m 分别为数组最大值与最小值，eps = 1e-5；每次二分校验耗时 O(n)。
// - 空间复杂度：O(1)，校验过程仅使用常数个浮点变量维护前缀和与前缀最小值。
// ============================================================================
// clang-format on

class Solution {
public:
    double findMaxAverage(vector<int>& nums, int k) {
        double eps = 1e-5;
        // 二分的初始上下界分别为数组最小值与最大值
        double l = *min_element(nums.begin(), nums.end());
        double r = *max_element(nums.begin(), nums.end());
        // 判定是否存在长度 >= k 且平均值 >= v 的连续子数组
        auto check = [&](double v) {
            double s = 0;
            // 计算前 k 个元素减去 v 的累加和 s
            for (int i = 0; i < k; ++i) {
                s += nums[i] - v;
            }
            if (s >= 0) {
                return true;
            }
            double t = 0;
            double mi = 0;
            for (int i = k; i < nums.size(); ++i) {
                // 同步推进右端前缀和 s 与左侧间距为 k 的前缀和 t
                s += nums[i] - v;
                t += nums[i - k] - v;
                // mi 维护 [0, i-k] 范围内的最小前缀和，s >= mi 即存在合法子数组
                mi = min(mi, t);
                if (s >= mi) {
                    return true;
                }
            }
            return false;
        };
        // 实数二分直到区间宽度小于误差要求 1e-5
        while (r - l >= eps) {
            double mid = (l + r) / 2;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid;
            }
        }
        return l;
    }
};