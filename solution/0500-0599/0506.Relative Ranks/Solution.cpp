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
public:
    vector<string> findRelativeRanks(vector<int>& score) {
        int n = score.size();
        vector<int> idx(n);
        // 构造原下标序列 0..n-1
        iota(idx.begin(), idx.end(), 0);
        // 依据对应的 score 值对下标进行降序排序
        sort(idx.begin(), idx.end(), [&score](int a, int b) {
            return score[a] > score[b];
        });
        vector<string> ans(n);
        vector<string> top3 = {"Gold Medal", "Silver Medal", "Bronze Medal"};
        for (int i = 0; i < n; ++i) {
            // 前三名映射为金银铜牌，其余直接填排名字符串
            ans[idx[i]] = i < 3 ? top3[i] : to_string(i + 1);
        }
        return ans;
    }
};
