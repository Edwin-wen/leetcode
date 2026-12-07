// clang-format off
// ============================================================================
// 642. 设计搜索自动补全系统 - 方法一：前缀树 + 排序/优先队列
//
// 【题目描述】
// 为搜索引擎设计一个搜索自动补全系统。用户会输入一条语句（最少包含一个字母，以特殊字符 '#' 结尾）。
//
// 给定一个字符串数组 sentences 和一个整数数组 times ，长度都为 n ，其中 sentences[i] 是之前输入的句子， times[i] 是该句子输入的相应次数。对于除 ‘#’ 以外的每个输入字符，返回前 3 个历史热门句子，这些句子的前缀与已经输入的句子的部分相同。
//
// 下面是详细规则：
//
// - 一条句子的热度定义为历史上用户输入这个句子的总次数。
//
// - 返回前 3 的句子需要按照热度从高到低排序（第一个是最热门的）。如果有多条热度相同的句子，请按照 ASCII 码的顺序输出（ASCII 码越小排名越前）。
//
// - 如果满足条件的句子个数少于 3 ，将它们全部输出。
//
// - 如果输入了特殊字符，意味着句子结束了，请返回一个空集合。
//
// 实现 AutocompleteSystem 类：
//
// - AutocompleteSystem(String[] sentences, int[] times): 使用数组sentences 和 times 对对象进行初始化。
//
// - List<String> input(char c) 表示用户输入了字符 c 。
//
// - 如果 c == '#' ，则返回空数组 [] ，并将输入的语句存储在系统中。
//
// - 返回前 3 个历史热门句子，这些句子的前缀与已经输入的句子的部分相同。如果少于 3 个匹配项，则全部返回。
//
// 示例 1：
//
// 输入
// ["AutocompleteSystem", "input", "input", "input", "input"]
// [[["i love you", "island", "iroman", "i love leetcode"], [5, 3, 2, 2]], ["i"], [" "], ["a"], ["#"]]
// 输出
// [null, ["i love you", "island", "i love leetcode"], ["i love you", "i love leetcode"], [], []]
//
// 解释
// AutocompleteSystem obj = new AutocompleteSystem(["i love you", "island", "iroman", "i love leetcode"], [5, 3, 2, 2]);
// obj.input("i"); // 返回 ["i love you", "island", "i love leetcode"]。有四个句子以"i"开头。其中，"ironman"和"i love leetcode"的热度相同。由于空格的 ASCII 码是 32，而 r 的 ASCII 码是 114，所以“i love leetcode”应排在“ironman”前面。同时我们只需要输出前三句热门句子，因此“ironman”会被忽略。
// obj.input(" "); // 返回 ["i love you", "i love leetcode"]。只有两个句子以“i ”为前缀。
// obj.input("a"); // 返回 []。没有以“i a”为前缀的句子。
// obj.input("#"); // 返回 []。用户完成输入，句子 "i a" 应该被保存为系统中的历史句子。接下来的输入将被视为新的搜索。
//
// 提示:
//
// - n == sentences.length
//
// - n == times.length
//
// - 1 <= n <= 100
//
// - 1 <= sentences[i].length <= 100
//
// - 1 <= times[i] <= 50
//
// - c 是小写英文字母， '#', 或空格 ' '
//
// - 每个被测试的句子将是一个以字符 '#' 结尾的字符 c 序列。
//
// - 每个被测试的句子的长度范围为 [1,200]
//
// - 每个输入句子中的单词用单个空格隔开。
//
// - input 最多被调用 5000 次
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