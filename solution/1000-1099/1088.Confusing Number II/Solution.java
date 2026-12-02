// clang-format off
// ============================================================================
// 1088. 易混淆数 II - 方法一：数位 DFS 搜索
// 【算法思路】
// 旋转 180° 后仍有效的数字只有 {0, 1, 6, 8, 9}，其映射表为 d = {0->0, 1->1, 6->9, 8->8, 9->6}，其余数字映射为 -1。
// 将上限 n 转为字符串 s，使用数位 DFS 从高位到低位只枚举有效数字，并用 limit 控制当前位是否贴着 n 的上界；填完所有位后，用 check(x) 将 x 旋转 180° 得到 y，若 x != y 则计为 1 个易混淆数。
// 【图示推演】
// 以 n = 20 (s = 「20」) 为例，有效数字集合 {0, 1, 6, 8, 9}：
//   pos=0 (up=2): 选 0 -> pos=1 (up=9) 枚举 {0,1,6,8,9} -> x=0,1,6,8,9 (6,9 合法)
//   pos=0 (up=2): 选 1 -> pos=1 (up=9) 枚举 {0,1,6,8,9} -> x=10,11,16,18,19 (10,16,18,19 合法)
// 共统计出 6 个易混淆数：[6, 9, 10, 16, 18, 19]
// 【复杂度分析】
// 时间复杂度：O(5^L * L)，L = log10(n) 为 n 的位数，最多构造 5^L 个候选数并逐位旋转检验；空间复杂度：O(L)，递归栈深度。
// ============================================================================
// clang-format on

class Solution {
    // 0~9 旋转 180° 的映射表，-1 表示旋转后不是有效数字
    private final int[] d = {0, 1, -1, -1, -1, -1, 9, -1, 8, 6};
    private String s;

    public int confusingNumberII(int n) {
        s = String.valueOf(n);
        return dfs(0, 1, 0);
    }

    private int dfs(int pos, int limit, int x) {
        if (pos >= s.length()) {
            return check(x) ? 1 : 0;
        }
        int up = limit == 1 ? s.charAt(pos) - '0' : 9;
        int ans = 0;
        for (int i = 0; i <= up; ++i) {
            if (d[i] != -1) {
                // 仅枚举有效数位，并根据是否到达当前位上界更新 limit
                ans += dfs(pos + 1, limit == 1 && i == up ? 1 : 0, x * 10 + i);
            }
        }
        return ans;
    }

    private boolean check(int x) {
        int y = 0;
        for (int t = x; t > 0; t /= 10) {
            int v = t % 10;
            // 按位倒序映射构造旋转 180° 后的数字 y
            y = y * 10 + d[v];
        }
        return x != y;
    }
}