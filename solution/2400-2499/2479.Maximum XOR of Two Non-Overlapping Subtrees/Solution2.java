// clang-format off
// ============================================================================
// 2479. 两个不重叠子树的最大异或值 - 方法二：显式栈 + 0-1 前缀树
// 【算法思路】
// 当树退化为长度为 5 * 10^4 的链时，递归 DFS 可能导致栈溢出，因此将两趟遍历均改写为显式栈。
// 第一趟用显式栈做后序遍历（state=0 进入压入离开标记与子节点，state=1 离开时汇总子节点子树和 s[j]）求出所有 s[i]。
// 第二趟用显式栈实现「先查后插」：state=0 进入节点 i 时用 48 位 0-1 前缀树查询 s[i] 的最大异或值并展开子节点；state=1 离开节点 i 时再将 s[i] 插入前缀树，严格保证两棵子树不相交。
// 【图示推演】
// 第一趟显式栈 (后序算子树和):
//   (i, fa, 0) -> 压入 (i, fa, 1) 与子节点 (j, i, 0)
//   (i, fa, 1) -> s[i] = values[i] + sum(s[j])
// 第二趟显式栈 (先查后插):
//   (i, fa, 0) -> ans = max(ans, trie.search(s[i])), 压入 (i, fa, 1) 与子节点
//   (i, fa, 1) -> trie.insert(s[i]) (此时子树 i 已全部访问完毕)
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为节点数，M 为最大子树和（log M <= 48）。
// 空间复杂度：O(n log M)，显式栈占 O(n)，0-1 前缀树占 O(n log M)。
// ============================================================================
// clang-format on

class Trie {
    Trie[] children = new Trie[2];

    void insert(long x) {
        Trie node = this;
        for (int i = 47; i >= 0; --i) {
            int v = (int) (x >> i) & 1;
            if (node.children[v] == null) {
                node.children[v] = new Trie();
            }
            node = node.children[v];
        }
    }

    long search(long x) {
        Trie node = this;
        long res = 0;
        for (int i = 47; i >= 0; --i) {
            int v = (int) (x >> i) & 1;
            if (node == null) {
                return res;
            }
            if (node.children[v ^ 1] != null) {
                res = res << 1 | 1;
                node = node.children[v ^ 1];
            } else {
                res <<= 1;
                node = node.children[v];
            }
        }
        return res;
    }
}

class Solution {
    public long maxXor(int n, int[][] edges, int[] values) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        long[] s = new long[n];
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, -1, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int i = cur[0], fa = cur[1], state = cur[2];
            if (state == 0) {
                stk.push(new int[] {i, fa, 1});
                for (int k = g[i].size() - 1; k >= 0; --k) {
                    int j = g[i].get(k);
                    if (j != fa) {
                        stk.push(new int[] {j, i, 0});
                    }
                }
            } else {
                long t = values[i];
                for (int j : g[i]) {
                    if (j != fa) {
                        // 第一趟离开节点时汇总各子节点子树和
                        t += s[j];
                    }
                }
                s[i] = t;
            }
        }
        long ans = 0;
        Trie tree = new Trie();
        stk.push(new int[] {0, -1, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int i = cur[0], fa = cur[1], state = cur[2];
            if (state == 0) {
                // 第二趟进入节点时先查询前缀树中的最大异或值
                ans = Math.max(ans, tree.search(s[i]));
                stk.push(new int[] {i, fa, 1});
                for (int k = g[i].size() - 1; k >= 0; --k) {
                    int j = g[i].get(k);
                    if (j != fa) {
                        stk.push(new int[] {j, i, 0});
                    }
                }
            } else {
                // 第二趟离开节点时再将 s[i] 插入前缀树
                tree.insert(s[i]);
            }
        }
        return ans;
    }
}
