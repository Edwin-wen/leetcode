// ============================================================================
// 2606. 找到最大开销的子字符串 - 方法二：转化为最大子数组和问题
// 【算法思路】
// 先预处理每个小写字母对应的价值，问题即转化为求价值数组的最大子数组和（允许空子数组，故答案下界为 0）。
// 使用 Kadane 算法，用 f 表示以当前字符结尾的最大子串开销：若前一段开销 f < 0 则舍弃并从 0 重新累加，即 f = max(f, 0) + v，
// 每步用 f 更新全局最大值 ans。
// 【图示推演】
// s = 「adaa」, 价值序列 [1, -1000, 1, 1]：
//   'a'(+1):    f = max(0,0)+1 = 1,       ans = 1
//   'd'(-1000): f = max(1,0)-1000 = -999, ans = 1
//   'a'(+1):    f = max(-999,0)+1 = 1,    ans = 1
//   'a'(+1):    f = max(1,0)+1 = 2,       ans = 2 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(n + C)，其中 n 为 s 的长度，C = 26。
// 空间复杂度：O(C)。
// ============================================================================

function maximumCostSubstring(s: string, chars: string, vals: number[]): number {
    // 预处理各字母价值表
    const d: number[] = Array.from({ length: 26 }, (_, i) => i + 1);
    for (let i = 0; i < chars.length; ++i) {
        d[chars.charCodeAt(i) - 97] = vals[i];
    }
    let ans = 0;
    let f = 0;
    for (const c of s) {
        // Kadane 状态转移并更新全局最大开销
        f = Math.max(f, 0) + d[c.charCodeAt(0) - 97];
        ans = Math.max(ans, f);
    }
    return ans;
}
