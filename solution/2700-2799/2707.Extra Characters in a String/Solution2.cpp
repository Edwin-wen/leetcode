// clang-format off
// ============================================================================
// 2707. 字符串中的额外字符 - 方法二：字典树 + 动态规划
//
// 【题目描述】
// 给你一个下标从 0 开始的字符串 s 和一个单词字典 dictionary 。你需要将 s 分割成若干个 互不重叠 的子字符串，每个子字符串都在 dictionary 中出现过。s 中可能会有一些 额外的字符 不在任何子字符串中。
//
// 请你采取最优策略分割 s ，使剩下的字符 最少 。
//
// 示例 1：
//
// 输入：s = "leetscode", dictionary = ["leet","code","leetcode"]
// 输出：1
// 解释：将 s 分成两个子字符串：下标从 0 到 3 的 "leet" 和下标从 5 到 8 的 "code" 。只有 1 个字符没有使用（下标为 4），所以我们返回 1 。
//
// 示例 2：
//
// 输入：s = "sayhelloworld", dictionary = ["hello","world"]
// 输出：3
// 解释：将 s 分成两个子字符串：下标从 3 到 7 的 "hello" 和下标从 8 到 12 的 "world" 。下标为 0 ，1 和 2 的字符没有使用，所以我们返回 3 。
//
// 提示：
//
// - 1 <= s.length <= 50
//
// - 1 <= dictionary.length <= 50
//
// - 1 <= dictionary[i].length <= 50
//
// - dictionary[i] 和 s 只包含小写英文字母。
//
// - dictionary 中的单词互不相同。
//
// 【算法思路】
// 将字典中所有单词逆序插入字典树（Trie），从而避免方法一中重复构造子串的开销。
// 计算 f[i] 时，先置 f[i] = f[i - 1] + 1，再让指针 j 从 i - 1 向左扫描并沿字典树向下走；一旦失配立即提前结束，若遇到单词结尾节点则用 f[j] 更新 f[i]。
//
// 【图示推演】
// 逆序 Trie 存入 「teel」(leet) 与 「edoc」(code)：
//   i=4 (s[0..4)=「leet」): j=3(t)->2(e)->1(e)->0(l, isEnd=true)
//     命中单词，更新 f[4] = min(f[4], f[0]) = 0
//   i=5 (s[4]=「s」): 根节点无「s」子节点，直接 break，f[5] = 1
//
// 【复杂度分析】
// 时间复杂度：O(n^2 + L)，消除了子串切片拷贝。
// 空间复杂度：O(n + L * 26)，字典树节点与 DP 数组空间。
// ============================================================================
// clang-format on

class Node {
public:
    Node* children[26];
    bool isEnd = false;
    Node() {
        fill(children, children + 26, nullptr);
    }
};

class Solution {
public:
    int minExtraChar(string s, vector<string>& dictionary) {
        Node* root = new Node();
        for (const string& w : dictionary) {
            Node* node = root;
            // 将字典中的单词逆序插入字典树
            for (int k = w.length() - 1; k >= 0; --k) {
                int i = w[k] - 'a';
                if (node->children[i] == nullptr) {
                    node->children[i] = new Node();
                }
                node = node->children[i];
            }
            node->isEnd = true;
        }

        int n = s.size();
        int f[n + 1];
        f[0] = 0;
        for (int i = 1; i <= n; ++i) {
            f[i] = f[i - 1] + 1;
            Node* node = root;
            for (int j = i - 1; ~j; --j) {
                // 从 i-1 向左沿字典树匹配后缀
                node = node->children[s[j] - 'a'];
                if (node == nullptr) {
                    break;
                }
                // 匹配到完整单词时尝试更新 f[i]
                if (node->isEnd && f[j] < f[i]) {
                    f[i] = f[j];
                }
            }
        }
        return f[n];
    }
};