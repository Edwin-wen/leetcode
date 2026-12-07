// clang-format off
// ============================================================================
// 2951. 找出峰值 - 方法一：直接遍历
//
// 【算法思路】
// 根据题意，首尾元素不是峰值，因此只需遍历内部下标 i ∈ [1, n - 2]。
// 若 mountain[i] 同时严格大于左侧 mountain[i - 1] 和右侧 mountain[i + 1]，则将下标 i 加入答案列表。
//
// 【图示推演】
// 以 mountain = [1, 4, 3, 8, 5] 为例：
//   i=1: 1 < 4 > 3 -> 峰值，加入 1
//   i=2: 4 > 3 < 8 -> 非峰值
//   i=3: 3 < 8 > 5 -> 峰值，加入 3
//   返回 [1, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次线性扫描数组。
// 空间复杂度：O(1)，不计返回结果数组，仅使用常数级额外空间。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> findPeaks(int[] mountain) {
        List<Integer> ans = new ArrayList<>();
        // 首尾不可能是峰值，仅遍历下标 [1, n - 2]
        for (int i = 1; i < mountain.length - 1; ++i) {
            // 严格大于左右相邻元素时记录为峰值
            if (mountain[i - 1] < mountain[i] && mountain[i + 1] < mountain[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}