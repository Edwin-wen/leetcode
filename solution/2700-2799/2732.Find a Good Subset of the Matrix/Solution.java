// clang-format off
// ============================================================================
// 2732. 找到矩阵中的好子集 - 方法一：状态压缩 + 分类讨论
//
// 【算法思路】
// 由于列数 n <= 5，可以证明若存在好子集，则必然存在大小为 1 或 2 的好子集（若任意两行都有共同的 1，则选 4 行时 6 对行至少产生 6 个重叠列，在 n <= 5 下必有某列和 > 2）。
// 将每一行压缩为二进制掩码 mask 并用哈希表记录其行下标：若存在 mask == 0 直接返回单行；否则枚举哈希表中所有掩码对 (a, b)，若 (a & b) == 0 则返回对应两行下标（升序）。
//
// 【图示推演】
// 以 grid = [[0,1,1,0], [0,0,0,1], [1,1,1,1]] 为例：
//   行 0 -> mask = 0110 (6)
//   行 1 -> mask = 1000 (8)
//   行 2 -> mask = 1111 (15)
//   检查掩码对: 6 & 8 == 0 -> 返回 [0, 1]
//
// 【复杂度分析】
// 时间复杂度：O(m * n + 4^n)，其中 m 为行数，n <= 5 为列数。
// 空间复杂度：O(2^n)，哈希表最多存储 2^n 种不同行掩码。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> goodSubsetofBinaryMatrix(int[][] grid) {
        Map<Integer, Integer> g = new HashMap<>();
        for (int i = 0; i < grid.length; ++i) {
            int mask = 0;
            for (int j = 0; j < grid[0].length; ++j) {
                // 将当前行压缩为二进制位掩码
                mask |= grid[i][j] << j;
            }
            // 若存在全 0 行，单行即构成好子集
            if (mask == 0) {
                return List.of(i);
            }
            g.put(mask, i);
        }
        for (var e1 : g.entrySet()) {
            for (var e2 : g.entrySet()) {
                // 若两行掩码按位与为 0，说明每列和至多为 1，构成好子集
                if ((e1.getKey() & e2.getKey()) == 0) {
                    int i = e1.getValue(), j = e2.getValue();
                    return List.of(Math.min(i, j), Math.max(i, j));
                }
            }
        }
        return List.of();
    }
}