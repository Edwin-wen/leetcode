// clang-format off
// ============================================================================
// 4026. 工位的最大间隔 - 方法一：贪心
// 【算法思路】
// 最大间隔必出现在某对相邻工人 (i, i+1) 之间；为使这对间隔最大，应让工人 0..i 尽量靠左匹配，工人 i+1..n-1 尽量靠右匹配。
// 从右向左双指针贪心预处理 suf[i]，表示在右侧工人已占据更右工位的前提下工人 i 能分到的最右工位下标。
// 再从左向右双指针贪心求工人 i 的最左匹配工位 pre，用 suf[i+1] - pre 更新最大间隔。
// 【图示推演】
// 示例 skill = 「cbc」, station = 「cbcdbc」(下标 0..5)：
//   从右向左求最右匹配 suf：
//     i=2 ('c') -> suf[2] = 5；i=1 ('b') -> suf[1] = 4
//   从左向右求最左匹配 pre 并更新间隔：
//     i=0 ('c') -> pre = 0，间隔 suf[1]-0 = 4-0 = 4
//     i=1 ('b') -> pre = 1，间隔 suf[2]-1 = 5-1 = 4 -> 答案 4
// 【复杂度分析】
// 时间复杂度：O(n + m)，左右两趟双指针扫描各遍历 station 一次。
// 空间复杂度：O(n)，用于存储后缀最右匹配位置数组 suf。
// ============================================================================
// clang-format on

class Solution {
    public int maximumGap(String skill, String station) {
        int n = skill.length();
        int m = station.length();

        int[] suf = new int[n];
        int j = m - 1;

        // 从右向左贪心，记录工人 i 的最右合法工位 suf[i]
        for (int i = n - 1; i > 0; i--) {
            while (station.charAt(j) != skill.charAt(i)) {
                j--;
            }

            suf[i] = j;
            j--;
        }

        int ans = 0;
        int pre = 0;

        // 从左向右贪心，记录工人 i 的最左合法工位 pre
        for (int i = 0; i < n - 1; i++) {
            while (station.charAt(pre) != skill.charAt(i)) {
                pre++;
            }

            // 用 suf[i+1] - pre 更新最大相邻工位间隔
            ans = Math.max(ans, suf[i + 1] - pre);
            pre++;
        }

        return ans;
    }
}