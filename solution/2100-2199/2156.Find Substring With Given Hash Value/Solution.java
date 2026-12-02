// clang-format off
// ============================================================================
// 2156. 查找给定哈希值的子串 - 方法一：滑动窗口 + 倒序遍历
//
// 【算法思路】
// 若从左向右滑动窗口，移除左端字符涉及除以 power 取模，需要求模逆元且 modulo 不一定与 power 互质；改为从右向左倒序滑窗，只需乘法、加减法与取模。
// 先用秦九韶算法倒序算出末尾长度 k 子串的哈希值 h 及最高位权重 p = power^(k-1) mod modulo；再向左滑动窗口，每次减去移出的最高位贡献 pre * p，整体乘 power 后加上新移入的最低位 cur，若命中 hashValue 则更新答案起点 j（越靠左越覆盖，最终得到第一个匹配子串）。
//
// 【图示推演】
// 以 s = 「leetcode」, power = 7, modulo = 20, k = 2, hashValue = 0 为例：
//   初始末尾子串 「de」(i=6..7)：val(e)=5, val(d)=4, p = 7^1 = 7
//     h = (5*7 + 4) % 20 = 19
//   向左滑窗至 「ee」(i=1)：移除右侧 't' 贡献，乘 7 加 'e'
//     h = (5*7 + 5) % 20 = 0 == hashValue -> 更新 j = 1
//   继续滑至 i=0 (「le」) 未命中，最终返回 s[1:3] = 「ee」
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为字符串 s 的长度，倒序遍历一次完成所有窗口哈希计算。
// - 空间复杂度：O(1)，仅使用常数级辅助变量。
// ============================================================================
// clang-format on

class Solution {
    public String subStrHash(String s, int power, int modulo, int k, int hashValue) {
        long h = 0, p = 1;
        int n = s.length();
        for (int i = n - 1; i >= n - k; --i) {
            int val = s.charAt(i) - 'a' + 1;
            // 从右向左用秦九韶算法计算末尾窗口的初始哈希值
            h = ((h * power % modulo) + val) % modulo;
            if (i != n - k) {
                // 计算窗口最高位系数 power^(k-1) % modulo
                p = p * power % modulo;
            }
        }
        int j = n - k;
        for (int i = n - k - 1; i >= 0; --i) {
            int pre = s.charAt(i + k) - 'a' + 1;
            int cur = s.charAt(i) - 'a' + 1;
            // 移除右端字符贡献并左移幂次，再补上新移入的左端字符
            h = ((h - pre * p % modulo + modulo) * power % modulo + cur) % modulo;
            if (h == hashValue) {
                // 若当前窗口哈希等于目标值，更新最靠左的起始下标 j
                j = i;
            }
        }
        return s.substring(j, j + k);
    }
}