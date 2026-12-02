// clang-format off
// ============================================================================
// 139. 单词拆分 - 方法一：哈希表 + 动态规划
//
// 【算法思路】
// 将 wordDict 放入哈希集合 words 中便于快速查询子串是否合法。
// 定义状态 f[i] 表示前缀 s[0..i-1]（长度为 i 的前缀）能否由词典中的单词拼接而成，边界 f[0] = true（空串合法）。
// 按长度 i 从 1 到 n 递推：若存在分割点 j (0 <= j < i) 使得 f[j] 为真且子串 s[j..i-1] 在 words 中，则 f[i] = true，最终返回 f[n]。
//
// 【图示推演】
// 示例：s = 「leetcode」, wordDict = [「leet」, 「code」]
// f[0] = True
// i=4: j=0 时 f[0]=True 且 s[0:4]=「leet」在字典中 -> f[4] = True
// i=8: j=4 时 f[4]=True 且 s[4:8]=「code」在字典中 -> f[8] = True -> 返回 True
//
// 【复杂度分析】
// - 时间复杂度：O(n^3)，外两层循环枚举 (i, j) 共 O(n^2) 次，每次切片及哈希计算耗时 O(n)，n 为字符串长度。
// - 空间复杂度：O(n + M)，DP 数组 f 占 O(n)，词典集合占 O(M)。
// ============================================================================
// clang-format on

class Solution {
public:
    bool wordBreak(string s, vector<string>& wordDict) {
        // 将字典单词放入哈希集合，方便查询子串是否成词
        unordered_set<string> words(wordDict.begin(), wordDict.end());
        int n = s.size();
        bool f[n + 1];
        memset(f, false, sizeof(f));
        // f[i] 表示前 i 个字符能否拆分，空前缀 f[0] 设为 true
        f[0] = true;
        for (int i = 1; i <= n; ++i) {
            for (int j = 0; j < i; ++j) {
                // 若前 j 个字符可拆分且 s[j..i) 是字典词，则前 i 个字符也可拆分
                if (f[j] && words.count(s.substr(j, i - j))) {
                    f[i] = true;
                    break;
                }
            }
        }
        return f[n];
    }
};