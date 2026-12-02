// clang-format off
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
// clang-format on

class Solution {
    public String[] spellchecker(String[] wordlist, String[] queries) {
        Set<String> s = new HashSet<>();
        Map<String, String> low = new HashMap<>();
        Map<String, String> pat = new HashMap<>();
        for (String w : wordlist) {
            s.add(w);
            String t = w.toLowerCase();
            // 使用 putIfAbsent 保证同键只保留 wordlist 中最先出现的单词
            low.putIfAbsent(t, w);
            pat.putIfAbsent(f(t), w);
        }
        int m = queries.length;
        String[] ans = new String[m];
        for (int i = 0; i < m; ++i) {
            String q = queries[i];
            // 按优先级依次检查原词集合、小写映射表与元音模式表
            if (s.contains(q)) {
                ans[i] = q;
                continue;
            }
            q = q.toLowerCase();
            if (low.containsKey(q)) {
                ans[i] = low.get(q);
                continue;
            }
            q = f(q);
            if (pat.containsKey(q)) {
                ans[i] = pat.get(q);
                continue;
            }
            ans[i] = "";
        }
        return ans;
    }

    private String f(String w) {
        char[] cs = w.toCharArray();
        for (int i = 0; i < cs.length; ++i) {
            char c = cs[i];
            // 将元音字符统一替换为通配符 *
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                cs[i] = '*';
            }
        }
        return String.valueOf(cs);
    }
}