// clang-format off
// ============================================================================
// 2170. 使数组变成交替数组的最少操作数 - 方法一：维护奇偶位置的计数
//
// 【算法思路】
// 交替数组要求所有偶数下标值相等（设为 x）、所有奇数下标值相等（设为 y），且 x != y。最少修改次数等价于 n 减去最多可保留的原元素个数。
// 分别统计偶数下标与奇数下标中出现次数最多的前两个元素及其频次 (k1, c1, k2, c2)：若偶、奇众数不同（a0 != b0），直接保留两者，操作数为 n - (a1 + b1)；若相同，则必须在「偶众数 + 奇次众数」与「偶次众数 + 奇众数」中取保留更多者，操作数为 n - max(a1 + b3, a3 + b1)。
//
// 【图示推演】
// 以 nums = [1, 2, 2, 2, 2] (n = 5) 为例：
//   偶数位 [1, 2, 2] -> 众数 2(频2)，次众数 1(频1)
//   奇数位 [2, 2]    -> 众数 2(频2)，次众数 0(频0)
//   两者众数均为 2 (冲突) -> 比较 max(2+0, 1+2) = 3
//   最少操作数 = 5 - 3 = 2（变为 [1, 2, 1, 2, 1]）
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为数组 nums 的长度，奇偶位各线性统计一次。
// - 空间复杂度：O(n)，哈希表存储奇偶位置元素的出现频次。
// ============================================================================
// clang-format on

class Solution {
    public int minimumOperations(int[] nums) {
        int[] a = f(nums, 0);
        int[] b = f(nums, 1);
        int n = nums.length;
        // 偶、奇众数不同，保留两者频次之和即为最优
        if (a[0] != b[0]) {
            return n - (a[1] + b[1]);
        }
        // 偶、奇众数相同，取两种错开组合中保留元素最多者
        return n - Math.max(a[1] + b[3], a[3] + b[1]);
    }

    private int[] f(int[] nums, int i) {
        int k1 = 0, k2 = 0;
        Map<Integer, Integer> cnt = new HashMap<>();
        for (; i < nums.length; i += 2) {
            cnt.merge(nums[i], 1, Integer::sum);
        }
        for (var e : cnt.entrySet()) {
            int k = e.getKey(), v = e.getValue();
            // 扫描频次表找出频次前两名的元素 k1、k2
            if (cnt.getOrDefault(k1, 0) < v) {
                k2 = k1;
                k1 = k;
            } else if (cnt.getOrDefault(k2, 0) < v) {
                k2 = k;
            }
        }
        return new int[] {k1, cnt.getOrDefault(k1, 0), k2, cnt.getOrDefault(k2, 0)};
    }
}
