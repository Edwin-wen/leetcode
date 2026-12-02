// clang-format off
// ============================================================================
// 506. 相对名次 - 方法一：下标排序
//
// 【算法思路】
// 为了既按分数从高到低排定名次，又能把奖牌或名次写回运动员原本所在的下标位置，构造下标数组 idx = [0..n-1] 并按 score 降序排序。
// 排序后第 i 位（0-based）对应排名 i + 1：前 3 名分别填入 「Gold Medal」、「Silver Medal」、「Bronze Medal」，其余填入字符串形式的 i + 1。
//
// 【图示推演】
// 以 score = [10, 3, 8, 9, 4] 为例：
// 原始下标：[0, 1, 2, 3, 4]
// 按 score 降序重排下标 idx = [0(10), 3(9), 2(8), 4(4), 1(3)]
// 依次回填 ans[idx[i]] -> [「Gold Medal」, 「5」, 「Bronze Medal」, 「Silver Medal」, 「4」]
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)。
// ============================================================================
// clang-format on

class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        Integer[] idx = new Integer[n];
        Arrays.setAll(idx, i -> i);
        // 对下标数组按分数降序排序（题目得分互异且非负，差值不溢出）
        Arrays.sort(idx, (i1, i2) -> score[i2] - score[i1]);
        String[] ans = new String[n];
        String[] top3 = new String[] {"Gold Medal", "Silver Medal", "Bronze Medal"};
        for (int i = 0; i < n; ++i) {
            // 将排名前三映射为对应奖牌，其余填名次数字
            ans[idx[i]] = i < 3 ? top3[i] : String.valueOf(i + 1);
        }
        return ans;
    }
}