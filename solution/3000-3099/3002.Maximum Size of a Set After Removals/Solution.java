// clang-format off
// ============================================================================
// 3002. 移除后集合的最多元素数 - 方法一：贪心 + 哈希集合
// 【算法思路】
// 将 nums1 和 nums2 去重为集合 s1、s2，划分为三类：仅在 s1 中的元素数 a、仅在 s2 中的元素数 b、交集元素数 c。
// 每个数组最多保留 n / 2 个元素，贪心优先保留各自独有元素，即 a = min(a, n / 2)、b = min(b, n / 2)，剩余配额再由交集元素 c 补足，最终总数不超过 n，故结果为 min(a + b + c, n)。
// 【图示推演】
// 以 nums1 = [1,2,3,4,5,6], nums2 = [2,3,2,3,2,3] (n = 6, n/2 = 3) 为例：
//   s1 = {1,2,3,4,5,6}, s2 = {2,3}
//   独有元素：a = |{1,4,5,6}| = 4 -> 截断至 n/2 = 3；b = |{}| = 0 -> 0
//   交集元素：c = |{2,3}| = 2
//   合并上限：min(3 + 0 + 2, 6) = 5。
// 【复杂度分析】
// 时间复杂度 O(n)，哈希集合去重与统计均为线性；空间复杂度 O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int maximumSetSize(int[] nums1, int[] nums2) {
        Set<Integer> s1 = new HashSet<>();
        Set<Integer> s2 = new HashSet<>();
        for (int x : nums1) {
            s1.add(x);
        }
        for (int x : nums2) {
            s2.add(x);
        }
        int n = nums1.length;
        int a = 0, b = 0, c = 0;
        // 统计仅出现在 nums1 中的独有元素个数 a
        for (int x : s1) {
            if (!s2.contains(x)) {
                ++a;
            }
        }
        // 统计仅出现在 nums2 中的独有元素个数 b 及交集个数 c
        for (int x : s2) {
            if (!s1.contains(x)) {
                ++b;
            } else {
                ++c;
            }
        }
        a = Math.min(a, n / 2);
        b = Math.min(b, n / 2);
        // 各自独有元素受限于 n/2，加上交集后总数受限于 n
        return Math.min(a + b + c, n);
    }
}