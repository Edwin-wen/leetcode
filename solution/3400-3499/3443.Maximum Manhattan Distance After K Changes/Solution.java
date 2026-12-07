// clang-format off
// ============================================================================
// 3443. K 次修改后的最大曼哈顿距离 - 方法一：枚举目标象限 + 贪心
//
// 【算法思路】
// 任意时刻离原点的曼哈顿距离 |x| + |y| 等于 max(x+y, x-y, -x+y, -x-y)，对应四个对角目标象限：SE、SW、NE、NW。
// 固定一个目标象限 (a, b) 后，每一步若方向属于 {a, b} 则使该方向投影加 1；否则若剩余修改次数未用完（cnt < k），贪心地将其改为正向并令距离加 1；修改次数用尽则只能减 1。
// 分别对四种组合执行一次贪心扫描并记录过程最大值，取四者最大值即为答案。
//
// 【图示推演】
// 示例: s = 「NWSE」, k = 1
// 枚举目标象限 (N, W):
//   'N' -> +1 (mx=1), 'W' -> +1 (mx=2)
//   'S' -> 消耗 1 次修改改为正向 -> +1 (mx=3, cnt=1)
//   'E' -> 修改次数用尽 -> -1 (mx=2)
// 过程最大值为 3，四象限取最大返回 3。
//
// 【复杂度分析】
// 时间复杂度：O(n)，对四个目标象限各线性扫描一次字符串。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    private char[] s;
    private int k;

    public int maxDistance(String s, int k) {
        this.s = s.toCharArray();
        this.k = k;
        // 分别枚举 SE、SW、NE、NW 四个目标象限并取最大值
        int a = calc('S', 'E');
        int b = calc('S', 'W');
        int c = calc('N', 'E');
        int d = calc('N', 'W');
        return Math.max(Math.max(a, b), Math.max(c, d));
    }

    private int calc(char a, char b) {
        int ans = 0, mx = 0, cnt = 0;
        for (char c : s) {
            // 与目标象限同向则距离直接加 1
            if (c == a || c == b) {
                ++mx;
            // 反向但仍有修改配额时贪心修改为正向，使距离加 1
            } else if (cnt < k) {
                ++mx;
                ++cnt;
            } else {
                --mx;
            }
            ans = Math.max(ans, mx);
        }
        return ans;
    }
}
