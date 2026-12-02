// clang-format off
// ============================================================================
// 2100. 适合野炊的日子 - 方法一：前后缀递推（动态规划）
//
// 【算法思路】
// 1. 若总天数 n <= 2 * time，不存在前后各有至少 time 天的日子，直接返回空列表。
// 2. 分别递推每个位置左右两侧的连续单调天数：left[i] 表示第 i 天前连续非递增的天数（若 security[i] <= security[i-1]，则 left[i] = left[i-1] + 1，否则为 0）；right[i] 表示第 i 天后连续非递减的天数（若 security[i] <= security[i+1]，则 right[i] = right[i+1] + 1，否则为 0）。
// 3. 遍历 [time, n - time) 内的每一天 i，若 min(left[i], right[i]) >= time，则第 i 天满足条件，加入答案。
//
// 【图示推演】
// security = [5, 3, 3, 3, 5, 6, 2], time = 2
//   left  (连续非递增): [0, 1, 2, 3, 0, 0, 1]
//   right (连续非递减): [0, 4, 3, 2, 1, 0, 0]
//   检查 i in [2, 5):
//     i=2: min(2, 3) = 2 >= 2 ✓   i=3: min(3, 2) = 2 >= 2 ✓
//     i=4: min(0, 1) = 0 <  2 ✗   -> 返回 [2, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，三次线性遍历数组。
// 空间复杂度：O(n)，用于存储 left 和 right 两个递推数组。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> goodDaysToRobBank(vector<int>& security, int time) {
        int n = security.size();
        // 天数不足 2*time+1 时不可能存在合法日子
        if (n <= time * 2) return {};
        vector<int> left(n);
        vector<int> right(n);
        for (int i = 1; i < n; ++i)
            if (security[i] <= security[i - 1])
                // 递推计算第 i 天左侧连续非递增天数
                left[i] = left[i - 1] + 1;
        for (int i = n - 2; i >= 0; --i)
            if (security[i] <= security[i + 1])
                // 逆序递推计算第 i 天右侧连续非递减天数
                right[i] = right[i + 1] + 1;
        vector<int> ans;
        for (int i = time; i < n - time; ++i)
            // 筛选左右连续单调天数均不少于 time 的日子
            if (time <= min(left[i], right[i]))
                ans.push_back(i);
        return ans;
    }
};