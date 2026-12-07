// clang-format off
// ============================================================================
// 1577. 数的平方等于两数乘积的方法数 - 方法二：哈希表 + 枚举优化
//
// 【题目描述】
// 给你两个整数数组 nums1 和 nums2 ，请你返回根据以下规则形成的三元组的数目（类型 1 和类型 2 ）：
//
// - 类型 1：三元组 (i, j, k) ，如果 nums1[i]^2 == nums2[j] * nums2[k] 其中 0 <= i < nums1.length 且 0 <= j < k < nums2.length
//
// - 类型 2：三元组 (i, j, k) ，如果 nums2[i]^2 == nums1[j] * nums1[k] 其中 0 <= i < nums2.length 且 0 <= j < k < nums1.length
//
// 示例 1：
//
// 输入：nums1 = [7,4], nums2 = [5,2,8,9]
// 输出：1
// 解释：类型 1：(1,1,2), nums1[1]^2 = nums2[1] * nums2[2] (4^2 = 2 * 8)
//
// 示例 2：
//
// 输入：nums1 = [1,1], nums2 = [1,1,1]
// 输出：9
// 解释：所有三元组都符合题目要求，因为 1^2 = 1 * 1
// 类型 1：(0,0,1), (0,0,2), (0,1,2), (1,0,1), (1,0,2), (1,1,2), nums1[i]^2 = nums2[j] * nums2[k]
// 类型 2：(0,0,1), (1,0,1), (2,0,1), nums2[i]^2 = nums1[j] * nums1[k]
//
// 示例 3：
//
// 输入：nums1 = [7,7,8,3], nums2 = [1,2,9,7]
// 输出：2
// 解释：有两个符合题目要求的三元组
// 类型 1：(3,0,2), nums1[3]^2 = nums2[0] * nums2[2]
// 类型 2：(3,0,1), nums2[3]^2 = nums1[0] * nums1[1]
//
// 示例 4：
//
// 输入：nums1 = [4,7,9,11,23], nums2 = [3,5,1024,12,18]
// 输出：0
// 解释：不存在符合题目要求的三元组
//
// 提示：
//
// - 1 <= nums1.length, nums2.length <= 1000
//
// - 1 <= nums1[i], nums2[i] <= 10^5
//
// 【算法思路】
// 1. 仅用哈希表 cnt1、cnt2 统计两数组中每个单个元素的出现频次，将空间降至线性。
// 2. 枚举一侧元素 x 以及另一侧频次表中的 (y, v1)：若 y 整除 x^2，令 z = x^2 / y 并查得其频次 v2。
// 3. 若 y == z 则贡献 v1 * (v2 - 1)，否则贡献 v1 * v2；由于有序对 (j, k) 与 (k, j) 各计一次，最后除以 2 即可。
//
// 【图示推演】
// nums1 = [1, 1], nums2 = [1, 1, 1] -> cnt1={1:2}, cnt2={1:3}
// 类型 1: 每个 x=1 对应 y=1, z=1(v1=3, v2=3) -> 2 * (3 * 2) / 2 = 6
// 类型 2: 每个 x=1 对应 y=1, z=1(v1=2, v2=2) -> 3 * (2 * 1) / 2 = 3
// 总计: 6 + 3 = 9
//
// 【复杂度分析】
// - 时间复杂度：O(m * n)，其中 m、n 分别为两数组长度。
// - 空间复杂度：O(m + n)，哈希表仅存储单个元素的频次。
// ============================================================================
// clang-format on

class Solution {
    public int numTriplets(int[] nums1, int[] nums2) {
        var cnt1 = count(nums1);
        var cnt2 = count(nums2);
        return cal(cnt1, nums2) + cal(cnt2, nums1);
    }

    private Map<Integer, Integer> count(int[] nums) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            cnt.merge(x, 1, Integer::sum);
        }
        return cnt;
    }

    private int cal(Map<Integer, Integer> cnt, int[] nums) {
        long ans = 0;
        for (int x : nums) {
            for (var e : cnt.entrySet()) {
                int y = e.getKey(), v1 = e.getValue();
                // 计算与 y 配对的另一因子 z = x^2 / y，并校验整除与 int 范围
                long z = 1L * x * x / y;
                if (y * z == 1L * x * x && z == (int) z) {
                    int v2 = cnt.getOrDefault((int) z, 0);
                    // 若 y == z 不能选同一位置，故乘以 v2 - 1
                    ans += v1 * (y == z ? v2 - 1 : v2);
                }
            }
        }
        // 有序对 (j, k) 与 (k, j) 重复统计，除以 2 得无序对数
        return (int) (ans / 2);
    }
}
