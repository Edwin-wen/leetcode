// clang-format off
// ============================================================================
// 1268. 搜索推荐系统 - 方法一：排序 + 前缀树
//
// 【题目描述】
// 给你一个产品数组 products 和一个字符串 searchWord ，products 数组中每个产品都是一个字符串。
//
// 请你设计一个推荐系统，在依次输入单词 searchWord 的每一个字母后，推荐 products 数组中前缀与 searchWord 相同的最多三个产品。如果前缀相同的可推荐产品超过三个，请按字典序返回最小的三个。
//
// 请你以二维列表的形式，返回在输入 searchWord 每个字母后相应的推荐产品的列表。
//
// 示例 1：
//
// 输入：products = ["mobile","mouse","moneypot","monitor","mousepad"], searchWord = "mouse"
// 输出：[
// ["mobile","moneypot","monitor"],
// ["mobile","moneypot","monitor"],
// ["mouse","mousepad"],
// ["mouse","mousepad"],
// ["mouse","mousepad"]
// ]
// 解释：按字典序排序后的产品列表是 ["mobile","moneypot","monitor","mouse","mousepad"]
// 输入 m 和 mo，由于所有产品的前缀都相同，所以系统返回字典序最小的三个产品 ["mobile","moneypot","monitor"]
// 输入 mou， mous 和 mouse 后系统都返回 ["mouse","mousepad"]
//
// 示例 2：
//
// 输入：products = ["havana"], searchWord = "havana"
// 输出：[["havana"],["havana"],["havana"],["havana"],["havana"],["havana"]]
//
// 示例 3：
//
// 输入：products = ["bags","baggage","banner","box","cloths"], searchWord = "bags"
// 输出：[["baggage","bags","banner"],["baggage","bags","banner"],["baggage","bags"],["bags"]]
//
// 示例 4：
//
// 输入：products = ["havana"], searchWord = "tatiana"
// 输出：[[],[],[],[],[],[],[]]
//
// 提示：
//
// - 1 <= products.length <= 1000
//
// - 1 <= Σ products[i].length <= 2 * 10^4
//
// - products[i] 中所有的字符都是小写英文字母。
//
// - 1 <= searchWord.length <= 1000
//
// - searchWord 中所有字符都是小写英文字母。
//
// 【算法思路】
// 先将 products 按字典序升序排序，再依次将每个产品名及其下标 i 插入前缀树（Trie）。
// 前缀树每个节点维护一个最多存 3 个下标的列表 v：由于产品已按字典序排序，插入过程中途经的每个前缀节点只需在 v.size() < 3 时追加当前下标 i，即可保证 v 中恰好保存该前缀下字典序最小的至多 3 个产品。
// 查询时沿 searchWord 逐字符在前缀树中向下走，收集每个前缀节点保存的下标列表并映射回商品名；若中途失配则后续前缀均为空列表。
//
// 【图示推演】
// 排序后: 0:mobile, 1:moneypot, 2:monitor, 3:mouse, 4:mousepad
// 插入 Trie: 节点 「m」->[0,1,2], 「mo」->[0,1,2], 「mou」->[3,4], 「mous」->[3,4], 「mouse」->[3,4]
// 沿 searchWord = 「mouse」 走树，依次映射各节点下标即得推荐列表
//
// 【复杂度分析】
// 时间复杂度：O(L log n + m)，其中 L 为 products 总字符数，n 为产品数，m 为 searchWord 长度。
// 空间复杂度：O(L)，用于存储前缀树节点。
// ============================================================================
// clang-format on

class Trie {
    Trie[] children = new Trie[26];
    List<Integer> v = new ArrayList<>();

    public void insert(String w, int i) {
        Trie node = this;
        for (int j = 0; j < w.length(); ++j) {
            int idx = w.charAt(j) - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Trie();
            }
            node = node.children[idx];
            // 每个前缀节点仅保留前 3 个插入的产品下标（字典序最小）
            if (node.v.size() < 3) {
                node.v.add(i);
            }
        }
    }

    public List<Integer>[] search(String w) {
        Trie node = this;
        int n = w.length();
        List<Integer>[] ans = new List[n];
        Arrays.setAll(ans, k -> new ArrayList<>());
        for (int i = 0; i < n; ++i) {
            int idx = w.charAt(i) - 'a';
            // 若当前字符无对应子节点，后续前缀均无推荐直接终止
            if (node.children[idx] == null) {
                break;
            }
            node = node.children[idx];
            ans[i] = node.v;
        }
        return ans;
    }
}

class Solution {
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        // 先对产品数组按字典序排序
        Arrays.sort(products);
        Trie trie = new Trie();
        for (int i = 0; i < products.length; ++i) {
            trie.insert(products[i], i);
        }
        List<List<String>> ans = new ArrayList<>();
        for (var v : trie.search(searchWord)) {
            List<String> t = new ArrayList<>();
            for (int i : v) {
                t.add(products[i]);
            }
            ans.add(t);
        }
        return ans;
    }
}