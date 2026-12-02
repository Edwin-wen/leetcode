// ============================================================================
// 1371. 每个元音包含偶数次的最长子字符串 - 方法一：前缀异或 + 数组或哈希表
// 【算法思路】
// 用 5 位二进制掩码 mask 表示当前前缀中 a、e、i、o、u 出现次数的奇偶性（0 为偶，1 为奇）。
// 两个前缀的 mask 相同当且仅当它们之间的子串各元音均出现偶数次。记录每种 mask 首次出现的位置 d[mask]，遍历时用当前下标与 d[mask] 之差更新最大长度。
// 【图示推演】
// s = 「leetcodeisgreat」
// i=0(空): mask=00000, d[0]=0
// i=2('e'): mask=00010, d[2]=2; i=3('e'): mask=00000 -> ans=3
// i=5('c'): mask=00000 -> ans=5 (「leetc」含 2 个 e)
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(1)（掩码状态共 32 种），其中 n 为字符串长度。
// ============================================================================

function findTheLongestSubstring(s: string): number {
    const vowels = 'aeiou';
    const d: number[] = Array(32).fill(1 << 29);
    d[0] = 0;
    let [ans, mask] = [0, 0];
    for (let i = 1; i <= s.length; i++) {
        const c = s[i - 1];
        for (let j = 0; j < 5; j++) {
            if (c === vowels[j]) {
                // 遇到元音字母时翻转对应奇偶位
                mask ^= 1 << j;
                break;
            }
        }
        // 与同掩码最早位置作差更新最长长度
        ans = Math.max(ans, i - d[mask]);
        // 维护该掩码最早出现的位置
        d[mask] = Math.min(d[mask], i);
    }
    return ans;
}
