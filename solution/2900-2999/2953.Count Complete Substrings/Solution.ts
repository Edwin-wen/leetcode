// ============================================================================
// 2953. 统计完全子字符串 - 方法一：枚举字符种类数 + 滑动窗口
//
// 【算法思路】
// 首先根据条件二（相邻字符字母表距离 <= 2），用双指针将原串切分为若干极长合法段，完全子串不可能跨越段边界。
// 在每一段 s 内，由于字符种类最多为 26，枚举子串包含的字符种类数 i (1 <= i <= 26)，此时合法子串长度固定为 l = i * k。
// 使用长度为 l 的定长滑动窗口，维护每个字符的出现次数 cnt 及「出现次数的频次」freq；每当 freq[k] == i 时即找到一个完全子串。
//
// 【图示推演】
// 以 word = 「igigee」, k = 2 为例：
//   相邻差 <= 2 切分：|i-g|=2, |g-i|=2, |i-g|=2, |g-e|=2, |e-e|=0 -> 整段 「igigee」
//   枚举种类数 i=1 (l=2): 窗口 [ig], [gi], [ig], [ge], [ee] -> 「ee」 满足 freq[2]==1 (+1)
//   枚举种类数 i=2 (l=4): 窗口 [igig], [gige], [igee] -> 「igig」 满足 freq[2]==2 (+1)
//   枚举种类数 i=3 (l=6): 窗口 [igigee] -> i:2, g:2, e:2，满足 freq[2]==3 (+1)
//   总计返回 3
//
// 【复杂度分析】
// 时间复杂度：O(n * |Sigma|)，|Sigma| = 26，每段最多枚举 26 次定长滑动窗口。
// 空间复杂度：O(|Sigma|)，仅需维护字符计数数组与频次哈希表。
// ============================================================================

function countCompleteSubstrings(word: string, k: number): number {
    const f = (s: string): number => {
        const m = s.length;
        let ans = 0;
        // 枚举字符种类数 i (1~26)，对应定长窗口 l = i * k
        for (let i = 1; i <= 26 && i * k <= m; i++) {
            const l = i * k;
            const cnt: number[] = new Array(26).fill(0);
            for (let j = 0; j < l; j++) {
                cnt[s.charCodeAt(j) - 'a'.charCodeAt(0)]++;
            }
            const freq: { [key: number]: number } = {};
            for (const x of cnt) {
                if (x > 0) {
                    freq[x] = (freq[x] || 0) + 1;
                }
            }
            // 恰有 i 种字符出现 k 次时累加答案
            if (freq[k] === i) {
                ans++;
            }

            for (let j = l; j < m; j++) {
                const a = s.charCodeAt(j) - 'a'.charCodeAt(0);
                const b = s.charCodeAt(j - l) - 'a'.charCodeAt(0);

                // 滑窗右移：同步更新入窗字符 a 与出窗字符 b 的频次
                freq[cnt[a]]--;
                cnt[a]++;
                freq[cnt[a]] = (freq[cnt[a]] || 0) + 1;

                freq[cnt[b]]--;
                cnt[b]--;
                freq[cnt[b]] = (freq[cnt[b]] || 0) + 1;

                if (freq[k] === i) {
                    ans++;
                }
            }
        }

        return ans;
    };

    let n = word.length;
    let ans = 0;
    for (let i = 0; i < n;) {
        let j = i + 1;
        // 按相邻字符码差 <= 2 将原串切分为极长合法段
        while (j < n && Math.abs(word.charCodeAt(j) - word.charCodeAt(j - 1)) <= 2) {
            j++;
        }
        ans += f(word.substring(i, j));
        i = j;
    }
    return ans;
}
