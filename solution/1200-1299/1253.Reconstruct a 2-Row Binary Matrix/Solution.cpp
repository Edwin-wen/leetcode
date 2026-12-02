// clang-format off
// ============================================================================
// 1253. 重构 2 行二进制矩阵 - 方法一：贪心
//
// 【算法思路】
// 逐列遍历 colsum[j] 构造 2 行 n 列的二进制矩阵：若 colsum[j] == 2，两行该列必同为 1，upper 与 lower 均减 1；若 colsum[j] == 0，两行均保持 0。
// 若 colsum[j] == 1，贪心地将 1 分配给当前剩余额度更大的一行（upper > lower 给第 0 行，否则给第 1 行），以尽量平衡两行余量，避免后续遇到 colsum == 2 时某行余额不足。
// 过程中若 upper < 0 或 lower < 0 提前终止；遍历结束后仅当 upper == 0 且 lower == 0 时返回构造的矩阵，否则返回空数组。
//
// 【图示推演】
// upper = 2, lower = 1, colsum = [1, 1, 1]
// j=0 (v=1): upper(2) > lower(1) -> 第 0 行填 1, (u=1, l=1)
// j=1 (v=1): upper(1) <= lower(1)-> 第 1 行填 1, (u=1, l=0)
// j=2 (v=1): upper(1) > lower(0) -> 第 0 行填 1, (u=0, l=0) -> [[1,0,1],[0,1,0]]
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为 colsum 长度，单次线性扫描即可构造。
// 空间复杂度：O(1)，不计返回值仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> reconstructMatrix(int upper, int lower, vector<int>& colsum) {
        int n = colsum.size();
        vector<vector<int>> ans(2, vector<int>(n));
        for (int j = 0; j < n; ++j) {
            if (colsum[j] == 2) {
                // 列和为 2 时两行必须同时填 1，并同步扣减 upper 和 lower
                ans[0][j] = ans[1][j] = 1;
                upper--;
                lower--;
            }
            if (colsum[j] == 1) {
                // 列和为 1 时贪心分配给剩余额度更多的一行
                if (upper > lower) {
                    upper--;
                    ans[0][j] = 1;
                } else {
                    lower--;
                    ans[1][j] = 1;
                }
            }
            if (upper < 0 || lower < 0) {
                break;
            }
        }
        // 只有两行剩余额度恰好都归零才合法，否则返回空矩阵
        return upper || lower ? vector<vector<int>>() : ans;
    }
};