// clang-format off
// ============================================================================
// 2217. 找到指定长度的回文数 - 方法一：构造前半部分
// 【题目描述】
// 给你一个整数数组 queries 和一个 正 整数 intLength ，请你返回一个数组 answer ，其中 answer[i] 是长度为 intLength 的 正回文数 中第 queries[i] 小的数字，如果不存在这样的回文数，则为 -1 。
//
// 回文数 指的是从前往后和从后往前读一模一样的数字。回文数不能有前导 0 。
//
// 示例 1：
//
// 输入：queries = [1,2,3,4,5,90], intLength = 3
// 输出：[101,111,121,131,141,999]
// 解释：
// 长度为 3 的最小回文数依次是：
// 101, 111, 121, 131, 141, 151, 161, 171, 181, 191, 202, ...
// 第 90 个长度为 3 的回文数是 999 。
//
// 示例 2：
//
// 输入：queries = [2,4,6], intLength = 4
// 输出：[1111,1331,1551]
// 解释：
// 长度为 4 的前 6 个回文数是：
// 1001, 1111, 1221, 1331, 1441 和 1551 。
//
// 提示：
//
// - 1 <= queries.length <= 5 * 10^4
//
// - 1 <= queries[i] <= 10^9
//
// - 1 <= intLength <= 15
//
// 【算法思路】
// 长度为 intLength 的正回文数由其前半部分（长度 l = ceil(intLength / 2)）唯一决定，且按前半部分大小严格递增。不含前导 0 的前半部分取值范围为 [10^(l-1), 10^l - 1]。
// 对于第 q 小的查询，前半部分为 v = 10^(l-1) + q - 1；若 v > 10^l - 1 说明不存在对应回文数，返回 -1。否则将 v 镜像拼接到尾部即可（当 intLength 为奇数时，反转部分需去掉最中间重复的那一位）。
// 【图示推演】
// 以 queries = [1, 2, 90], intLength = 3 为例：
// 前半长度 l = (3 + 1) / 2 = 2，范围 [10, 99]
// q = 1  -> v = 10 -> 镜像去掉中间位 '0' 得 「10」+「1」 = 101
// q = 2  -> v = 11 -> 镜像去掉中间位 '1' 得 「11」+「1」 = 111
// q = 90 -> v = 99 -> 镜像去掉中间位 '9' 得 「99」+「9」 = 999
// 【复杂度分析】
// 时间复杂度：O(m * intLength)，其中 m 为 queries 长度，每次查询构造长度为 intLength 的回文数。
// 空间复杂度：O(intLength)（不计返回结果数组空间）。
// ============================================================================
// clang-format on

class Solution {
    public long[] kthPalindrome(int[] queries, int intLength) {
        int n = queries.length;
        long[] ans = new long[n];
        // 确定前半部分长度 l 以及范围 [start, end]
        int l = (intLength + 1) >> 1;
        long start = (long) Math.pow(10, l - 1);
        long end = (long) Math.pow(10, l) - 1;
        for (int i = 0; i < n; ++i) {
            // 计算第 queries[i] 小回文数的前半部分 v，超出上界则填 -1
            long v = start + queries[i] - 1;
            if (v > end) {
                ans[i] = -1;
                continue;
            }
            String s = "" + v;
            // 反转前半部分并按长度奇偶截取后拼接成完整回文数
            s += new StringBuilder(s).reverse().substring(intLength % 2);
            ans[i] = Long.parseLong(s);
        }
        return ans;
    }
}