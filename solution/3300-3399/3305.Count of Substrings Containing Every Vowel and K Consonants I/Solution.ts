// ============================================================================
// 3305. 元音辅音字符串计数 I - 方法一：问题转换 + 滑动窗口
// 【算法思路】
// 「恰好包含 k 个辅音且 5 种元音齐全」的子串数难以直接单调滑窗，可转化为「至少包含 k 个辅音且 5 种元音齐全」的子串数 f(k) 减去「至少包含 k + 1 个辅音且 5 种元音齐全」的子串数 f(k + 1)。
// 计算 f(k) 时用哈希表 cnt 维护窗口内元音频次、x 维护辅音个数：右端扩张后，只要 x >= k 且 len(cnt) == 5 就不断右移左边界 l 直至不满足，此时以 [0, l-1] 为起点的 l 个子串均满足条件，累加 ans += l。
// 【图示推演】
// word = 「ieaouqqieaouqq」, k = 1
// f(1): 统计所有含 5 元音且辅音 >= 1 的子串总数
// f(2): 统计所有含 5 元音且辅音 >= 2 的子串总数
// 恰好含 1 个辅音的合法子串数 = f(1) - f(2) = 3
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n = len(word)，两次滑动窗口均为线性。
// 空间复杂度：O(1)，哈希表最多存储 5 个元音字母。
// ============================================================================

function countOfSubstrings(word: string, k: number): number {
    const f = (k: number): number => {
        let ans = 0;
        let l = 0,
            x = 0;
        const cnt = new Map<string, number>();

        const vowel = (c: string): boolean => {
            return c === 'a' || c === 'e' || c === 'i' || c === 'o' || c === 'u';
        };

        for (const c of word) {
            if (vowel(c)) {
                cnt.set(c, (cnt.get(c) || 0) + 1);
            } else {
                x++;
            }

            // 当辅音数 >= k 且 5 种元音齐全时不断右移左边界 l
            while (x >= k && cnt.size === 5) {
                const d = word[l++];
                if (vowel(d)) {
                    cnt.set(d, cnt.get(d)! - 1);
                    if (cnt.get(d) === 0) {
                        cnt.delete(d);
                    }
                } else {
                    x--;
                }
            }
            // 累加当前右端点对应的 l 个合法子串
            ans += l;
        }

        return ans;
    };

    // 返回 f(k) - f(k + 1) 即为恰好 k 个辅音的答案
    return f(k) - f(k + 1);
}
