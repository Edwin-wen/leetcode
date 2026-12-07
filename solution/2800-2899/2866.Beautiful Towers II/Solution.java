// clang-format off
// ============================================================================
// 2866. 美丽塔 II - 方法一：动态规划 + 单调栈
//
// 【算法思路】
// 枚举每座塔 i 作为山脉峰顶，左侧需单调非递减、右侧需单调非递增。
// 用单调栈预处理 left[i]（左侧首个严格小于或小于等于 maxHeights[i] 的下标）和 right[i]（右侧首个小于等于 maxHeights[i] 的下标）。
// 动态规划定义 f[i] 为前 i+1 座塔以 i 为峰顶的最大高度和，g[i] 为后 n-i 座塔以 i 为峰顶的最大高度和，答案为 max(f[i] + g[i] - maxHeights[i])。
//
// 【图示推演】
// 示例：maxHeights = [5, 3, 4, 1, 1]
// left  = [-1, -1,  1, -1,  3]   right = [1, 3, 3, 4, 5]
// f[0]=5, f[1]=3*2=6, f[2]=6+4=10, f[3]=1*4=4, f[4]=4+1=5
// g[4]=1, g[3]=2, g[2]=4+2=6, g[1]=3*2+2=8, g[0]=5+8=13
// f[i]+g[i]-h[i] = [13, 11, 12, 5, 5] => 最大值 13
//
// 【复杂度分析】
// - 时间复杂度 O(n)，每个元素最多入栈出栈一次，DP 线性扫描。
// - 空间复杂度 O(n)，用于存储单调栈、左右边界及 DP 数组。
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
            // 维护单调递增栈，弹出严格大于当前高度的下标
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
            // 从右向左维护单调递增栈，找右侧第一个更矮或等高位置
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
                // (j, i] 区间高度均受限于 x，累加左侧边界 f[j]
                f[i] = 1L * x * (i - j) + (j >= 0 ? f[j] : 0);
            }
        }
        for (int i = n - 1; i >= 0; --i) {
            int x = maxHeights.get(i);
            if (i < n - 1 && x >= maxHeights.get(i + 1)) {
                g[i] = g[i + 1] + x;
            } else {
                int j = right[i];
                // [i, j) 区间高度均受限于 x，累加右侧边界 g[j]
                g[i] = 1L * x * (j - i) + (j < n ? g[j] : 0);
            }
        }
        long ans = 0;
        for (int i = 0; i < n; ++i) {
            // 峰顶 i 被左右重复计入，减去一次 maxHeights.get(i)
            ans = Math.max(ans, f[i] + g[i] - maxHeights.get(i));
        }
        return ans;
    }
}