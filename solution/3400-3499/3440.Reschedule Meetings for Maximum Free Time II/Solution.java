// clang-format off
// ============================================================================
// 3440. 重新安排会议得到最多空余时间 II - 方法一：贪心 + 前后缀最大空闲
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
