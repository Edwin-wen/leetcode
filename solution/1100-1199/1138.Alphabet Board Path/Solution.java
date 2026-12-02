// clang-format off
// ============================================================================
// 1138. 字母板上的路径 - 方法一：模拟
// 【算法思路】
// 字母板每行 5 个字母，字符 c 的目标坐标为 x = (c - 'a') / 5、y = (c - 'a') % 5。
// 由于最后一行仅有 'z' 位于 (5, 0)，为了避免从 'z' 出发先向右越界，或前往 'z' 时先向下越界，每次移动严格遵循「先左(L)、再上(U)、再右(R)、最后下(D)」的顺序，到达后追加 '!'。
// 【图示推演】
// 字母板布局：第 0..4 行每行 5 列，第 5 行仅 (5,0)='z'
// 离开 'z'(5,0): 先上(U)到第 4 行再右(R)，不会越界
// 前往 'z'(5,0): 先左(L)到第 0 列再下(D)到第 5 行，不会越界
// 示例 「leet」: (0,0)->'l'(2,1) RD/DR -> 'e'(0,4) UURRR -> 'e' ! -> 't'(3,4) DDD!
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为 target 长度，每个字符最多移动 9 步。
// 空间复杂度：O(1)（不计返回结果字符串）。
// ============================================================================
// clang-format on

class Solution {
    public String alphabetBoardPath(String target) {
        StringBuilder ans = new StringBuilder();
        int i = 0, j = 0;
        for (int k = 0; k < target.length(); ++k) {
            int v = target.charAt(k) - 'a';
            // 映射目标字母到网格坐标 (x, y)
            int x = v / 5, y = v % 5;
            // 先左(L)后上(U)，防止前往或离开 'z' 时走出棋盘
            while (j > y) {
                --j;
                ans.append('L');
            }
            while (i > x) {
                --i;
                ans.append('U');
            }
            // 再右(R)后下(D)，到达后追加 '!'
            while (j < y) {
                ++j;
                ans.append('R');
            }
            while (i < x) {
                ++i;
                ans.append('D');
            }
            ans.append("!");
        }
        return ans.toString();
    }
}