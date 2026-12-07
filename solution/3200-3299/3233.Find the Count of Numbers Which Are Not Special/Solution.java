// clang-format off
// ============================================================================
// 3233. 统计不是特殊数字的数字数量 - 方法一：数学
// 【题目描述】
// 给你两个 正整数 l 和 r。对于任何数字 x，x 的所有正因数（除了 x 本身）被称为 x 的 真因数。
//
// 如果一个数字恰好仅有两个 真因数，则称该数字为 特殊数字。例如：
//
// - 数字 4 是 特殊数字，因为它的真因数为 1 和 2。
//
// - 数字 6 不是 特殊数字，因为它的真因数为 1、2 和 3。
//
// 返回区间 [l, r] 内 不是 特殊数字 的数字数量。
//
// 示例 1：
//
// 输入： l = 5, r = 7
//
// 输出： 3
//
// 解释：
//
// 区间 [5, 7] 内不存在特殊数字。
//
// 示例 2：
//
// 输入： l = 4, r = 16
//
// 输出： 11
//
// 解释：
//
// 区间 [4, 16] 内的特殊数字为 4 和 9。
//
// 提示：
//
// - 1 <= l <= r <= 10^9
//
// 【算法思路】
// 恰有两个真因数等价于共有三个正因数，只有质数的平方 p^2 满足该性质（因数为 1, p, p^2）。
// 利用埃氏筛预处理 31623（即 ceil(sqrt(10^9))）以内的所有质数，统计区间 [ceil(sqrt(l)), floor(sqrt(r))] 内的质数个数 cnt，用区间总长度减去 cnt 即为答案。
// 【图示推演】
// 示例: l = 4, r = 16
// lo = ceil(sqrt(4)) = 2, hi = floor(sqrt(16)) = 4
// 区间 [2, 4] 内的质数: 2, 3 -> cnt = 2 (对应特殊数字 4, 9)
// 非特殊数字数量 = (16 - 4 + 1) - 2 = 11
// 【复杂度分析】
// 时间复杂度 O(sqrt(m) log log sqrt(m) + sqrt(r) - sqrt(l))，空间复杂度 O(sqrt(m))，其中 m = 10^9。
// ============================================================================
// clang-format on

class Solution {
    static int m = 31623;
    static boolean[] primes = new boolean[m + 1];

    static {
        Arrays.fill(primes, true);
        primes[0] = primes[1] = false;
        // 埃氏筛预处理 sqrt(10^9) 以内的质数标记表
        for (int i = 2; i <= m; i++) {
            if (primes[i]) {
                for (int j = i + i; j <= m; j += i) {
                    primes[j] = false;
                }
            }
        }
    }

    public int nonSpecialCount(int l, int r) {
        // 计算质数平方根的合法范围 [lo, hi]
        int lo = (int) Math.ceil(Math.sqrt(l));
        int hi = (int) Math.floor(Math.sqrt(r));
        int cnt = 0;
        for (int i = lo; i <= hi; i++) {
            if (primes[i]) {
                cnt++;
            }
        }
        // 区间总长度减去特殊数字（质数平方）个数
        return r - l + 1 - cnt;
    }
}