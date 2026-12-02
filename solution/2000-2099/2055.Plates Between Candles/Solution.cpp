// clang-format off
// ============================================================================
// 2055. 蜡烛之间的盘子 - 方法一：前缀和 + 最近蜡烛预处理
// 【算法思路】
// 一个盘子在查询区间 [l, r] 内被两支蜡烛夹住，等价于它位于「l 右侧（含 l）最近蜡烛 i」与「r 左侧（含 r）最近蜡烛 j」之间。
// 预处理三个数组：盘子数量前缀和 presum、每个位置左侧最近蜡烛下标 left、右侧最近蜡烛下标 right。对每个查询 [l, r]，取 i = right[l]、j = left[r]，若 i >= 0、j >= 0 且 i < j，则 O(1) 返回 presum[j] - presum[i + 1]。
// 【图示推演】
// 示例：s = 「**|**|***|」（下标 0~9），查询 [2, 5] 与 [5, 9]
//   presum = [0,1,2,2,3,4,4,5,6,7,7]
//   查询 [2, 5]：i = right[2] = 2，j = left[5] = 5 -> presum[5] - presum[3] = 4 - 2 = 2
//   查询 [5, 9]：i = right[5] = 5，j = left[9] = 9 -> presum[9] - presum[6] = 7 - 4 = 3
// 【复杂度分析】
// 时间复杂度：O(n + q)，其中 n 为字符串长度，q 为查询次数。
// 空间复杂度：O(n)，用于存储前缀和及左右最近蜡烛数组。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> platesBetweenCandles(string s, vector<vector<int>>& queries) {
        int n = s.size();
        vector<int> presum(n + 1);
        // 计算盘子 '*' 的前缀和数组 presum
        for (int i = 0; i < n; ++i) presum[i + 1] = presum[i] + (s[i] == '*');
        vector<int> left(n);
        vector<int> right(n);
        for (int i = 0, l = -1; i < n; ++i) {
            if (s[i] == '|') l = i;
            // 记录每个位置左侧（含自身）最近蜡烛 '|' 的下标
            left[i] = l;
        }
        for (int i = n - 1, r = -1; i >= 0; --i) {
            if (s[i] == '|') r = i;
            right[i] = r;
        }
        vector<int> ans(queries.size());
        for (int k = 0; k < queries.size(); ++k) {
            int i = right[queries[k][0]];
            int j = left[queries[k][1]];
            // 若区间内存在至少两支蜡烛，用前缀和 O(1) 求出夹在其中的盘子数
            if (i >= 0 && j >= 0 && i < j) ans[k] = presum[j] - presum[i + 1];
        }
        return ans;
    }
};