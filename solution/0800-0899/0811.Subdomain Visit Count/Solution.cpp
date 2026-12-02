// clang-format off
// ============================================================================
// 811. 子域名访问计数 - 方法一：哈希表
// 【算法思路】
// 每条计数配对域名由访问次数和完整域名两部分组成，用空格分隔，域名各级之间用点号「.」分隔。
// 先解析出访问次数 v，再从空格位置向后扫描；每当遇到空格或点号「.」时，其右侧后缀即为一个合法子域名，将其访问次数在哈希表中累加 v。
// 最后遍历哈希表，将每个子域名及其总访问次数拼接为「次数 域名」格式返回。
// 【图示推演】
// 输入：「9001 discuss.leetcode.com」
//   解析次数 v = 9001
//   遇到空格 -> 后缀「discuss.leetcode.com」 += 9001
//   遇到第一个「.」 -> 后缀「leetcode.com」 += 9001
//   遇到第二个「.」 -> 后缀「com」 += 9001
// 【复杂度分析】
// 时间复杂度：O(L)，其中 L 为 cpdomains 中所有字符串的长度之和。
// 空间复杂度：O(L)，哈希表用于存储所有出现的子域名及其访问次数。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> subdomainVisits(vector<string>& cpdomains) {
        // 哈希表 cnt 统计每个子域名的累计访问次数
        unordered_map<string, int> cnt;
        for (auto& s : cpdomains) {
            int i = s.find(' ');
            // 解析空格前的访问次数 v
            int v = stoi(s.substr(0, i));
            for (; i < s.size(); ++i) {
                // 遇到空格或点号时，截取其后的后缀子域名并累加计数
                if (s[i] == ' ' || s[i] == '.') {
                    cnt[s.substr(i + 1)] += v;
                }
            }
        }
        vector<string> ans;
        for (auto& [s, v] : cnt) {
            // 按「次数 子域名」格式组装最终结果
            ans.push_back(to_string(v) + " " + s);
        }
        return ans;
    }
};