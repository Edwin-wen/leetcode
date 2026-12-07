// clang-format off
// ============================================================================
// 2321. 拼接数组的最大分数 - 方法一：差分 + 最大子数组和（Kadane）
// 【题目描述】
// 给你两个下标从 0 开始的整数数组 nums1 和 nums2 ，长度都是 n 。
//
// 你可以选择两个整数 left 和 right ，其中 0 <= left <= right < n ，接着 交换 两个子数组 nums1[left...right] 和 nums2[left...right] 。
//
// - 例如，设 nums1 = [1,2,3,4,5] 和 nums2 = [11,12,13,14,15] ，整数选择 left = 1 和 right = 2，那么 nums1 会变为 [1,12,13,4,5] 而 nums2 会变为 [11,2,3,14,15] 。
//
// 你可以选择执行上述操作 一次 或不执行任何操作。
//
// 数组的 分数 取 sum(nums1) 和 sum(nums2) 中的最大值，其中 sum(arr) 是数组 arr 中所有元素之和。
//
// 返回 可能的最大分数 。
//
// 子数组 是数组中连续的一个元素序列。arr[left...right] 表示子数组包含 nums 中下标 left 和 right 之间的元素（含 下标 left 和 right 对应元素）。
//
// 示例 1：
//
// 输入：nums1 = [60,60,60], nums2 = [10,90,10]
// 输出：210
// 解释：选择 left = 1 和 right = 1 ，得到 nums1 = [60,90,60] 和 nums2 = [10,60,10] 。
// 分数为 max(sum(nums1), sum(nums2)) = max(210, 80) = 210 。
//
// 示例 2：
//
// 输入：nums1 = [20,40,20,70,30], nums2 = [50,20,50,40,20]
// 输出：220
// 解释：选择 left = 3 和 right = 4 ，得到 nums1 = [20,40,20,40,20] 和 nums2 = [50,20,50,70,30] 。
// 分数为 max(sum(nums1), sum(nums2)) = max(140, 220) = 220 。
//
// 示例 3：
//
// 输入：nums1 = [7,11,13], nums2 = [1,1,1]
// 输出：31
// 解释：选择不交换任何子数组。
// 分数为 max(sum(nums1), sum(nums2)) = max(31, 3) = 31 。
//
// 提示：
//
// - n == nums1.length == nums2.length
//
// - 1 <= n <= 10^5
//
// - 1 <= nums1[i], nums2[i] <= 10^4
//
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