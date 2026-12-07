// clang-format off
// ============================================================================
// 3253. 最小代价构造字符串（简单） - 方法二：字典树 + 动态规划
// 【算法思路】
// 先将所有 words 及其最小代价插入字典树。设 f[i] 表示构造后缀 target[i:] 的最小代价，边界 f[n] = 0，其余初始化为无穷大。
// 从 i = n - 1 倒序枚举到 0，从字典树根节点出发沿 target[i..n-1] 向下匹配；每步走到节点 node 时，用 node.cost + f[j + 1] 更新 f[i]，若子节点为空则提前结束内层循环。
// 【图示推演】
// 以 target = 「abcdef」, words = [「abc」,「d」,「ef」], costs = [1,1,5] 为例：
// 初始 f[6] = 0；倒序计算：
// i=4: 匹配 「ef」(j=5) -> f[4] = 5 + f[6] = 5
// i=3: 匹配 「d」(j=3) -> f[3] = 1 + f[4] = 6
// i=0: 匹配 「abc」(j=2) -> f[0] = 1 + f[3] = 7。
// 【复杂度分析】
// 时间复杂度 O(n^2 + L)，空间复杂度 O(n + L)，其中 n 为 target 长度，L 为 words 总长度。
// ============================================================================
// clang-format on

class Trie {
    public final int inf = 1 << 29;
    public Trie[] children = new Trie[26];
    public int cost = inf;

    public void insert(String word, int cost) {
        Trie node = this;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Trie();
            }
            node = node.children[idx];
        }
        // 保存相同单词对应的最小代价
        node.cost = Math.min(node.cost, cost);
    }
}

class Solution {
    public int minimumCost(String target, String[] words, int[] costs) {
        Trie trie = new Trie();
        for (int i = 0; i < words.length; ++i) {
            trie.insert(words[i], costs[i]);
        }
        int n = target.length();
        int inf = trie.inf;
        int[] f = new int[n + 1];
        Arrays.fill(f, inf);
        // 边界条件：空后缀代价为 0
        f[n] = 0;
        for (int i = n - 1; i >= 0; --i) {
            Trie node = trie;
            for (int j = i; j < n; ++j) {
                int idx = target.charAt(j) - 'a';
                if (node.children[idx] == null) {
                    break;
                }
                node = node.children[idx];
                // 倒序 DP 结合字典树匹配更新 f[i]
                f[i] = Math.min(f[i], node.cost + f[j + 1]);
            }
        }
        return f[0] < inf ? f[0] : -1;
    }
}
