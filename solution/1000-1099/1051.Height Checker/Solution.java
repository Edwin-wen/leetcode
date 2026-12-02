// clang-format off
// ============================================================================
// 1051. 高度检查器 - 方法一：排序对比
//
// 【算法思路】
// 题目要求统计当前站位数组 heights 中有多少个位置与非递减排序后的预期数组 expected 不同。
// 直接拷贝原数组并升序排序得到 expected，随后同步遍历两个数组并累加对应位置值不相等的下标个数。
//
// 【图示推演】
// heights  = [1, 1, 4, 2, 1, 3]
// expected = [1, 1, 1, 2, 3, 4]  (排序后)
// 逐位比对：  =  =  ≠  =  ≠  ≠  -> 共 3 处不同，返回 3
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序开销占主导；空间复杂度：O(n)，需要复制生成 expected 数组。
// ============================================================================
// clang-format on

class Solution {
    public int heightChecker(int[] heights) {
        // 复制原数组并升序排序作为预期高度序列
        int[] expected = heights.clone();
        Arrays.sort(expected);
        int ans = 0;
        for (int i = 0; i < heights.length; ++i) {
            // 逐下标比对原站位与预期站位是否不同
            if (heights[i] != expected[i]) {
                ++ans;
            }
        }
        return ans;
    }
}