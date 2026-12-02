// clang-format off
// ============================================================================
// 2379. 得到 K 个黑块的最少涂色次数 - 方法一：滑动窗口
//
// 【算法思路】
// 要使某段长度为 k 的连续区间全为黑色块，所需涂色次数恰好等于该区间内白色块 'W' 的数量（等价于 k 减去黑色块 'B' 的数量）。
// 维护一个长度为 k 的定长滑动窗口：先统计前 k 个字符中的白块数 cnt，随后窗口每次右移一格，加上新进入的 blocks[i]、减去滑出的 blocks[i - k]，实时更新最小值 ans。
//
// 【图示推演】
// 示例：blocks = 「WBBWWBBWBW」, k = 7
//   窗口 [0..6] 「WBBWWBB」: 白块 cnt = 3 -> ans = 3
//   窗口 [1..7] 「BBWWBBW」: 进 'W'(+1) 出 'W'(-1) -> cnt = 3
//   窗口 [2..8] 「BWWBBWB」: 进 'B'(+0) 出 'B'(-0) -> cnt = 3
//   窗口 [3..9] 「WWBBWBW」: 进 'W'(+1) 出 'B'(-0) -> cnt = 4 -> 返回 3
//
// 【复杂度分析】
// 时间复杂度：O(n)，定长滑动窗口线性扫描一次。
// 空间复杂度：O(1)，仅使用常数个计数变量。
// ============================================================================
// clang-format on

#define min(a, b) (((a) < (b)) ? (a) : (b))

int minimumRecolors(char* blocks, int k) {
    int n = strlen(blocks);
    int count = 0;
    for (int i = 0; i < k; i++) {
        // 统计首个长度为 k 的窗口内黑块数量
        count += blocks[i] == 'B';
    }
    int ans = k - count;
    for (int i = k; i < n; i++) {
        // 窗口右移：移除左端滑出字符，加入右端新字符
        count -= blocks[i - k] == 'B';
        count += blocks[i] == 'B';
        // 窗口内需涂色的白块数为 k - count，更新最小值
        ans = min(ans, k - count);
    }
    return ans;
}