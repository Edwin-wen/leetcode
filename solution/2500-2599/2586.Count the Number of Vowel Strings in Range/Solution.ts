// ============================================================================
// 2586. 统计范围内的元音字符串数 - 方法一：模拟
//
// 【算法思路】
// 1. 仅需统计下标区间 [left, right] 内首尾字符均属于元音集合 {a, e, i, o, u} 的字符串个数。
// 2. 编写辅助函数或集合判断单字符是否为元音，遍历区间内每个单词检查首字符和尾字符，满足条件则累加计数。
//
// 【图示推演】
// 示例: words = [「are」, 「amy」, 「u」], left = 0, right = 2
// i=0: 「are」 首 'a' 尾 'e' -> 均为元音，ans = 1
// i=1: 「amy」 首 'a' 尾 'y' -> 尾非元音，ans = 1
// i=2: 「u」   首 'u' 尾 'u' -> 均为元音，ans = 2
//
// 【复杂度分析】
// 时间复杂度：O(right - left + 1)，空间复杂度：O(1)。
// ============================================================================

function vowelStrings(words: string[], left: number, right: number): number {
    let ans = 0;
    // 定义小写元音字母集合
    const check: string[] = ['a', 'e', 'i', 'o', 'u'];
    for (let i = left; i <= right; ++i) {
        const w = words[i];
        // 检查首尾字符是否均为元音
        if (check.includes(w[0]) && check.includes(w.at(-1))) {
            ++ans;
        }
    }
    return ans;
}
