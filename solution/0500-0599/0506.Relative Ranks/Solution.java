// clang-format off
// ============================================================================
// 506. 相对名次 - 方法一：下标排序
//
// 【题目描述】
// 给你一个长度为 n 的整数数组 score ，其中 score[i] 是第 i 位运动员在比赛中的得分。所有得分都 互不相同 。
//
// 运动员将根据得分 决定名次 ，其中名次第 1 的运动员得分最高，名次第 2 的运动员得分第 2 高，依此类推。运动员的名次决定了他们的获奖情况：
//
// - 名次第 1 的运动员获金牌 "Gold Medal" 。
//
// - 名次第 2 的运动员获银牌 "Silver Medal" 。
//
// - 名次第 3 的运动员获铜牌 "Bronze Medal" 。
//
// - 从名次第 4 到第 n 的运动员，只能获得他们的名次编号（即，名次第 x 的运动员获得编号 "x"）。
//
// 使用长度为 n 的数组 answer 返回获奖，其中 answer[i] 是第 i 位运动员的获奖情况。
//
// 示例 1：
//
// 输入：score = [5,4,3,2,1]
// 输出：["Gold Medal","Silver Medal","Bronze Medal","4","5"]
// 解释：名次为 [1^st, 2^nd, 3^rd, 4^th, 5^th] 。
//
// 示例 2：
//
// 输入：score = [10,3,8,9,4]
// 输出：["Gold Medal","5","Bronze Medal","Silver Medal","4"]
// 解释：名次为 [1^st, 5^th, 3^rd, 2^nd, 4^th] 。
//
// 提示：
//
// - n == score.length
//
// - 1 <= n <= 10^4
//
// - 0 <= score[i] <= 10^6
//
// - score 中的所有值 互不相同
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