// ============================================================================
// 966. 元音拼写检查器 - 方法一：三级哈希表预处理
// 【算法思路】
// 题目规定了三级匹配优先级：1）完全匹配（区分大小写）；2）忽略大小写匹配；3）忽略大小写且元音互换匹配；同优先级取 wordlist 中最先出现的单词。
// 预处理三张表：集合 s 存原词；哈希表 low 存「小写形式 -> 首个原词」；哈希表 pat 存「小写且元音替换为 * -> 首个原词」。对每个查询 q 按 s -> low -> pat 的顺序依次查找，均未命中则返回空字符串。
// 【图示推演】
// 例：wordlist = [「KiTe」, 「kite」]，queries = [「kite」, 「Kite」, 「keti」]
// 预处理：s={KiTe, kite}，low={kite: KiTe}，pat={k*t*: KiTe}
// 「kite」 命中 s -> 「kite」；「Kite」 命中 low -> 「KiTe」；「keti」 转 k*t* 命中 pat -> 「KiTe」。
// 【复杂度分析】
// 时间复杂度：O((n + m) * L)，n、m 为词表和查询数量，L 为单词平均长度。空间复杂度：O(n * L)。
// ============================================================================

function spellchecker(wordlist: string[], queries: string[]): string[] {
    const s = new Set(wordlist);
    const low = new Map<string, string>();
    const pat = new Map<string, string>();

    const f = (w: string): string => {
        let res = '';
        for (const c of w) {
            // 将元音字母统一替换为 *
            if ('aeiou'.includes(c)) {
                res += '*';
            } else {
                res += c;
            }
        }
        return res;
    };

    for (const w of wordlist) {
        let t = w.toLowerCase();
        // 仅记录小写键与元音模式键在 wordlist 中的首次出现
        if (!low.has(t)) {
            low.set(t, w);
        }
        t = f(t);
        if (!pat.has(t)) {
            pat.set(t, w);
        }
    }

    const ans: string[] = [];
    for (let q of queries) {
        // 按完全匹配 -> 小写匹配 -> 元音模式匹配顺序返回结果
        if (s.has(q)) {
            ans.push(q);
            continue;
        }
        q = q.toLowerCase();
        if (low.has(q)) {
            ans.push(low.get(q)!);
            continue;
        }
        q = f(q);
        if (pat.has(q)) {
            ans.push(pat.get(q)!);
            continue;
        }
        ans.push('');
    }
    return ans;
}
