// ============================================================================
// 1156. 单字符重复子串的最大长度 - 方法一：双指针
// 【题目描述】
// 如果字符串中的所有字符都相同，那么这个字符串是单字符重复的字符串。
//
// 给你一个字符串 text，你只能交换其中两个字符一次或者什么都不做，然后得到一些单字符重复的子串。返回其中最长的子串的长度。
//
// 示例 1：
//
// 输入：text = "ababa"
// 输出：3
//
// 示例 2：
//
// 输入：text = "aaabaaa"
// 输出：6
//
// 示例 3：
//
// 输入：text = "aaabbaaa"
// 输出：4
//
// 示例 4：
//
// 输入：text = "aaaaa"
// 输出：5
//
// 示例 5：
//
// 输入：text = "abcdef"
// 输出：1
//
// 提示：
//
// - 1 <= text.length <= 20000
//
// - text 仅由小写英文字母组成。
//
// 【算法思路】
// 先统计每个字符在 text 中的全局出现次数 cnt。用双指针切出每段连续相同字符 [i, j-1]（长度 l），再跳过单个不同字符 text[j]，向右延伸同字符段 [j+1, k-1]（长度 r）。
// 至多交换一次时，可将两段拼起或向单段末尾换入一个远处的相同字符，因此候选长度为 min(l + r + 1, cnt[text[i]])，随后令 i = j 继续枚举。
// 【图示推演】
// 以 text = 「aaabaaa」为例，cnt['a'] = 6：
//   i=0: [0..2] 为 aaa (l=3)，跳过 text[3]='b'，[4..6] 为 aaa (r=3)
//   候选长度 = min(3 + 3 + 1, cnt['a']) = min(7, 6) = 6
//   取所有段的最大值 -> 返回 6。
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符最多被指针扫描两次；空间复杂度：O(C)，字符集大小 C = 26。
// ============================================================================

function maxRepOpt1(text: string): number {
    const idx = (c: string) => c.charCodeAt(0) - 'a'.charCodeAt(0);
    const cnt: number[] = new Array(26).fill(0);
    for (const c of text) {
        // 统计各字符全局出现次数
        cnt[idx(c)]++;
    }
    let ans = 0;
    let i = 0;
    const n = text.length;
    while (i < n) {
        let j = i;
        // 计算当前连续相同字符段长度 l
        while (j < n && text[j] === text[i]) {
            ++j;
        }
        const l = j - i;
        let k = j + 1;
        // 跳过单个不同字符后计算右侧同字符段长度 r
        while (k < n && text[k] === text[i]) {
            ++k;
        }
        const r = k - j - 1;
        // 更新最大长度：min(cnt[c], l + r + 1)
        ans = Math.max(ans, Math.min(cnt[idx(text[i])], l + r + 1));
        i = j;
    }
    return ans;
}
