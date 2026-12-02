// clang-format off
// ============================================================================
// 2321. 拼接数组的最大分数 - 方法一：差分 + 最大子数组和（Kadane）
// 【算法思路】
// 若交换区间 [left, right]，则 nums2 的元素和变化量为 sum(nums1[i] - nums2[i])（i ∈ [left, right]）。
// 因此要使交换后 nums2 的和最大，等价于求差分数组 nums1[i] - nums2[i] 的最大子数组和（Kadane 算法），记为 f(nums1, nums2)。
// 对称地，nums1 交换后的最大和为 s1 + f(nums2, nums1)，取两者最大值即可。
// 【图示推演】
// nums1 = [60, 60, 60] (s1=180), nums2 = [10, 90, 10] (s2=110)
// 差分 nums2 - nums1 = [-50, +30, -50] -> 最大子段和 f(nums2, nums1) = 30
// 差分 nums1 - nums2 = [+50, -30, +50] -> 最大子段和 f(nums1, nums2) = 70
// 答案 = max(s2 + 70, s1 + 30) = max(180, 210) = 210
// 【复杂度分析】
// 时间复杂度：O(n)，分别求和及两次 Kadane 线性扫描。
// 空间复杂度：O(1)（C++/Go/Java）或 O(n)（Python 构造了差分列表）。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumsSplicedArray(vector<int>& nums1, vector<int>& nums2) {
        int s1 = 0, s2 = 0, n = nums1.size();
        for (int i = 0; i < n; ++i) {
            s1 += nums1[i];
            s2 += nums2[i];
        }
        // 分别计算给 nums2 和给 nums1 带来最大增益后的总和并取大
        return max(s2 + f(nums1, nums2), s1 + f(nums2, nums1));
    }

    int f(vector<int>& nums1, vector<int>& nums2) {
        int t = nums1[0] - nums2[0];
        int mx = t;
        for (int i = 1; i < nums1.size(); ++i) {
            int v = nums1[i] - nums2[i];
            // Kadane 算法：若当前子段和为正继续累加，否则从当前差值重新开始
            if (t > 0)
                t += v;
            else
                t = v;
            // 维护差分数组的最大连续子数组和 mx
            mx = max(mx, t);
        }
        return mx;
    }
};