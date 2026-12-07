// clang-format off
// ============================================================================
// 1253. 重构 2 行二进制矩阵 - 方法一：贪心
//
// 【题目描述】
// 给你一个 2 行 n 列的二进制数组：
//
// - 矩阵是一个二进制矩阵，这意味着矩阵中的每个元素不是 0 就是 1。
//
// - 第 0 行的元素之和为 upper。
//
// - 第 1 行的元素之和为 lower。
//
// - 第 i 列（从 0 开始编号）的元素之和为 colsum[i]，colsum 是一个长度为 n 的整数数组。
//
// 你需要利用 upper，lower 和 colsum 来重构这个矩阵，并以二维整数数组的形式返回它。
//
// 如果有多个不同的答案，那么任意一个都可以通过本题。
//
// 如果不存在符合要求的答案，就请返回一个空的二维数组。
//
// 示例 1：
//
// 输入：upper = 2, lower = 1, colsum = [1,1,1]
// 输出：[[1,1,0],[0,0,1]]
// 解释：[[1,0,1],[0,1,0]] 和 [[0,1,1],[1,0,0]] 也是正确答案。
//
// 示例 2：
//
// 输入：upper = 2, lower = 3, colsum = [2,2,1,1]
// 输出：[]
//
// 示例 3：
//
// 输入：upper = 5, lower = 5, colsum = [2,1,2,0,1,0,1,2,0,1]
// 输出：[[1,1,1,0,1,0,0,1,0,0],[1,0,1,0,0,0,1,1,0,1]]
//
// 提示：
//
// - 1 <= colsum.length <= 10^5
//
// - 0 <= upper, lower <= colsum.length
//
// - 0 <= colsum[i] <= 2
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
    public List<List<Integer>> reconstructMatrix(int upper, int lower, int[] colsum) {
        int n = colsum.length;
        List<Integer> first = new ArrayList<>();
        List<Integer> second = new ArrayList<>();
        for (int j = 0; j < n; ++j) {
            int a = 0, b = 0;
            if (colsum[j] == 2) {
                // 列和为 2 时两行均填 1 并扣减各自余量
                a = b = 1;
                upper--;
                lower--;
            } else if (colsum[j] == 1) {
                // 列和为 1 时将 1 分配给当前余量更大的一行
                if (upper > lower) {
                    upper--;
                    a = 1;
                } else {
                    lower--;
                    b = 1;
                }
            }
            if (upper < 0 || lower < 0) {
                break;
            }
            first.add(a);
            second.add(b);
        }
        // 仅当 upper 与 lower 均恰好归零时返回合法矩阵
        return upper == 0 && lower == 0 ? List.of(first, second) : List.of();
    }
}