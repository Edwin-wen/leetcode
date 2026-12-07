// clang-format off
// ============================================================================
// 454. 四数相加 II - 方法一：分组哈希表
//
// 【题目描述】
// 给你四个整数数组 nums1、nums2、nums3 和 nums4 ，数组长度都是 n ，请你计算有多少个元组 (i, j, k, l) 能满足：
//
// - 0 <= i, j, k, l < n
//
// - nums1[i] + nums2[j] + nums3[k] + nums4[l] == 0
//
// 示例 1：
//
// 输入：nums1 = [1,2], nums2 = [-2,-1], nums3 = [-1,2], nums4 = [0,2]
// 输出：2
// 解释：
// 两个元组如下：
// 1. (0, 0, 0, 1) -> nums1[0] + nums2[0] + nums3[0] + nums4[1] = 1 + (-2) + (-1) + 2 = 0
// 2. (1, 1, 0, 0) -> nums1[1] + nums2[1] + nums3[0] + nums4[0] = 2 + (-1) + (-1) + 0 = 0
//
// 示例 2：
//
// 输入：nums1 = [0], nums2 = [0], nums3 = [0], nums4 = [0]
// 输出：1
//
// 提示：
//
// - n == nums1.length
//
// - n == nums2.length
//
// - n == nums3.length
//
// - n == nums4.length
//
// - 1 <= n <= 200
//
// - -2^28 <= nums1[i], nums2[i], nums3[i], nums4[i] <= 2^28
//
// 【算法思路】
// 直接枚举四个数组需要 O(n^4) 时间，可将四个数组分成两组：(nums1, nums2) 与 (nums3, nums4)，将 a + b + c + d = 0 转化为 (a + b) = -(c + d)。
// 首先用二重循环遍历 nums1 和 nums2，利用哈希表 cnt 统计所有两数之和 a + b 出现的次数。
// 随后再用二重循环遍历 nums3 和 nums4，对于每一对 (c, d)，在哈希表中查询 -(c + d) 的出现次数并累加到结果 ans 中。
//
// 【图示推演】
// 以 nums1=[1,2], nums2=[-2,-1], nums3=[-1,2], nums4=[0,2] 为例：
// 1) 统计 nums1+nums2: cnt = {-1:1 (1-2), 0:2 (1-1, 2-2), 1:1 (2-1)}
// 2) 枚举 nums3+nums4 的相反数 -(c+d):
//    (-1,0) -> -( -1 ) = 1, cnt[1]=1 -> ans=1
//    (-1,2) -> -(  1 ) = -1, cnt[-1]=1 -> ans=2
//    (2,0) -> -2(无), (2,2) -> -4(无)，最终返回 2。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，两次二重循环各耗时 O(n^2)，哈希表操作均摊 O(1)。
// 空间复杂度：O(n^2)，最坏情况下 nums1 + nums2 有 n^2 个不同的和。
// ============================================================================
// clang-format on

class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        Map<Integer, Integer> cnt = new HashMap<>();
        // 记录前两组数组所有二元组之和的出现次数
        for (int a : nums1) {
            for (int b : nums2) {
                cnt.merge(a + b, 1, Integer::sum);
            }
        }
        int ans = 0;
        // 遍历后两组数组，查询 -(c + d) 对应的组合数并累加
        for (int c : nums3) {
            for (int d : nums4) {
                // 未命中时默认为 0
                ans += cnt.getOrDefault(-(c + d), 0);
            }
        }
        return ans;
    }
}