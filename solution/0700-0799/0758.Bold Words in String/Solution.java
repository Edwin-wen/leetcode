// clang-format off
// ============================================================================
// 758. 字符串中的加粗单词 - 方法一：前缀树 + 区间合并
// 【题目描述】
// 给定一个关键词集合 words 和一个字符串 s，将所有 s 中出现的关键词 words[i] 加粗。所有在标签 <b> 和 <b> 中的字母都会加粗。
//
// 加粗后返回 s 。返回的字符串需要使用尽可能少的标签，当然标签应形成有效的组合。
//
// 示例 1:
//
// 输入: words = ["ab","bc"], s = "aabcd"
// 输出: "a<b>abc</b>d"
// 解释: 注意返回 "a<b>a<b>b</b>c</b>d" 会使用更多的标签，因此是错误的。
//
// 示例 2:
//
// 输入: words = ["ab","cb"], s = "aabcd"
// 输出: "a<b>ab</b>cd"
//
// 提示:
//
// - 1 <= s.length <= 500
//
// - 0 <= words.length <= 50
//
// - 1 <= words[i].length <= 10
//
// - s 和 words[i] 由小写英文字母组成
//
// 注：此题与「616 - 给字符串添加加粗标签」相同 - https://leetcode.cn/problems/add-bold-tag-in-string/
//
// 【算法思路】
// 首先将关键词列表 words 中的所有单词插入前缀树（Trie）。随后枚举字符串 s 的每个起始下标 i，沿前缀树向后匹配，每当到达单词结尾节点 isEnd 时，记录一个待加粗的闭区间 [i, j]。
// 由于生成的区间天然按左端点 i 升序排列，一次线性扫描即可合并所有重叠或相邻（ed + 1 >= a）的区间。最后按合并后的不相交区间列表重建字符串，在每个区间前后包裹 「<b>」 和 「</b>」 标签。
// 【图示推演】
// 以 words = [「ab」, 「bc」], s = 「aabcd」 为例：
//   1. 前缀树匹配得到区间：[1, 2] (「ab」), [2, 3] (「bc」)
//   2. 区间合并：2 + 1 >= 2，合并为 [1, 3]
//   3. 重建字符串：「a」 + 「<b>」 + 「abc」 + 「</b>」 + 「d」 = 「a<b>abc</b>d」。
// 【复杂度分析】
// 时间复杂度：O(L + n * maxLen)，其中 L 为 words 总字符数，n 为 s 长度，maxLen 为最长关键词长度。
// 空间复杂度：O(L + n * maxLen)，用于存储前缀树节点与匹配出的区间列表。
// ============================================================================
// clang-format on

class Trie {
    Trie[] children = new Trie[128];
    boolean isEnd;

    public void insert(String word) {
        Trie node = this;
        for (char c : word.toCharArray()) {
            if (node.children[c] == null) {
                node.children[c] = new Trie();
            }
            node = node.children[c];
        }
        node.isEnd = true;
    }
}

class Solution {
    public String boldWords(String[] words, String s) {
        Trie trie = new Trie();
        // 将所有关键词插入前缀树
        for (String w : words) {
            trie.insert(w);
        }
        List<int[]> pairs = new ArrayList<>();
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            Trie node = trie;
            for (int j = i; j < n; ++j) {
                int idx = s.charAt(j);
                if (node.children[idx] == null) {
                    break;
                }
                node = node.children[idx];
                // 匹配到完整关键词，记录闭区间 [i, j]
                if (node.isEnd) {
                    pairs.add(new int[] {i, j});
                }
            }
        }
        if (pairs.isEmpty()) {
            return s;
        }
        List<int[]> t = new ArrayList<>();
        int st = pairs.get(0)[0], ed = pairs.get(0)[1];
        for (int j = 1; j < pairs.size(); ++j) {
            int a = pairs.get(j)[0], b = pairs.get(j)[1];
            // 合并重叠或相邻的加粗区间
            if (ed + 1 < a) {
                t.add(new int[] {st, ed});
                st = a;
                ed = b;
            } else {
                ed = Math.max(ed, b);
            }
        }
        t.add(new int[] {st, ed});
        int i = 0, j = 0;
        StringBuilder ans = new StringBuilder();
        while (i < n) {
            if (j == t.size()) {
                ans.append(s.substring(i));
                break;
            }
            st = t.get(j)[0];
            ed = t.get(j)[1];
            if (i < st) {
                ans.append(s.substring(i, st));
            }
            ++j;
            // 按最终区间在原串对应位置插入加粗标签
            ans.append("<b>");
            ans.append(s.substring(st, ed + 1));
            ans.append("</b>");
            i = ed + 1;
        }
        return ans.toString();
    }
}