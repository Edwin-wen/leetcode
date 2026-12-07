// clang-format off
// ============================================================================
// 3699. 锯齿形数组的总数 I - 方法一：动态规划
//
// 【算法思路】
// 1. 令 m = r - l + 1，将取值范围 [l, r] 平移映射到 [0, m - 1]。
// 2. 定义 up[i] 表示当前长度、以值 i 结尾且最后一步严格上升的锯齿数组个数；down[i] 表示以值 i 结尾且最后一步严格下降的个数。长度为 1 时初始化 up[i] = down[i] = 1。
// 3. 每增加一个元素：以 i 结尾上升可由任意 j < i 且上一步下降的状态转移而来，即 new_up[i] = sum_{j < i} down[j]；以 i 结尾下降可由任意 j > i 且上一步上升的状态转移而来，即 new_down[i] = sum_{j > i} up[j]。利用前缀和 pre 与后缀和 suf 可将每轮转移优化至 O(m)。
//
// 【图示推演】
// 示例: n = 3, l = 4, r = 5 (m = 2, 映射为值 0, 1)
//   长度 1: up = [1, 1], down = [1, 1]
//   长度 2: pre=[0,1,2], suf=[2,1,0] -> up=[0, 1], down=[1, 0]
//     (对应上升 [0,1] 和下降 [1,0])
//   长度 3: pre=[0,1,1], suf=[1,1,0] -> up=[0, 1], down=[1, 0]
//     (对应 [1,0,1] 和 [0,1,0])
//   总和 = (0 + 1) + (1 + 0) = 2
//
// 【复杂度分析】
// 时间复杂度：O(n * m)，共进行 n - 1 轮转移，每轮计算前后缀和耗时 O(m)。
// 空间复杂度：O(m)，使用滚动数组与前后缀和数组，空间与值域大小 m 成正比。
// ============================================================================
// clang-format on

class Solution {
    public int zigZagArrays(int n, int l, int r) {
        final int mod = (int) 1e9 + 7;
        int m = r - l + 1;
        long[] up = new long[m];
        long[] down = new long[m];
        // 长度为 1 时初始化上升与下降状态计数均为 1
        Arrays.fill(up, 1);
        Arrays.fill(down, 1);
        for (int k = 1; k < n; ++k) {
            long[] pre = new long[m + 1];
            long[] suf = new long[m + 1];
            for (int i = 0; i < m; ++i) {
                // 计算 down 的前缀和，用于 O(1) 转移上升状态
                pre[i + 1] = (pre[i] + down[i]) % mod;
            }
            for (int i = m - 1; i >= 0; --i) {
                // 计算 up 的后缀和，用于 O(1) 转移下降状态
                suf[i] = (suf[i + 1] + up[i]) % mod;
            }
            for (int i = 0; i < m; ++i) {
                up[i] = pre[i];
                down[i] = suf[i + 1];
            }
        }
        long ans = 0;
        for (int i = 0; i < m; ++i) {
            ans = (ans + up[i] + down[i]) % mod;
        }
        return (int) ans;
    }
}
