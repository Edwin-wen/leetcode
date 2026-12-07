// clang-format off
// ============================================================================
// 3253. 最小代价构造字符串（简单） - 方法一：字典树 + 记忆化搜索
// 【题目描述】
// 给你一个字符串 target、一个字符串数组 words 以及一个整数数组 costs，这两个数组长度相同。
//
// 设想一个空字符串 s。
//
// 你可以执行以下操作任意次数（包括 零 次）：
//
// - 选择一个在范围 [0, words.length - 1] 的索引 i。
//
// - 将 words[i] 追加到 s。
//
// - 该操作的成本是 costs[i]。
//
// 返回使 s 等于 target 的 最小 成本。如果不可能，返回 -1。
//
// 示例 1：
//
// 输入： target = "abcdef", words = ["abdef","abc","d","def","ef"], costs = [100,1,1,10,5]
//
// 输出： 7
//
// 解释：
//
// - 选择索引 1 并以成本 1 将 "abc" 追加到 s，得到 s = "abc"。
//
// - 选择索引 2 并以成本 1 将 "d" 追加到 s，得到 s = "abcd"。
//
// - 选择索引 4 并以成本 5 将 "ef" 追加到 s，得到 s = "abcdef"。
//
// 示例 2：
//
// 输入： target = "aaaa", words = ["z","zz","zzz"], costs = [1,10,100]
//
// 输出： -1
//
// 解释：
//
// 无法使 s 等于 target，因此返回 -1。
//
// 提示：
//
// - 1 <= target.length <= 2000
//
// - 1 <= words.length == costs.length <= 50
//
// - 1 <= words[i].length <= target.length
//
// - target 和 words[i] 仅由小写英文字母组成。
//
// - 1 <= costs[i] <= 10^5
//
// 【算法思路】
// 将所有 words 插入字典树，并在每个单词结尾节点维护最小代价 node.cost。
// 定义 dfs(i) 表示构造后缀 target[i:] 的最小代价：从字典树根出发沿 target[i..n-1] 向下走，每走到一个有效节点就尝试转移 node.cost + dfs(j + 1)，若某字符无对应子节点则立即终止当前匹配。使用记忆化数组 f 避免重复计算。
// 【图示推演】
// 以 target = 「abcdef」, words = [「abc」,「d」,「ef」], costs = [1,1,5] 为例：
// dfs(0): 沿字典树匹配 「abc」(j=2, cost=1) -> 1 + dfs(3)
// dfs(3): 匹配 「d」(j=3, cost=1) -> 1 + dfs(4)
// dfs(4): 匹配 「ef」(j=5, cost=5) -> 5 + dfs(6)=5 -> dfs(0) = 1+1+5 = 7。
// 【复杂度分析】
// 时间复杂度 O(n^2 + L)，空间复杂度 O(n + L)，其中 n 为 target 长度，L 为 words 总长度。
// ============================================================================
// clang-format on

const int inf = 1 << 29;

class Trie {
public:
    Trie* children[26]{};
    int cost = inf;

    void insert(string& word, int cost) {
        Trie* node = this;
        for (char c : word) {
            int idx = c - 'a';
            if (!node->children[idx]) {
                node->children[idx] = new Trie();
            }
            node = node->children[idx];
        }
        // 同一单词多次出现时只保留最小代价
        node->cost = min(node->cost, cost);
    }
};

class Solution {
public:
    int minimumCost(string target, vector<string>& words, vector<int>& costs) {
        Trie* trie = new Trie();
        for (int i = 0; i < words.size(); ++i) {
            trie->insert(words[i], costs[i]);
        }
        int n = target.length();
        int f[n];
        memset(f, 0, sizeof(f));
        auto dfs = [&](this auto&& dfs, int i) -> int {
            if (i >= n) {
                return 0;
            // 记忆化命中则直接返回已计算的后缀最小代价
            }
            if (f[i]) {
                return f[i];
            }
            f[i] = inf;
            Trie* node = trie;
            for (int j = i; j < n; ++j) {
                int idx = target[j] - 'a';
                if (!node->children[idx]) {
                    return f[i];
                }
                node = node->children[idx];
                // 沿字典树匹配前缀 target[i..j] 并递归求解剩余后缀
                f[i] = min(f[i], node->cost + dfs(j + 1));
            }
            return f[i];
        };
        int ans = dfs(0);
        return ans < inf ? ans : -1;
    }
};
