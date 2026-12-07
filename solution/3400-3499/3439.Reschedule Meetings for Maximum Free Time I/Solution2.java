// clang-format off
// ============================================================================
// 3439. 重新安排会议得到最多空余时间 I - 方法二：滑动窗口（空间优化）
//
// 【算法思路】
// 与方法一相同，移动至多 k 个会议等价于求连续 k + 1 段空闲时间的最大和。
// 不同之处在于不显式开辟空闲段数组 nums，而是通过函数 f(i) 按需 O(1) 计算第 i 段空闲长度，在滑动窗口入窗与出窗时直接调用 f(i) 和 f(i - k)，将额外空间降至 O(1)。
//
// 【图示推演】
// 即时计算函数 f(i):
//   i == 0 -> startTime[0]
//   i == n -> eventTime - endTime[n - 1]
//   其余   -> startTime[i] - endTime[i - 1]
// 滑动窗口维护 s += f(i)，当 i >= k 时更新 ans = max(ans, s) 并 s -= f(i - k)。
//
// 【复杂度分析】
// 时间复杂度：O(n)，滑动窗口单次遍历 n + 1 段空闲时间。
// 空间复杂度：O(1)，无需额外空闲数组。
// ============================================================================
// clang-format on

class Solution {
    public int maxFreeTime(int eventTime, int k, int[] startTime, int[] endTime) {
        int n = endTime.length;
        // 使用函数式接口按需 O(1) 计算第 i 段空闲时间长度
        IntUnaryOperator f = i -> {
            if (i == 0) {
                return startTime[0];
            }
            if (i == n) {
                return eventTime - endTime[n - 1];
            }
            return startTime[i] - endTime[i - 1];
        };
        int ans = 0, s = 0;
        for (int i = 0; i <= n; i++) {
            s += f.applyAsInt(i);
            // 窗口达到 k + 1 段时更新最大空闲时间
            if (i >= k) {
                ans = Math.max(ans, s);
                // 减去滑出窗口左端的第 i - k 段空闲时间
                s -= f.applyAsInt(i - k);
            }
        }
        return ans;
    }
}
