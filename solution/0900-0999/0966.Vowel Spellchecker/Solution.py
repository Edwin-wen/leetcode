# ============================================================================
# 966. 元音拼写检查器 - 方法一：三级哈希表预处理
# 【算法思路】
# 题目规定了三级匹配优先级：1）完全匹配（区分大小写）；2）忽略大小写匹配；3）忽略大小写且元音互换匹配；同优先级取 wordlist 中最先出现的单词。
# 预处理三张表：集合 s 存原词；哈希表 low 存「小写形式 -> 首个原词」；哈希表 pat 存「小写且元音替换为 * -> 首个原词」。对每个查询 q 按 s -> low -> pat 的顺序依次查找，均未命中则返回空字符串。
# 【图示推演】
# 例：wordlist = [「KiTe」, 「kite」]，queries = [「kite」, 「Kite」, 「keti」]
# 预处理：s={KiTe, kite}，low={kite: KiTe}，pat={k*t*: KiTe}
# 「kite」 命中 s -> 「kite」；「Kite」 命中 low -> 「KiTe」；「keti」 转 k*t* 命中 pat -> 「KiTe」。
# 【复杂度分析】
# 时间复杂度：O((n + m) * L)，n、m 为词表和查询数量，L 为单词平均长度。空间复杂度：O(n * L)。
# ============================================================================

class Solution:
    def spellchecker(self, wordlist: list[str], queries: list[str]) -> list[str]:
        def f(w):
            t = []
            for c in w:
                # 将元音字母替换为 * 构造元音模糊匹配键
                t.append("*" if c in "aeiou" else c)
            return "".join(t)

        s = set(wordlist)
        low, pat = {}, {}
        for w in wordlist:
            t = w.lower()
            # setdefault 保证仅记录首次出现的原词
            low.setdefault(t, w)
            pat.setdefault(f(t), w)

        ans = []
        for q in queries:
            # 按原词 -> 小写 -> 元音模式三级顺序匹配
            if q in s:
                ans.append(q)
                continue
            q = q.lower()
            if q in low:
                ans.append(low[q])
                continue
            q = f(q)
            if q in pat:
                ans.append(pat[q])
                continue
            ans.append("")
        return ans
