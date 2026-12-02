// clang-format off
// ============================================================================
// 2120. 执行所有后缀指令 - 方法一：模拟
// 【算法思路】
// 指令串长度 m <= 500，可以直接对每个起始下标 i ∈ [0, m - 1] 模拟执行后缀指令 s[i..m-1]。
// 每次模拟从 startPos 出发，按当前指令字符 ('U'/'D'/'L'/'R') 更新行列坐标：
// 若新坐标仍在 [0, n - 1] x [0, n - 1] 网格内则步数加一继续执行，否则立即终止并记录本次可执行指令数。
// 【图示推演】
// 示例: n = 3, startPos = [0, 1], s = 「RRDDLU」
// i=0 (「RRDDLU」): (0,1)-R->(0,2)-R->(0,3)越界 -> 可执行 1 步
// i=1 (「RDDLU」):  (0,1)->(0,2)->(1,2)->(2,2)->(2,1)->(1,1) 全在界内 -> 可执行 5 步
// i=5 (「U」):      (0,1)-U->(-1,1)越界 -> 可执行 0 步
// 【复杂度分析】
// 时间复杂度：O(m^2)，其中 m 为指令字符串 s 的长度。
// 空间复杂度：O(1)，不计返回结果数组仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
    public int[] executeInstructions(int n, int[] startPos, String s) {
        int m = s.length();
        int[] ans = new int[m];
        // 映射方向字符 L/R/U/D 到对应的行列偏移
        Map<Character, int[]> mp = new HashMap<>(4);
        mp.put('L', new int[] {0, -1});
        mp.put('R', new int[] {0, 1});
        mp.put('U', new int[] {-1, 0});
        mp.put('D', new int[] {1, 0});
        // 外层枚举起始指令下标 i，从 startPos 模拟后缀执行
        for (int i = 0; i < m; ++i) {
            int x = startPos[0], y = startPos[1];
            int t = 0;
            for (int j = i; j < m; ++j) {
                char c = s.charAt(j);
                int a = mp.get(c)[0], b = mp.get(c)[1];
                // 判断下一步是否仍在网格范围内，越界即终止模拟
                if (0 <= x + a && x + a < n && 0 <= y + b && y + b < n) {
                    x += a;
                    y += b;
                    ++t;
                } else {
                    break;
                }
            }
            ans[i] = t;
        }
        return ans;
    }
}