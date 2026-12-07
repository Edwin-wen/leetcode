// ============================================================================
// 139. 单词拆分 - 方法二：前缀树 + 动态规划
//
// 【题目描述】
// 给你一个字符串 s 和一个字符串列表 wordDict 作为字典。如果可以利用字典中出现的一个或多个单词拼接出 s 则返回 true。
//
// 注意：不要求字典中出现的单词全部都使用，并且字典中的单词可以重复使用。
//
// 示例 1：
//
// 输入: s = "leetcode", wordDict = ["leet", "code"]
// 输出: true
// 解释: 返回 true 因为 "leetcode" 可以由 "leet" 和 "code" 拼接成。
//
// 示例 2：
//
// 输入: s = "applepenapple", wordDict = ["apple", "pen"]
// 输出: true
// 解释: 返回 true 因为 "applepenapple" 可以由 "apple" "pen" "apple" 拼接成。
// 注意，你可以重复使用字典中的单词。
//
// 示例 3：
//
// 输入: s = "catsandog", wordDict = ["cats", "dog", "sand", "and", "cat"]
// 输出: false
//
// 提示：
//
// - 1 <= s.length <= 300
//
// - 1 <= wordDict.length <= 1000
//
// - 1 <= wordDict[i].length <= 20
//
// - s 和 wordDict[i] 仅由小写英文字母组成
//
// - wordDict 中的所有字符串 互不相同
//
// 【算法思路】
// 方法一每次切分都需切片并重新哈希子串。将 wordDict 预先插入前缀树（Trie），可在扫描起点固定时顺着 Trie 节点一步步向后匹配，一旦失配立即剪枝 break，省去子串切片开销。
// 定义状态 f[i] 表示后缀 s[i..n-1] 能否被成功拆分成词典单词，初始边界 f[n] = true（空后缀合法）。
// 从后往前枚举起点 i (n-1 到 0)，从树根出发顺次匹配字符 s[j] (j >= i)：若某步子节点为空则无法再成词直接中断；若当前节点为单词结尾 isEnd 且 f[j+1] 为真，则标记 f[i] = true，最终答案即 f[0]。
//
// 【图示推演】
// 示例：s = 「leetcode」, Trie 含 「leet」, 「code」
// f[8] = True
// i=4: j=4..7 沿 Trie 匹配到「code」(isEnd=True) 且 f[8]=True -> f[4] = True
// i=0: j=0..3 沿 Trie 匹配到「leet」(isEnd=True) 且 f[4]=True -> f[0] = True -> 返回 True
//
// 【复杂度分析】
// - 时间复杂度：O(n^2 + L)，L 为字典总字符数（建树）；DP 对每个起点最多顺 Trie 匹配到末尾 O(n^2)。
// - 空间复杂度：O(n + L)，DP 数组占 O(n)，前缀树占 O(L * 26)。
// ============================================================================

public class Solution {
    public bool WordBreak(string s, IList<string> wordDict) {
        Trie trie = new Trie();
        foreach (string w in wordDict) {
            trie.Insert(w);
        }
        int n = s.Length;
        bool[] f = new bool[n + 1];
        // 倒序 DP：f[i] 表示从 i 开始的后缀能否拆分，边界 f[n] = true
        f[n] = true;
        for (int i = n - 1; i >= 0; --i) {
            Trie node = trie;
            for (int j = i; j < n; ++j) {
                int k = s[j] - 'a';
                // Trie 上无对应字符分支时直接中断，无需继续向右试探
                if (node.Children[k] == null) {
                    break;
                }
                node = node.Children[k];
                // 匹配到一个词尾且后半段 f[j+1] 合法，则标记 f[i] 为 true
                if (node.IsEnd && f[j + 1]) {
                    f[i] = true;
                    break;
                }
            }
        }
        return f[0];
    }
}

class Trie {
    public Trie[] Children { get; set; }
    public bool IsEnd { get; set; }

    public Trie() {
        Children = new Trie[26];
        IsEnd = false;
    }

    public void Insert(string word) {
        Trie node = this;
        foreach (char c in word) {
            int i = c - 'a';
            if (node.Children[i] == null) {
                node.Children[i] = new Trie();
            }
            node = node.Children[i];
        }
        node.IsEnd = true;
    }
}
