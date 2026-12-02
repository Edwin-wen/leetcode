// clang-format off
// ============================================================================
// 349. 两个数组的交集 - 方法一：哈希集合 / 值域标记数组
//
// 【算法思路】
// 求两个数组去重后的公共元素集合。
// 可以先利用哈希集合（或题目提示 0 <= nums[i] <= 1000 的值域布尔数组）记录 nums1 中出现过的元素；
// 再遍历 nums2，若元素存在于标记中则加入结果并将其标记置为 false（或直接对两个集合求交集），从而保证输出中的每个元素唯一。
//
// 【图示推演】
// 以 nums1 = [4, 9, 5], nums2 = [9, 4, 9, 8, 4] 为例：
//   记录 nums1: s = {4, 9, 5}
//   扫 nums2: 9 命中 -> 加入 ans=[9], 删 9
//             4 命中 -> 加入 ans=[9,4], 删 4
//             后续 9, 8, 4 均未命中 -> 返回 [9, 4]
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，其中 m、n 分别为两数组长度。
// 空间复杂度：O(m + V) 或 O(m + n)，取决于使用值域数组或双哈希集合。
// ============================================================================
// clang-format on

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        boolean[] s = new boolean[1001];
        // 用大小为 1001 的布尔数组登记 nums1 元素
        for (int x : nums1) {
            s[x] = true;
        }
        List<Integer> ans = new ArrayList<>();
        for (int x : nums2) {
            // 遍历 nums2 匹配公共元素
            if (s[x]) {
                ans.add(x);
                // 重置为 false 确保结果唯一
                s[x] = false;
            }
        }
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }
}