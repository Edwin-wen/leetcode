// clang-format off
// ============================================================================
// 3439. 重新安排会议得到最多空余时间 I - 方法二：滑动窗口（空间优化）
//
// 【题目描述】
// 给你一个整数 eventTime 表示一个活动的总时长，这个活动开始于 t = 0 ，结束于 t = eventTime 。
//
// 同时给你两个长度为 n 的整数数组 startTime 和 endTime 。它们表示这次活动中 n 个时间 没有重叠 的会议，其中第 i 个会议的时间为 [startTime[i], endTime[i]] 。
//
// 你可以重新安排 至多 k 个会议，安排的规则是将会议时间平移，且保持原来的 会议时长 ，你的目的是移动会议后 最大化 相邻两个会议之间的 最长 连续空余时间。
//
// 移动前后所有会议之间的 相对 顺序需要保持不变，而且会议时间也需要保持互不重叠。
//
// 请你返回重新安排会议以后，可以得到的 最大 空余时间。
//
// 注意，会议 不能 安排到整个活动的时间以外。
//
// 示例 1：
//
// 输入：eventTime = 5, k = 1, startTime = [1,3], endTime = [2,5]
//
// 输出：2
//
// 解释：
//
// [图示见题面]
//
// 将 [1, 2] 的会议安排到 [2, 3] ，得到空余时间 [0, 2] 。
//
// 示例 2：
//
// 输入：eventTime = 10, k = 1, startTime = [0,2,9], endTime = [1,4,10]
//
// 输出：6
//
// 解释：
//
// [图示见题面]
//
// 将 [2, 4] 的会议安排到 [1, 3] ，得到空余时间 [3, 9] 。
//
// 示例 3：
//
// 输入：eventTime = 5, k = 2, startTime = [0,1,2,3,4], endTime = [1,2,3,4,5]
//
// 输出：0
//
// 解释：
//
// 活动中的所有时间都被会议安排满了。
//
// 提示：
//
// - 1 <= eventTime <= 10^9
//
// - n == startTime.length == endTime.length
//
// - 2 <= n <= 10^5
//
// - 1 <= k <= n
//
// - 0 <= startTime[i] < endTime[i] <= eventTime
//
// - endTime[i] <= startTime[i + 1] 其中 i 在范围 [0, n - 2] 之间。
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
