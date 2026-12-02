// ============================================================================
// 1763. 最长的美好子字符串 - 方法二：枚举 + 位运算
//
// 【算法思路】
// 英文字母共 26 对大小写，可用两个 32 位整数 lower 和 upper 作为位掩码，分别记录子串中出现的小写与大写字母。
// 枚举子串起点 i，右端点 j 向右扩展时更新对应位掩码；子串为美好字符串当且仅当 lower == upper。
// 若满足 lower == upper 且当前长度严格大于最大长度 mx，则更新答案，将单次校验降至 O(1)。
//
// 【图示推演】
// 以 s = 「YazaAay」 起点 i=3 为例：
//   j=3 ('a'): lower=0b1, upper=0b0 -> 不相等
//   j=4 ('A'): lower=0b1, upper=0b1 -> 相等，长度 2 -> 更新答案 「aA」
//   j=5 ('a'): lower=0b1, upper=0b1 -> 相等，长度 3 -> 更新答案 「aAa」
//   j=6 ('y'): lower=0b100...1, upper=0b1 -> 不相等
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，两层循环枚举子串，位掩码校验仅需 O(1)。
// 空间复杂度：O(1)，仅使用两个整数位掩码。
// ============================================================================

function longestNiceSubstring(s: string): string {
    const n = s.length;
    let ans = '';
    for (let i = 0; i < n; i++) {
        let lower = 0,
            upper = 0;
        for (let j = i; j < n; j++) {
            const c = s.charCodeAt(j);
            // 根据 ASCII 码区分小写与大写字母并置位对应掩码
            if (c > 96) {
                lower |= 1 << (c - 97);
            } else {
                upper |= 1 << (c - 65);
            }
            // 当小写与大写位掩码完全一致且更长时更新答案
            if (lower == upper && j - i + 1 > ans.length) {
                // 截取当前最优的美好子串
                ans = s.substring(i, j + 1);
            }
        }
    }
    return ans;
}
