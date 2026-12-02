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
public:
    vector<string> spellchecker(vector<string>& wordlist, vector<string>& queries) {
        unordered_set<string> s(wordlist.begin(), wordlist.end());
        unordered_map<string, string> low;
        unordered_map<string, string> pat;
        auto f = [](string& w) {
            string res;
            for (char& c : w) {
                // 辅助函数 f：将小写单词中的所有元音统一替换为通配符 *
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    res += '*';
                } else {
                    res += c;
                }
            }
            return res;
        };
        for (const auto& w : wordlist) {
            string t = w;
            transform(t.begin(), t.end(), t.begin(), ::tolower);
            // 仅记录每个小写形式与元音模式在词表中首次出现的原词
            if (!low.contains(t)) {
                low[t] = w;
            }
            t = f(t);
            if (!pat.contains(t)) {
                pat[t] = w;
            }
        }
        vector<string> ans;
        for (auto& q : queries) {
            // 按优先级依次查询：完全匹配 -> 忽略大小写 -> 忽略元音
            if (s.contains(q)) {
                ans.emplace_back(q);
                continue;
            }
            transform(q.begin(), q.end(), q.begin(), ::tolower);
            if (low.contains(q)) {
                ans.emplace_back(low[q]);
                continue;
            }
            q = f(q);
            if (pat.contains(q)) {
                ans.emplace_back(pat[q]);
                continue;
            }
            ans.emplace_back("");
        }
        return ans;
    }
};
