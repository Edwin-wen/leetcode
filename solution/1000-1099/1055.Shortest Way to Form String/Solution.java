// clang-format off
// ============================================================================
// 1055. 形成字符串的最短路径 - 方法一：贪心双指针
//
// 【算法思路】
// 要把 target 拆分成最少个数的 source 子序列，每一轮都应贪心地从 source 头部开始扫描，在一次遍历中尽可能多地连续匹配 target 的当前前缀。
// 用指针 j 指向 target 当前待匹配字符，i 从 0 扫到 source 末尾：每当 source[i] == target[j] 时两指针同时右移；一轮扫描若 j 毫无推进，说明 source 中不存在 target[j]，直接返回 -1。
//
// 【图示推演】
// source = 「abc」, target = 「abcbc」
// 第 1 轮 (j=0): i 扫「abc」依次匹配 target[0..2]=「abc」, j 推进到 3, ans=1
// 第 2 轮 (j=3): i 扫「abc」在 i=1,2 匹配 target[3..4]=「bc」, j 推进到 5==n, ans=2
// 返回 ans = 2
//
// 【复杂度分析】
// 时间复杂度：O(m * n)，最坏每轮仅匹配 1 个字符；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int shortestWay(String source, String target) {
        int m = source.length(), n = target.length();
        int ans = 0, j = 0;
        while (j < n) {
            int i = 0;
            boolean ok = false;
            // 双指针单趟扫描 source，尽可能匹配更多的 target 前缀
            while (i < m && j < n) {
                if (source.charAt(i) == target.charAt(j)) {
                    ok = true;
                    // 匹配成功则推进 target 指针 j
                    ++j;
                }
                ++i;
            }
            // 若本轮未匹配到任何字符则无解，返回 -1
            if (!ok) {
                return -1;
            }
            ++ans;
        }
        return ans;
    }
}