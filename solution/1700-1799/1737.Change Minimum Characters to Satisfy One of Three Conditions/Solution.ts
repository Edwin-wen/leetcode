// ============================================================================
// 1737. 满足三条件之一需改变的最少字符数 - 方法一：频次统计 + 枚举分界字母
//
// 【算法思路】
// 先统计字符串 a 和 b 中 26 个小写字母的频次 cnt1、cnt2，再分别枚举三种条件的最小修改代价：
// 1. 条件三（全变为同一字母）：枚举目标字母 i (0..25)，两串中非 i 的字符都需要修改，代价为 m + n - cnt1[i] - cnt2[i]。
// 2. 条件一（a 严格小于 b）：枚举分界字母 i (1..25)，令 a 中所有字符 < i、b 中所有字符 >= i，需修改 a 中 >= i 的字符与 b 中 < i 的字符。
// 3. 条件二（b 严格小于 a）：与条件一对称，交换 cnt1 与 cnt2 枚举即可。
//
// 【图示推演】
// 例：a = 「aba」(m=3), b = 「caa」(n=3)
//   cnt1 = {a:2, b:1}, cnt2 = {a:2, c:1}
//   条件三：目标 'a' -> 代价 3+3-2-2 = 2
//   条件一 (a < b)：分界 i='c'(2) -> a中>=c有0个，b中<c有2个('a','a') -> 代价 2
//   条件二 (b < a)：最小代价 3
//   取三者最小值 -> 返回 2
//
// 【复杂度分析】
// - 时间复杂度：O(m + n + C^2)（若配合前缀和可优化为 O(m + n + C)），其中 C = 26。
// - 空间复杂度：O(C)，用于存储长度为 26 的字母频次数组。
//
// 【语言实现说明】
// 本实现使用滚动前缀和 pre1、pre2 在单次 O(C) 循环内同步计算三种条件的最小代价。
// ============================================================================

function minCharacters(a: string, b: string): number {
    const m = a.length,
        n = b.length;
    let count1 = new Array(26).fill(0);
    let count2 = new Array(26).fill(0);
    const base = 'a'.charCodeAt(0);

    for (let char of a) {
        count1[char.charCodeAt(0) - base]++;
    }
    for (let char of b) {
        count2[char.charCodeAt(0) - base]++;
    }

    let pre1 = 0,
        pre2 = 0;
    let ans = m + n;
    for (let i = 0; i < 25; i++) {
        // 累加字母 0..i 的前缀频次 pre1、pre2
        pre1 += count1[i];
        pre2 += count2[i];
        // case1， case2， case3
        // 同步更新条件一(a<=i<b)、条件二(b<=i<a)与条件三(全为i)的最小操作数
        ans = Math.min(ans, m - pre1 + pre2, pre1 + n - pre2, m + n - count1[i] - count2[i]);
    }
    // 补算条件三目标字母为 'z' (i=25) 的情况
    ans = Math.min(ans, m + n - count1[25] - count2[25]);

    return ans;
}
