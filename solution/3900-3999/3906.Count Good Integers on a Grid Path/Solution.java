// clang-format off
// ============================================================================
// 3906. 统计网格路径中好整数的数目 - 方法一：数位 DP
// 【算法思路】
// 根据 directions 模拟在 4x4 网格中的行走路径，将路径经过的 7 个格子标记到长度为 16 的布尔数组 key 中（行优先下标 row*4+col）。
// 利用前缀差分将 [l, r] 计数转化为 calc(r) - calc(l - 1)，对补齐前导零的 16 位数字串做数位 DP：dfs(pos, last, lim) 记录当前位、上一个关键格数字及是否贴上界，关键格下界为 last，非关键格下界为 0。
// 【图示推演】
// 以 directions = 「DDDRRR」 为例，4x4 网格下标：
//  0  1  2  3   -> 路径格子下标：0 -> 4 -> 8 -> 12 -> 13 -> 14 -> 15
//  4  5  6  7   -> key[0,4,8,12,13,14,15] = true，其余为 false
//  8  9 10 11   -> 填位时若 key[pos]=true 则数字 >= last 且更新 last
// 12 13 14 15   -> 最终答案 = calc(r) - calc(l - 1)
// 【复杂度分析】
// 时间复杂度：O(D * 10^2)，其中 D = 16 为固定位数，状态数 16*10，每状态最多枚举 10 个数字。
// 空间复杂度：O(D * 10)，用于记忆化数组 f。
// ============================================================================
// clang-format on

class Solution {
    private boolean[] key;
    private long[][] f;
    private String s;

    public long countGoodIntegersOnPath(long l, long r, String directions) {
        key = new boolean[16];
        int row = 0, col = 0;
        key[0] = true;
        // 按 directions 标记路径上的 7 个关键格位置
        for (char c : directions.toCharArray()) {
            if (c == 'D') {
                row++;
            } else {
                col++;
            }
            key[row * 4 + col] = true;
        }

        // 利用前缀差分计算区间 [l, r] 内的好整数个数
        return calc(r) - calc(l - 1);
    }

    private long dfs(int pos, int last, boolean lim) {
        if (pos == 16) {
            return 1;
        }
        // 非贴上界状态可直接复用记忆化结果
        if (!lim && f[pos][last] != -1) {
            return f[pos][last];
        }

        long res = 0;
        // 关键格需保证非递减（下界为 last），非关键格从 0 开始
        int start = key[pos] ? last : 0;
        int end = lim ? (s.charAt(pos) - '0') : 9;

        for (int i = start; i <= end; i++) {
            // 递归下一位，仅关键格更新 last，并传递贴上界标记
            res += dfs(pos + 1, key[pos] ? i : last, lim && (i == end));
        }

        if (!lim) {
            f[pos][last] = res;
        }
        return res;
    }

    private long calc(long x) {
        if (x < 0) {
            return 0;
        }
        String t = String.valueOf(x);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 16 - t.length(); i++) {
            sb.append('0');
        }
        s = sb.append(t).toString();
        f = new long[16][10];
        for (long[] row : f) {
            Arrays.fill(row, -1);
        }
        return dfs(0, 0, true);
    }
}
