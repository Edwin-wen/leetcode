// clang-format off
// ============================================================================
// 2865. 美丽塔 I - 方法二：动态规划 + 单调栈
//
// 【算法思路】
// 定义 f[i] 为前 i + 1 座塔以第 i 座为峰顶的最大高度和，g[i] 为后 n - i 座塔以第 i 座为峰顶的最大高度和。
// 用单调递增栈预处理每个位置左侧首个 <= maxHeights[i] 的下标 left[i]，以及右侧首个 < maxHeights[i] 的下标 right[i]。
// 转移：f[i] = maxHeights[i] * (i - left[i]) + f[left[i]]（若 left[i] == -1 则后项为 0）；g[i] 同理对称计算。
// 最终枚举峰顶 i，答案为 max(f[i] + g[i] - maxHeights[i])（峰顶被算了两次需减去一次）。
//
// 【图示推演】
// 以 maxHeights = [5, 3, 4, 1, 1] 为例：
//   left  = [-1, -1, 1, -1, 3] -> f = [5, 6, 10, 4, 5]
//   right = [ 1,  3, 3,  5, 5] -> g = [13, 8, 6, 2, 1]
//   f[i] + g[i] - maxHeights[i] = [13, 11, 12, 5, 5] => 最大值 13
//
// 【复杂度分析】
// 时间复杂度：O(n)，单调栈与 DP 均为线性扫描。
// 空间复杂度：O(n)，用于存储 left、right、f、g 与单调栈。
// ============================================================================
// clang-format on

class Solution {
    public long maximumSumOfHeights(List<Integer> maxHeights) {
        int n = maxHeights.size();
        Deque<Integer> stk = new ArrayDeque<>();
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, -1);
        Arrays.fill(right, n);
        for (int i = 0; i < n; ++i) {
            int x = maxHeights.get(i);
            // 单调栈求左侧首个 <= x 的位置 left[i]
            while (!stk.isEmpty() && maxHeights.get(stk.peek()) > x) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                left[i] = stk.peek();
            }
            stk.push(i);
        }
        stk.clear();
        for (int i = n - 1; i >= 0; --i) {
            int x = maxHeights.get(i);
            while (!stk.isEmpty() && maxHeights.get(stk.peek()) >= x) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                right[i] = stk.peek();
            }
            stk.push(i);
        }
        long[] f = new long[n];
        long[] g = new long[n];
        for (int i = 0; i < n; ++i) {
            int x = maxHeights.get(i);
            if (i > 0 && x >= maxHeights.get(i - 1)) {
                f[i] = f[i - 1] + x;
            } else {
                int j = left[i];
                // 区间 (j, i] 统一压平为 x，并衔接 f[j]
                f[i] = 1L * x * (i - j) + (j >= 0 ? f[j] : 0);
            }
        }
        for (int i = n - 1; i >= 0; --i) {
            int x = maxHeights.get(i);
            if (i < n - 1 && x >= maxHeights.get(i + 1)) {
                g[i] = g[i + 1] + x;
            } else {
                int j = right[i];
                g[i] = 1L * x * (j - i) + (j < n ? g[j] : 0);
            }
        }
        long ans = 0;
        for (int i = 0; i < n; ++i) {
            // 拼接左右两侧高度和，减去重复计算的峰顶
            ans = Math.max(ans, f[i] + g[i] - maxHeights.get(i));
        }
        return ans;
    }
}