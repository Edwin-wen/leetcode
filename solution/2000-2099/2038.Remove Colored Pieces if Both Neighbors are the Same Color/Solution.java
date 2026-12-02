// clang-format off
// ============================================================================
// 2038. 如果相邻两个颜色均相同则删除当前颜色 - 方法一：统计连续段可删次数
//
// 【算法思路】
// Alice 只能删除被两个 'A' 夹住的 'A'，Bob 只能删除被两个 'B' 夹住的 'B'；删除操作不会使原本不相邻的同色段合并，双方可操作次数完全独立。
// 对于长度为 len 的同色连续段，该玩家可从中删除 max(len - 2, 0) 个片段。
// 统计 'A' 与 'B' 各自的总可删次数 a 与 b，Alice 先手获胜当且仅当 a > b。
//
// 【图示推演】
// 以 colors = 「AAABABB」 为例：
//   连续段「AAA」(长3) -> Alice 可删 3-2 = 1 次
//   连续段「B」(长1), 「A」(长1), 「BB」(长2) -> 均不可删
//   a = 1 > b = 0  ==> Alice 获胜，返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 colors 的长度。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public boolean winnerOfGame(String colors) {
        int n = colors.length();
        int a = 0, b = 0;
        for (int i = 0, j = 0; i < n; i = j) {
            // 双指针定位极长同色连续段 [i, j)
            while (j < n && colors.charAt(j) == colors.charAt(i)) {
                ++j;
            }
            // 连续段长度减去 2 即为该段可删除次数
            int m = j - i - 2;
            if (m > 0) {
                if (colors.charAt(i) == 'A') {
                    a += m;
                } else {
                    b += m;
                }
            }
        }
        // 比较 Alice 与 Bob 的独立可删总次数
        return a > b;
    }
}