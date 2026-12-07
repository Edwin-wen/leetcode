// clang-format off
// ============================================================================
// 3042. 统计前后缀下标对 I - 方法二：字典树
//
// 【题目描述】
// 给你一个下标从 0 开始的字符串数组 words 。
//
// 定义一个 布尔 函数 isPrefixAndSuffix ，它接受两个字符串参数 str1 和 str2 ：
//
// - 当 str1 同时是 str2 的前缀（prefix）和后缀（suffix）时，isPrefixAndSuffix(str1, str2) 返回 true，否则返回 false。
//
// 例如，isPrefixAndSuffix("aba", "ababa") 返回 true，因为 "aba" 既是 "ababa" 的前缀，也是 "ababa" 的后缀，但是 isPrefixAndSuffix("abc", "abcd") 返回 false。
//
// 以整数形式，返回满足 i < j 且 isPrefixAndSuffix(words[i], words[j]) 为 true 的下标对 (i, j) 的 数量 。
//
// 示例 1：
//
// 输入：words = ["a","aba","ababa","aa"]
// 输出：4
// 解释：在本示例中，计数的下标对包括：
// i = 0 且 j = 1 ，因为 isPrefixAndSuffix("a", "aba") 为 true 。
// i = 0 且 j = 2 ，因为 isPrefixAndSuffix("a", "ababa") 为 true 。
// i = 0 且 j = 3 ，因为 isPrefixAndSuffix("a", "aa") 为 true 。
// i = 1 且 j = 2 ，因为 isPrefixAndSuffix("aba", "ababa") 为 true 。
// 因此，答案是 4 。
//
// 示例 2：
//
// 输入：words = ["pa","papa","ma","mama"]
// 输出：2
// 解释：在本示例中，计数的下标对包括：
// i = 0 且 j = 1 ，因为 isPrefixAndSuffix("pa", "papa") 为 true 。
// i = 2 且 j = 3 ，因为 isPrefixAndSuffix("ma", "mama") 为 true 。
// 因此，答案是 2 。
//
// 示例 3：
//
// 输入：words = ["abab","ab"]
// 输出：0
// 解释：在本示例中，唯一有效的下标对是 i = 0 且 j = 1 ，但是 isPrefixAndSuffix("abab", "ab") 为 false 。
// 因此，答案是 0 。
//
// 提示：
//
// - 1 <= words.length <= 50
//
// - 1 <= words[i].length <= 10
//
// - words[i] 仅由小写英文字母组成。
//
// 【算法思路】
// 字符串 s 同时是 t 的前缀和后缀，等价于对每个位置 i (0 <= i < |s|)，
// 字符对 (s[i], s[|s|-1-i]) 与 (t[i], t[|t|-1-i]) 完全一致。
// 因此可将每个字符串视作前后字符对组成的序列，依次插入字典树中：
// 沿路径移动时，累加经过结点的计数 cnt（即之前已插入的、同时为当前串前后缀的串数），
// 到达末尾后将当前结点的 cnt 加一。
//
// 【图示推演】
// 以 words = [「a」, 「aba」, 「ababa」] 为例：
//   插入 「a」    : 路径 ('a','a') -> 累加 0, 节点 cnt=1
//   插入 「aba」  : 路径 ('a','a')[+1] -> ('b','b') -> ('a','a'), 末尾 cnt=1
//   插入 「ababa」: 路径 ('a','a')[+1] -> ('b','b') -> ('a','a')[+1] -> ..., 末尾 cnt=1
// 累计答案 1 + 2 = 3。
//
// 【复杂度分析】
// 时间复杂度：O(L)，其中 L 为所有字符串的总长度。
// 空间复杂度：O(L)，字典树最多包含 O(L) 个结点。
// ============================================================================
// clang-format on

class Node {
public:
    unordered_map<int, Node*> children;
    int cnt;

    Node()
        : cnt(0) {}
};

class Solution {
public:
    int countPrefixSuffixPairs(vector<string>& words) {
        int ans = 0;
        Node* trie = new Node();
        for (const string& s : words) {
            Node* node = trie;
            int m = s.length();
            for (int i = 0; i < m; ++i) {
                // 将前后对称字符对 (s[i], s[m-1-i]) 编码为字典树边权
                int p = s[i] * 32 + s[m - i - 1];
                if (node->children.find(p) == node->children.end()) {
                    node->children[p] = new Node();
                }
                node = node->children[p];
                // 累加路径上已有结点的计数，对应满足 i < j 的前后缀对
                ans += node->cnt;
            }
            // 当前字符串插入完毕，末尾结点计数加一
            ++node->cnt;
        }
        return ans;
    }
};