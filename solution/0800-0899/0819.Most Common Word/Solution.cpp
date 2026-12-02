// clang-format off
// ============================================================================
// 819. 最常见的单词 - 方法一：正则匹配/双指针 + 哈希表
// 【算法思路】
// 先将禁用词数组 banned 存入哈希集合，以便在 O(1) 时间内过滤禁用词。
// 提取段落 paragraph 中所有连续英文字母组成的单词并统一转为小写（使用双指针扫描、正则表达式 [a-z]+ 或按非字母字符切分）。
// 用哈希表统计所有非禁用词的出现频次，同时记录或最后选出出现次数最多的单词返回。
// 【图示推演】
// 输入：paragraph = 「Bob hit a ball, the hit BALL flew far after it was hit.」, banned = [「hit」]
//   转小写并切分单词 -> [bob, hit, a, ball, the, hit, ball, flew, far, after, it, was, hit]
//   跳过禁用词「hit」后统计频次: ball: 2, 其余均: 1
//   返回频次最高的单词「ball」
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为段落长度，m 为禁用词总长度。
// 空间复杂度：O(n + m)，用于存储禁用词集合及单词频次哈希表。
//
// 【语言实现说明】
// C++ 版本采用双指针原地扫描字母段并逐字符转为小写，无需整体拷贝字符串。
// ============================================================================
// clang-format on

class Solution {
public:
    string mostCommonWord(string paragraph, vector<string>& banned) {
        // 将禁用词存入哈希集合
        unordered_set<string> s(banned.begin(), banned.end());
        unordered_map<string, int> counter;
        string ans;
        for (int i = 0, mx = 0, n = paragraph.size(); i < n;) {
            if (!isalpha(paragraph[i]) && (++i > 0)) continue;
            int j = i;
            string word;
            // 双指针扫描连续字母并将其转为小写拼出当前单词
            while (j < n && isalpha(paragraph[j])) {
                word.push_back(tolower(paragraph[j]));
                ++j;
            }
            i = j + 1;
            if (s.count(word)) continue;
            ++counter[word];
            // 过滤禁用词后实时更新出现频次最高的答案
            if (counter[word] > mx) {
                ans = word;
                mx = counter[word];
            }
        }
        return ans;
    }
};