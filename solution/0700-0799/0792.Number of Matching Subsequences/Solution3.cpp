// clang-format off
// ============================================================================
// 792. 匹配子序列的单词数 - 方法三：预处理下标 + 二分查找
// 【算法思路】
// 先遍历主串 s，将每个字母出现的所有下标按递增顺序存入长度为 26 的列表数组 d 中。
// 对于每个单词 w，维护当前在 s 中匹配到的位置 i（初始为 -1）；依次遍历 w 的每个字符 c，在有序列表 d[c] 中二分查找第一个严格大于 i 的下标。
// 若不存在则说明 w 不是子序列；若全部字符都能找到合法下标，则答案加 1。
// 【图示推演】
// 以 s = 「abcde」 为例，d['a']=[0], d['b']=[1], d['c']=[2], d['d']=[3], d['e']=[4]：
//   检查 「ace」: i=-1 -> 'a' 找 > -1 得 0 -> 'c' 找 > 0 得 2 -> 'e' 找 > 2 得 4 -> 匹配成功
//   检查 「bb」:  i=-1 -> 'b' 找 > -1 得 1 -> 'b' 找 > 1 无结果 -> 匹配失败。
// 【复杂度分析】
// 时间复杂度：O(n + sum(|w_i|) * log n)，预处理 O(n)，每个字符二分查找耗时 O(log n)。
// 空间复杂度：O(n)，用于存储主串 s 中所有字符的下标列表。
// ============================================================================
// clang-format on

class Solution {
public:
    int numMatchingSubseq(string s, vector<string>& words) {
        vector<vector<int>> d(26);
        // 预处理主串 s，记录每个字母递增的出现下标列表
        for (int i = 0; i < s.size(); ++i) d[s[i] - 'a'].emplace_back(i);
        int ans = 0;
        auto check = [&](string& w) {
            int i = -1;
            for (char& c : w) {
                auto& t = d[c - 'a'];
                // 在 d[c] 中二分查找第一个严格大于 i 的下标
                int j = upper_bound(t.begin(), t.end(), i) - t.begin();
                if (j == t.size()) return false;
                // 更新当前在 s 中匹配到的位置 i
                i = t[j];
            }
            return true;
        };
        for (auto& w : words) ans += check(w);
        return ans;
    }
};