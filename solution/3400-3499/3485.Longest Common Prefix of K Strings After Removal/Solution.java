// clang-format off
// ============================================================================
// 3485. 删除元素后 K 个字符串的最长公共前缀 - 方法一：字典树（Trie） + 线段树
// 【题目描述】
// 给你一个字符串数组 words 和一个整数 k。
//
// 对于范围 [0, words.length - 1] 中的每个下标 i，在移除第 i 个元素后的剩余数组中，找到任意 k 个字符串（k 个下标 互不相同）的 最长公共前缀 的 长度。
//
// 返回一个数组 answer，其中 answer[i] 是 i 个元素的答案。如果移除第 i 个元素后，数组中的字符串少于 k 个，answer[i] 为 0。
//
// 一个字符串的 前缀 是一个从字符串的开头开始并延伸到字符串内任何位置的子字符串。
//
// 一个 子字符串 是字符串中一段连续的字符序列。
//
// 示例 1：
//
// 输入： words = ["jump","run","run","jump","run"], k = 2
//
// 输出： [3,4,4,3,4]
//
// 解释：
//
// - 移除下标 0 处的元素 "jump" ：
//
// - words 变为： ["run", "run", "jump", "run"]。 "run" 出现了 3 次。选择任意两个得到的最长公共前缀是 "run" （长度为 3）。
//
// - 移除下标 1 处的元素 "run" ：
//
// - words 变为： ["jump", "run", "jump", "run"]。 "jump" 出现了 2 次。选择这两个得到的最长公共前缀是 "jump" （长度为 4）。
//
// - 移除下标 2 处的元素 "run" ：
//
// - words 变为： ["jump", "run", "jump", "run"]。 "jump" 出现了 2 次。选择这两个得到的最长公共前缀是 "jump" （长度为 4）。
//
// - 移除下标 3 处的元素 "jump" ：
//
// - words 变为： ["jump", "run", "run", "run"]。 "run" 出现了 3 次。选择任意两个得到的最长公共前缀是 "run" （长度为 3）。
//
// - 移除下标 4 处的元素 "run" ：
//
// - words 变为： ["jump", "run", "run", "jump"]。 "jump" 出现了 2 次。选择这两个得到的最长公共前缀是 "jump" （长度为 4）。
//
// 示例 2：
//
// 输入： words = ["dog","racer","car"], k = 2
//
// 输出： [0,0,0]
//
// 解释：
//
// - 移除任何元素的结果都是 0。
//
// 提示：
//
// - 1 <= k <= words.length <= 10^5
//
// - 1 <= words[i].length <= 10^4
//
// - words[i] 由小写英文字母组成。
//
// - words[i].length 的总和小于等于 10^5。
//
// 【算法思路】
// 将所有单词插入字典树 Trie，每个节点记录经过该前缀的单词数 count 与深度 depth。任意 k 个字符串的最长公共前缀长度，等价于所有满足 count >= k 的 Trie 节点的最大深度。
// 统计每个深度 d 上满足 count >= k 的节点个数 globalCount[d]。删去单词 words[i] 时，只有在其路径上满足 count == k 的节点（称为脆弱节点，记录在 fragileList[i]）会在删除后跌落到 k - 1，导致对应深度的合法节点数减 1。
// 用线段树维护各深度是否仍有合法节点（叶子值：数量 > 0 时存深度 d，否则存 -1；父节点取左右最大值）。对每个 i，临时将 fragileList[i] 中各深度的计数减 1，O(1) 查询根节点最大合法深度作为 ans[i]，随后恢复线段树。
// 【图示推演】
// 以 words = [「jump」,「run」,「run」,「jump」,「run」], k = 2 为例：
//   Trie 统计：「jump」 路径深度 1..4 均 count=2；「run」 路径深度 1..3 均 count=3
//   globalCount[1..4] = [2, 2, 2, 1]（深度 4 仅 「jump」 达标）
//   脆弱深度：words[0](「jump」) 路径 count==2 -> fragileList[0] = [1, 2, 3, 4]
//             words[1](「run」)  路径 count==3 -> fragileList[1] = []
//   删除 words[0]：深度 1..4 计数减 1 -> [1, 1, 1, 0] -> 线段树最大合法深度 = 3
//   删除 words[1]：无脆弱深度 -> 线段树最大合法深度 = 4。
// 【复杂度分析】
// 时间复杂度：O(L log D)，其中 L 为所有字符串总长度，D 为最大合法深度，每个字符至多触发一次脆弱深度的更新与恢复。
// 空间复杂度：O(L * 26)，用于存储字典树节点、脆弱深度列表及线段树。
// ============================================================================
// clang-format on

class Solution {
    static class TrieNode {
        int count = 0;
        int depth = 0;
        int[] children = new int[26];

        TrieNode() {
            for (int i = 0; i < 26; ++i) children[i] = -1;
        }
    }

    static class SegmentTree {
        int n;
        int[] tree;
        int[] globalCount;

        SegmentTree(int n, int[] globalCount) {
            this.n = n;
            this.globalCount = globalCount;
            this.tree = new int[4 * (n + 1)];
            for (int i = 0; i < tree.length; i++) tree[i] = -1;
            build(1, 1, n);
        }

        void build(int idx, int l, int r) {
            if (l == r) {
                tree[idx] = globalCount[l] > 0 ? l : -1;
                return;
            }
            int mid = (l + r) / 2;
            build(idx * 2, l, mid);
            build(idx * 2 + 1, mid + 1, r);
            tree[idx] = Math.max(tree[idx * 2], tree[idx * 2 + 1]);
        }

        void update(int idx, int l, int r, int pos, int newVal) {
            if (l == r) {
                tree[idx] = newVal > 0 ? l : -1;
                return;
            }
            int mid = (l + r) / 2;
            if (pos <= mid) {
                update(idx * 2, l, mid, pos, newVal);
            } else {
                update(idx * 2 + 1, mid + 1, r, pos, newVal);
            }
            tree[idx] = Math.max(tree[idx * 2], tree[idx * 2 + 1]);
        }

        int query() {
            return tree[1];
        }
    }

    public int[] longestCommonPrefix(String[] words, int k) {
        int n = words.length;
        int[] ans = new int[n];
        if (n - 1 < k) return ans;

        ArrayList<TrieNode> trie = new ArrayList<>();
        trie.add(new TrieNode());

        // 构建 Trie 并累加每个前缀节点的访问次数与深度
        for (String word : words) {
            int cur = 0;
            for (char c : word.toCharArray()) {
                int idx = c - 'a';
                if (trie.get(cur).children[idx] == -1) {
                    trie.get(cur).children[idx] = trie.size();
                    TrieNode node = new TrieNode();
                    node.depth = trie.get(cur).depth + 1;
                    trie.add(node);
                }
                cur = trie.get(cur).children[idx];
                trie.get(cur).count++;
            }
        }

        int maxDepth = 0;
        for (int i = 1; i < trie.size(); ++i) {
            if (trie.get(i).count >= k) {
                maxDepth = Math.max(maxDepth, trie.get(i).depth);
            }
        }

        int[] globalCount = new int[maxDepth + 1];
        for (int i = 1; i < trie.size(); ++i) {
            TrieNode node = trie.get(i);
            // 统计各深度上满足 count >= k 的节点总数 globalCount
            if (node.count >= k && node.depth <= maxDepth) {
                globalCount[node.depth]++;
            }
        }

        List<List<Integer>> fragileList = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            fragileList.add(new ArrayList<>());
        }

        for (int i = 0; i < n; ++i) {
            int cur = 0;
            for (char c : words[i].toCharArray()) {
                int idx = c - 'a';
                cur = trie.get(cur).children[idx];
                // 记录 words[i] 路径上 count == k 的脆弱深度，删除该词会使这些节点失效
                if (trie.get(cur).count == k) {
                    fragileList.get(i).add(trie.get(cur).depth);
                }
            }
        }

        int segSize = maxDepth;
        if (segSize >= 1) {
            SegmentTree segTree = new SegmentTree(segSize, globalCount);
            for (int i = 0; i < n; ++i) {
                if (n - 1 < k) {
                    ans[i] = 0;
                } else {
                    for (int d : fragileList.get(i)) {
                        // 在线段树中临时减 1 查询剩余最大合法深度，查询完毕后恢复
                        segTree.update(1, 1, segSize, d, globalCount[d] - 1);
                    }
                    int res = segTree.query();
                    ans[i] = res == -1 ? 0 : res;
                    for (int d : fragileList.get(i)) {
                        segTree.update(1, 1, segSize, d, globalCount[d]);
                    }
                }
            }
        }

        return ans;
    }
}