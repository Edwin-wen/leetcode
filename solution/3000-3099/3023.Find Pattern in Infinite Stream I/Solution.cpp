// clang-format off
// ============================================================================
// 3023. 在无限流中寻找模式 I - 方法一：双 64 位整数滑动位窗
// 【算法思路】
// 由于 pattern 长度 m <= 100，可将 pattern 拆分为前半段（长 half = m / 2）与后半段（长 m - half），分别压缩进两个 64 位整数 a 和 b 中。
// 在读取无限流时，同样用两个 64 位整数 x 和 y 维护长度为 m 的滑动位窗：每次读入新位推入 y 最低位，将 y 溢出的高位送入 x 最低位，并用掩码截断；当已读满 m 位且 x == a && y == b 时，返回起始下标 i - m。
// 【图示推演】
// 以 stream = [1, 1, 1, 0, 1, ...], pattern = [0, 1] (m = 2, half = 1) 为例：
//   目标压缩值：a = 0 (前 1 位), b = 1 (后 1 位)
//   i=1 读 1: x=0, y=1 (未满 2 位)
//   i=2 读 1: x=1, y=1 != (0, 1)
//   i=3 读 1: x=1, y=1 != (0, 1)
//   i=4 读 0: x=1, y=0 != (0, 1)
//   i=5 读 1: x=0, y=1 == (a, b) -> 返回 5 - 2 = 3。
// 【复杂度分析】
// 时间复杂度 O(n + m)，n 为首次匹配位置；空间复杂度 O(1)。
// ============================================================================
// clang-format on

/**
 * Definition for an infinite stream.
 * class InfiniteStream {
 * public:
 *     InfiniteStream(vector<int> bits);
 *     int next();
 * };
 */
class Solution {
public:
    int findPattern(InfiniteStream* stream, vector<int>& pattern) {
        long long a = 0, b = 0;
        int m = pattern.size();
        int half = m >> 1;
        long long mask1 = (1LL << half) - 1;
        long long mask2 = (1LL << (m - half)) - 1;
        // 将模式串前半段与后半段分别压缩为 64 位整数 a 和 b
        for (int i = 0; i < half; ++i) {
            a |= (long long) pattern[i] << (half - 1 - i);
        }
        for (int i = half; i < m; ++i) {
            b |= (long long) pattern[i] << (m - 1 - i);
        }
        long x = 0, y = 0;
        for (int i = 1;; ++i) {
            int v = stream->next();
            // 新位推入右半窗 y，将 y 溢出的最高位送入左半窗 x 并按掩码截断
            y = y << 1 | v;
            v = (int) ((y >> (m - half)) & 1);
            y &= mask2;
            x = x << 1 | v;
            x &= mask1;
            // 读满 m 位后直接 O(1) 比较双整数是否与模式匹配
            if (i >= m && a == x && b == y) {
                return i - m;
            }
        }
    }
};