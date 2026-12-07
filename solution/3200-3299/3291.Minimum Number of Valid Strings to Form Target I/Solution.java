// clang-format off
// ============================================================================
// 3291. 形成目标字符串需要的最少字符串数 I - 方法一：字典树 + 记忆化搜索
// 【算法思路】
// 任意单词的前缀都是有效字符串，将 words 全部插入字典树（Trie）后，从根节点沿路径走过的每个非空节点都对应一个有效前缀。
// 定义 dfs(i) 表示拼出 target[i..] 所需的最少有效字符串数；从字典树根出发沿 target[i..j] 匹配，每成功进入一个节点即可切分一次并用 1 + dfs(j+1) 更新答案，配合记忆化避免重复计算。
// 【图示推演】
// words = [「abc」, 「aaaaa」, 「bcdef」], target = 「aabcdabc」
// Trie 根 -> a -> a -> a..., a -> b -> c, b -> c -> d -> e -> f
// i=0: 匹配 「a」(1+dfs(1)), 「aa」(1+dfs(2))
// i=2: 匹配 「b」「bc」「bcd」 -> 1+dfs(5); i=5: 匹配 「abc」 -> 1+dfs(8)=1
// 最优切分: 「aa」 + 「bcd」 + 「abc」 => 3 段
// 【复杂度分析】
// 时间复杂度：O(n^2 + L)，其中 n = len(target)，L 为 words 中所有字符串的总长度。
// 空间复杂度：O(n + L)，字典树占用 O(L) 空间，记忆化数组与递归栈占用 O(n) 空间。
// ============================================================================
// clang-format on

class Trie {
    Trie[] children = new Trie[26];

    // 将单词插入字典树，路径上的节点对应所有有效前缀
    void insert(String w) {
        Trie node = this;
        for (int i = 0; i < w.length(); ++i) {
            int j = w.charAt(i) - 'a';
            if (node.children[j] == null) {
                node.children[j] = new Trie();
            }
            node = node.children[j];
        }
    }
}

class Solution {
    private Integer[] f;
    private char[] s;
    private Trie trie;
    private final int inf = 1 << 30;

    public int minValidStrings(String[] words, String target) {
        // 构建字典树并录入 words
        trie = new Trie();
        for (String w : words) {
            trie.insert(w);
        }
        s = target.toCharArray();
        f = new Integer[s.length];
        int ans = dfs(0);
        return ans < inf ? ans : -1;
    }

    private int dfs(int i) {
        if (i >= s.length) {
            return 0;
        }
        if (f[i] != null) {
            return f[i];
        }
        Trie node = trie;
        f[i] = inf;
        // 节点不存在时无法继续匹配更长前缀，直接跳出循环
        for (int j = i; j < s.length; ++j) {
            int k = s[j] - 'a';
            if (node.children[k] == null) {
                break;
            }
            // 尝试在此处切分，用 1 + dfs(j+1) 更新 f[i]
            f[i] = Math.min(f[i], 1 + dfs(j + 1));
            node = node.children[k];
        }
        return f[i];
    }
}
