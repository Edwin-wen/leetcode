// ============================================================================
// 2785. 将字符串中的元音字母排序 - 方法一：排序
// 【算法思路】
// 1. 遍历字符串 s，将所有大小写元音字母（a, e, i, o, u）提取到列表 vs 中。
// 2. 将 vs 按 ASCII 值升序排序。
// 3. 再次遍历 s，辅音字母保持原位不动，遇到元音字母时依次用 vs 中的排序结果替换。
// 【图示推演】
// 例: s = 「lEetcOde」
// 提取元音: vs = ['E', 'e', 'O', 'e'] -> 按 ASCII 排序: ['E', 'O', 'e', 'e']
// 按原位置回填元音: l [E] [O] t c [e] d [e] -> 「lEOtcede」
// 【复杂度分析】
// 时间复杂度：O(n log n)；空间复杂度：O(n)，其中 n 为字符串长度。
// ============================================================================

function sortVowels(s: string): string {
    const vowels = ['a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'];
    const vs = s
        .split('')
        // 过滤提取所有元音字母并按 ASCII 值升序排序
        .filter(c => vowels.includes(c))
        .sort();
    const ans: string[] = [];
    let j = 0;
    for (const c of s) {
        // 辅音保持不变，元音依次替换为排序后的对应字符
        ans.push(vowels.includes(c) ? vs[j++] : c);
    }
    return ans.join('');
}
