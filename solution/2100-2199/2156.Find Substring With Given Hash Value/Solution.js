// ============================================================================
// 2156. 查找给定哈希值的子串 - 方法一：滑动窗口 + 倒序遍历
//
// 【题目描述】
// 给定整数 p 和 m ，一个长度为 k 且下标从 0 开始的字符串 s 的哈希值按照如下函数计算：
//
// - hash(s, p, m) = (val(s[0]) * p^0 + val(s[1]) * p^1 + ... + val(s[k-1]) * p^k-1) mod m.
//
// 其中 val(s[i]) 表示 s[i] 在字母表中的下标，从 val('a') = 1 到 val('z') = 26 。
//
// 给你一个字符串 s 和整数 power，modulo，k 和 hashValue 。请你返回 s 中 第一个 长度为 k 的 子串 sub ，满足 hash(sub, power, modulo) == hashValue 。
//
// 测试数据保证一定 存在 至少一个这样的子串。
//
// 子串 定义为一个字符串中连续非空字符组成的序列。
//
// 示例 1：
//
// 输入：s = "leetcode", power = 7, modulo = 20, k = 2, hashValue = 0
// 输出："ee"
// 解释："ee" 的哈希值为 hash("ee", 7, 20) = (5 * 1 + 5 * 7) mod 20 = 40 mod 20 = 0 。
// "ee" 是长度为 2 的第一个哈希值为 0 的子串，所以我们返回 "ee" 。
//
// 示例 2：
//
// 输入：s = "fbxzaad", power = 31, modulo = 100, k = 3, hashValue = 32
// 输出："fbx"
// 解释："fbx" 的哈希值为 hash("fbx", 31, 100) = (6 * 1 + 2 * 31 + 24 * 31^2) mod 100 = 23132 mod 100 = 32 。
// "bxz" 的哈希值为 hash("bxz", 31, 100) = (2 * 1 + 24 * 31 + 26 * 31^2) mod 100 = 25732 mod 100 = 32 。
// "fbx" 是长度为 3 的第一个哈希值为 32 的子串，所以我们返回 "fbx" 。
// 注意，"bxz" 的哈希值也为 32 ，但是它在字符串中比 "fbx" 更晚出现。
//
// 提示：
//
// - 1 <= k <= s.length <= 2 * 10^4
//
// - 1 <= power, modulo <= 10^9
//
// - 0 <= hashValue < modulo
//
// - s 只包含小写英文字母。
//
// - 测试数据保证一定 存在 满足条件的子串。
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
//
// 【语言实现说明】
// JavaScript 普通 Number 仅支持 53 位安全整数，乘法取模易溢出，本实现使用 BigInt 进行精确大整数模运算。
// ============================================================================

/**
 * @param {string} s
 * @param {number} power
 * @param {number} modulo
 * @param {number} k
 * @param {number} hashValue
 * @return {string}
 */
var subStrHash = function (s, power, modulo, k, hashValue) {
    let h = BigInt(0),
        p = BigInt(1);
    const n = s.length;
    const mod = BigInt(modulo);
    for (let i = n - 1; i >= n - k; --i) {
        const val = BigInt(s.charCodeAt(i) - 'a'.charCodeAt(0) + 1);
        // 使用 BigInt 倒序计算末尾 k 个字符的初始哈希值
        h = (((h * BigInt(power)) % mod) + val) % mod;
        if (i !== n - k) {
            // 同步计算最高位权重 power^(k-1) % mod
            p = (p * BigInt(power)) % mod;
        }
    }
    let j = n - k;
    for (let i = n - k - 1; i >= 0; --i) {
        const pre = BigInt(s.charCodeAt(i + k) - 'a'.charCodeAt(0) + 1);
        const cur = BigInt(s.charCodeAt(i) - 'a'.charCodeAt(0) + 1);
        // 窗口左移：扣除移出字符的最高位贡献，乘 power 后加上新字符
        h = ((((h - ((pre * p) % mod) + mod) * BigInt(power)) % mod) + cur) % mod;
        if (Number(h) === hashValue) {
            j = i;
        }
    }
    return s.substring(j, j + k);
};
