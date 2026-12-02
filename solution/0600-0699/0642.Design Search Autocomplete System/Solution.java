// clang-format off
// ============================================================================
// 642. 设计搜索自动补全系统 - 方法一：前缀树 + 排序/优先队列
//
// 【算法思路】
// 建立 27 叉前缀树（a..z 占 0..25，空格 ' ' 占 26），在每个完整句子的末尾节点保存句子原文 w 与累计热度 v。
// 输入字符 c 时：若 c == '#'，将当前缓冲串插入前缀树使热度加 1 并清空缓冲返回空列表；否则追加 c 到当前前缀串，在前缀树中定位前缀节点后遍历其子树收集所有合法历史句子，按热度降序、ASCII 字典序升序取前 3 条。
//
// 【图示推演】
// 初始化: 「i love you」(5), 「island」(3), 「ironman」(2), 「i love leetcode」(2)
//   input('i'): 前缀 「i」 匹配全部 4 句 -> 取热度前3:
//     [「i love you」(5), 「island」(3), 「i love leetcode」(2)] (与 ironman 同热度2, ASCII 更小)
//   input(' '): 前缀 「i 」 仅匹配 [「i love you」, 「i love leetcode」]
//   input('#'): 写入当前输入句子并重置输入缓冲
//
// 【复杂度分析】
// 时间复杂度：初始化 O(sum |w|)，单次 input 最坏 O(N + K log K)（Java 使用容量为 3 的堆为 O(N + K log 3)），空间复杂度 O(sum |w|)，其中 N 为树节点数，K 为匹配子树中的句子数。
//
// 【语言实现说明】
// Java 版本在 DFS 收集匹配句子时维护一个容量上限为 3 的小根堆（堆顶为热度最低、字典序最大的候选），避免收集全部句子后再做整体排序，最后逆序插入列表即可得到前三名。
// ============================================================================
// clang-format on

class Trie {
    Trie[] children = new Trie[27];
    int v;
    String w = "";

    void insert(String w, int t) {
        Trie node = this;
        for (char c : w.toCharArray()) {
            // 将空格映射为下标 26，小写字母映射为 0..25
            int idx = c == ' ' ? 26 : c - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Trie();
            }
            node = node.children[idx];
        }
        node.v += t;
        node.w = w;
    }

    Trie search(String pref) {
        Trie node = this;
        for (char c : pref.toCharArray()) {
            int idx = c == ' ' ? 26 : c - 'a';
            if (node.children[idx] == null) {
                return null;
            }
            node = node.children[idx];
        }
        return node;
    }
}

class AutocompleteSystem {
    private Trie trie = new Trie();
    private StringBuilder t = new StringBuilder();

    public AutocompleteSystem(String[] sentences, int[] times) {
        int i = 0;
        for (String s : sentences) {
            trie.insert(s, times[i++]);
        }
    }

    public List<String> input(char c) {
        List<String> res = new ArrayList<>();
        // 遇到结束符 '#' 时将当前输入串写入字典树（热度 +1）并重置缓冲区
        if (c == '#') {
            trie.insert(t.toString(), 1);
            t = new StringBuilder();
            return res;
        }
        t.append(c);
        Trie node = trie.search(t.toString());
        if (node == null) {
            return res;
        }
        // 小根堆按热度升序、同热度按字典序降序排列，堆顶始终是最先被淘汰者
        PriorityQueue<Trie> q
            = new PriorityQueue<>((a, b) -> a.v == b.v ? b.w.compareTo(a.w) : a.v - b.v);
        dfs(node, q);
        while (!q.isEmpty()) {
            res.add(0, q.poll().w);
        }
        return res;
    }

    private void dfs(Trie node, PriorityQueue q) {
        if (node == null) {
            return;
        }
        // DFS 过程中仅保留前三优候选，超过 3 个立即弹出堆顶
        if (node.v > 0) {
            q.offer(node);
            if (q.size() > 3) {
                q.poll();
            }
        }
        for (Trie nxt : node.children) {
            dfs(nxt, q);
        }
    }
}

/**
 * Your AutocompleteSystem object will be instantiated and called as such:
 * AutocompleteSystem obj = new AutocompleteSystem(sentences, times);
 * List<String> param_1 = obj.input(c);
 */