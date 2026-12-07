// clang-format off
// ============================================================================
// 3440. 重新安排会议得到最多空余时间 II - 方法一：贪心 + 前后缀最大空闲
//
// 【题目描述】
// 给你一个整数 eventTime 表示一个活动的总时长，这个活动开始于 t = 0 ，结束于 t = eventTime 。
//
// 同时给你两个长度为 n 的整数数组 startTime 和 endTime 。它们表示这次活动中 n 个时间 没有重叠 的会议，其中第 i 个会议的时间为 [startTime[i], endTime[i]] 。
//
// 你可以重新安排 至多 一个会议，安排的规则是将会议时间平移，且保持原来的 会议时长 ，你的目的是移动会议后 最大化 最长 连续空余时间。
//
// 请你返回重新安排会议以后，可以得到的 最大 空余时间。
//
// 注意，会议 不能 安排到整个活动的时间以外，且会议之间需要保持互不重叠。
//
// 注意：重新安排会议以后，会议之间的顺序可以发生改变。
//
// 示例 1：
//
// 输入：eventTime = 5, startTime = [1,3], endTime = [2,5]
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
// 输入：eventTime = 10, startTime = [0,7,9], endTime = [1,8,10]
//
// 输出：7
//
// 解释：
//
// [图示见题面]
//
// 将 [0, 1] 的会议安排到 [8, 9] ，得到空余时间 [0, 7] 。
//
// 示例 3：
//
// 输入：eventTime = 10, startTime = [0,3,7,9], endTime = [1,4,8,10]
//
// 输出：6
//
// 解释：
//
// [图示见题面]
//
// 将 [3, 4] 的会议安排到 [8, 9] ，得到空余时间 [1, 7] 。
//
// 示例 4：
//
// 输入：eventTime = 5, startTime = [0,1,2,3,4], endTime = [1,2,3,4,5]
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
// - 0 <= startTime[i] < endTime[i] <= eventTime
//
// - endTime[i] <= startTime[i + 1] 其中 i 在范围 [0, n - 2] 之间。
//
// 【算法思路】
// 对于第 i 个会议，其时长为 w = endTime[i] - startTime[i]，左右相邻非空闲边界为 l = (i == 0 ? 0 : endTime[i-1]) 与 r = (i == n-1 ? eventTime : startTime[i+1])。
// 若仅在 [l, r] 内平移会议 i，可得连续空闲 r - l - w；若在会议 i 左侧（pre[i - 1]）或右侧（suf[i + 1]）存在长度 >= w 的空闲段，则可将会议 i 整段搬离，腾出整段 r - l。
// 预处理前缀最大空闲数组 pre 与后缀最大空闲数组 suf，枚举每个会议取最大值即可。
//
// 【图示推演】
// 示例: eventTime = 10, start = [0, 7, 9], end = [1, 8, 10]
// 空闲段: [0, 6, 1, 0] -> pre=[0, 6, 6], suf=[6, 1, 0]
//   i=0 (w=1): l=0, r=7, 右侧 suf[1]=1 >= w -> 可搬走，空闲 = 7 - 0 = 7
//   i=1 (w=1): l=1, r=9, 原地平移 = 7
// 最终最大空闲时间为 7。
//
// 【复杂度分析】
// 时间复杂度：O(n)，预处理 pre、suf 与枚举会议各遍历一次。
// 空间复杂度：O(n)，用于存储前后缀最大空闲数组。
// ============================================================================
// clang-format on

class Solution {
    public int maxFreeTime(int eventTime, int[] startTime, int[] endTime) {
        int n = startTime.length;
        int[] pre = new int[n];
        int[] suf = new int[n];

        pre[0] = startTime[0];
        suf[n - 1] = eventTime - endTime[n - 1];

        // 预处理前缀最大空闲时间数组 pre
        for (int i = 1; i < n; i++) {
            pre[i] = Math.max(pre[i - 1], startTime[i] - endTime[i - 1]);
        }

        // 预处理后缀最大空闲时间数组 suf
        for (int i = n - 2; i >= 0; i--) {
            suf[i] = Math.max(suf[i + 1], startTime[i + 1] - endTime[i]);
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            int l = (i == 0) ? 0 : endTime[i - 1];
            int r = (i == n - 1) ? eventTime : startTime[i + 1];
            int w = endTime[i] - startTime[i];
            ans = Math.max(ans, r - l - w);

            // 若左侧或右侧存在足够容纳会议 i 的空闲段，则整段 [l, r] 均为空闲
            if (i > 0 && pre[i - 1] >= w) {
                ans = Math.max(ans, r - l);
            } else if (i + 1 < n && suf[i + 1] >= w) {
                ans = Math.max(ans, r - l);
            }
        }

        return ans;
    }
}
