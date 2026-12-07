// clang-format off
// ============================================================================
// 966. 元音拼写检查器 - 方法一：三级哈希表预处理
// 【题目描述】
// 在给定单词列表 wordlist 的情况下，我们希望实现一个拼写检查器，将查询单词转换为正确的单词。
//
// 对于给定的查询单词 query，拼写检查器将会处理两类拼写错误：
//
// - 大小写：如果查询匹配单词列表中的某个单词（不区分大小写），则返回的正确单词与单词列表中的大小写相同。
//
// - 例如：wordlist = ["yellow"], query = "YellOw": correct = "yellow"
//
// - 例如：wordlist = ["Yellow"], query = "yellow": correct = "Yellow"
//
// - 例如：wordlist = ["yellow"], query = "yellow": correct = "yellow"
//
// - 元音错误：如果在将查询单词中的元音 ('a', 'e', 'i', 'o', 'u') 分别替换为任何元音后，能与单词列表中的单词匹配（不区分大小写），则返回的正确单词与单词列表中的匹配项大小写相同。
//
// - 例如：wordlist = ["YellOw"], query = "yollow": correct = "YellOw"
//
// - 例如：wordlist = ["YellOw"], query = "yeellow": correct = "" （无匹配项）
//
// - 例如：wordlist = ["YellOw"], query = "yllw": correct = "" （无匹配项）
//
// 此外，拼写检查器还按照以下优先级规则操作：
//
// - 当查询完全匹配单词列表中的某个单词（区分大小写）时，应返回相同的单词。
//
// - 当查询匹配到大小写问题的单词时，您应该返回单词列表中的第一个这样的匹配项。
//
// - 当查询匹配到元音错误的单词时，您应该返回单词列表中的第一个这样的匹配项。
//
// - 如果该查询在单词列表中没有匹配项，则应返回空字符串。
//
// 给出一些查询 queries，返回一个单词列表 answer，其中 answer[i] 是由查询 query = queries[i] 得到的正确单词。
//
// 示例 1：
//
// 输入：wordlist = ["KiTe","kite","hare","Hare"], queries = ["kite","Kite","KiTe","Hare","HARE","Hear","hear","keti","keet","keto"]
// 输出：["kite","KiTe","KiTe","Hare","hare","","","KiTe","","KiTe"]
//
// 示例 2:
//
// 输入：wordlist = ["yellow"], queries = ["YellOw"]
// 输出：["yellow"]
//
// 提示：
//
// - 1 <= wordlist.length, queries.length <= 5000
//
// - 1 <= wordlist[i].length, queries[i].length <= 7
//
// - wordlist[i] 和 queries[i] 只包含英文字母
//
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
