// clang-format off
// ============================================================================
// 564. 寻找最近的回文数 - 方法一：构造候选回文数
//
// 【题目描述】
// 给定一个表示整数的字符串 n ，返回与它最近的回文整数（不包括自身）。如果不止一个，返回较小的那个。
//
// “最近的”定义为两个整数差的绝对值最小。
//
// 示例 1:
//
// 输入: n = "123"
// 输出: "121"
//
// 示例 2:
//
// 输入: n = "1"
// 输出: "0"
// 解释: 0 和 2是最近的回文，但我们返回最小的，也就是 0。
//
// 提示:
//
// - 1 <= n.length <= 18
//
// - n 只由数字组成
//
// - n 不含前导 0
//
// - n 代表在 [1, 10^18 - 1] 范围内的整数
//
// 【算法思路】
// 与长度为 l 的整数 x 最近的回文数只可能来自五类候选：位数退化边界 10^(l-1)-1、进位边界 10^l+1，
// 以及将原数前半部分 left（含中间位）分别加 -1、0、+1 后按长度奇偶镜像拼接得到的回文数。
// 剔除原数本身后，按与 x 的绝对差最小、差值相同时数值更小的规则选出最优候选。
//
// 【图示推演】
//   例 n = 「123」 (l=3, left=12):
//   边界候选: 10^2 - 1 = 99,  10^3 + 1 = 1001
//   前缀 +-1 镜像: 11 -> 111,  12 -> 121,  13 -> 131
//   候选集 {99, 111, 121, 131, 1001} 剔除 123 后距 123 最近为 121。
//
// 【复杂度分析】
// 时间复杂度 O(l)，空间复杂度 O(l)，其中 l 为字符串 n 的长度。
//
// 【语言实现说明】
// 使用 java.math.BigInteger 避免 10^18 进位至 10^18+1 时溢出 long 边界风险。
// ============================================================================
// clang-format on

import java.math.BigInteger;

class Solution {
    public String nearestPalindromic(String n) {
        BigInteger x = new BigInteger(n);
        int l = n.length();
        Set<BigInteger> res = new HashSet<>();
        // 添加降位 99...9 与升位 100...01 候选回文数
        res.add(BigInteger.TEN.pow(l - 1).subtract(BigInteger.ONE));
        res.add(BigInteger.TEN.pow(l).add(BigInteger.ONE));
        BigInteger left = new BigInteger(n.substring(0, (l + 1) / 2));
        // 对前半段分别做 -1、0、+1 偏移后镜像构造三个同位数附近回文
        for (int d = -1; d <= 1; ++d) {
            BigInteger i = left.add(BigInteger.valueOf(d));
            BigInteger j = l % 2 == 0 ? i : i.divide(BigInteger.TEN);
            while (j.signum() > 0) {
                i = i.multiply(BigInteger.TEN).add(j.mod(BigInteger.TEN));
                j = j.divide(BigInteger.TEN);
            }
            res.add(i);
        }
        // 移除原值 x 后，比较距离与数值大小选出最佳答案
        res.remove(x);
        BigInteger ans = null;
        for (BigInteger t : res) {
            BigInteger dist = t.subtract(x).abs();
            if (ans == null || dist.compareTo(ans.subtract(x).abs()) < 0
                || (dist.compareTo(ans.subtract(x).abs()) == 0 && t.compareTo(ans) < 0)) {
                ans = t;
            }
        }
        return ans.toString();
    }
}
