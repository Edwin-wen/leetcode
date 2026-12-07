// clang-format off
// ============================================================================
// 318. 最大单词长度乘积 - 方法一：位掩码表示字母集合
//
// 【题目描述】
// 给你一个字符串数组 words ，找出并返回 length(words[i]) * length(words[j]) 的最大值，并且这两个单词不含有公共字母。如果不存在这样的两个单词，返回 0 。
//
// 示例 1：
//
// 输入：words = ["abcw","baz","foo","bar","xtfn","abcdef"]
// 输出：16
// 解释：这两个单词为 "abcw", "xtfn"。
//
// 示例 2：
//
// 输入：words = ["a","ab","abc","d","cd","bcd","abcd"]
// 输出：4
// 解释：这两个单词为 "ab", "cd"。
//
// 示例 3：
//
// 输入：words = ["a","aa","aaa","aaaa"]
// 输出：0
// 解释：不存在这样的两个单词。
//
// 提示：
//
// - 2 <= words.length <= 1000
//
// - 1 <= words[i].length <= 1000
//
// - words[i] 仅包含小写字母
//
// 【算法思路】
// 单词仅由 26 个小写英文字母组成，无需关心字母出现次数与顺序，只需判断两个单词是否含有公共字母。
// 为每个单词 words[i] 构造一个 26 位的整型位掩码 mask[i]：若单词包含字符 c，则将 mask[i] 的第 (c - 'a') 位置 1。
// 两个单词没有公共字母，等价于它们对应的位掩码按位与为 0（(mask[i] & mask[j]) == 0）。在枚举前面所有的 j < i 时，借助 O(1) 的位与操作即可判定并更新最大长度乘积。
//
// 【图示推演】
// 示例：words = [「abcw」, 「baz」, 「xtfn」]
// mask[0] (「abcw」): 包含 a,b,c,w -> 位 0,1,2,22 为 1
// mask[1] (「baz」):  包含 a,b,z   -> mask[0] & mask[1] != 0 (含公共 a,b)
// mask[2] (「xtfn」): 包含 f,n,t,x -> mask[0] & mask[2] == 0 -> 乘积 = 4 * 4 = 16
//
// 【复杂度分析】
// - 时间复杂度：O(L + n^2)，L 为所有单词总长度（用于生成位掩码），n 为单词个数（两两比对掩码）。
// - 空间复杂度：O(n)，掩码数组 mask 占用长度为 n 的空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxProduct(vector<string>& words) {
        int n = words.size();
        // mask[i] 记录第 i 个单词含有的小写字母集合位掩码
        int mask[n];
        memset(mask, 0, sizeof(mask));
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            for (char& c : words[i]) {
                // 用 26 位二进制掩码标记当前单词出现过哪些小写字母
                mask[i] |= 1 << (c - 'a');
            }
            for (int j = 0; j < i; ++j) {
                // 按位与为 0 说明两词无公共字母，更新最大长度乘积
                if ((mask[i] & mask[j]) == 0) {
                    ans = max(ans, (int) (words[i].size() * words[j].size()));
                }
            }
        }
        return ans;
    }
};