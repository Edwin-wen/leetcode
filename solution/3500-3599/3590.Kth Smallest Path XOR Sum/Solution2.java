// clang-format off
// ============================================================================
// 3590. 第 K 小的路径异或和 - 方法二：显式栈上的启发式合并
//
// 【算法思路】
// 当树退化为长度为 50000 的链时，递归 DFS 可能导致调用栈溢出，因此将两次树遍历均改写为显式栈迭代。
// 第一次迭代用栈保存 (node, acc) 计算各节点的路径异或和 pathXor[node]。
// 第二次迭代用 (node, state) 模拟后序遍历：state=0 时初始化当前节点的二进制字典树、压入 (node, 1) 并逆序压入所有子节点；state=1 时所有子树均已处理完毕，执行小树并入大树的启发式合并并回答当前节点的所有查询。
//
// 【图示推演】
// 显式栈后序遍历状态流转：
// 弹出 (u, 0) -> 初始化 pool[u] -> 压入 (u, 1) 与所有 (child, 0)
// 待所有 child 处理完并弹出后，弹出 (u, 1)
// 执行启发式合并 pool[child] -> pool[u]，再回答 nodeQueries[u]
//
// 【复杂度分析】
// 时间复杂度 O((n log n + q) * B)，空间复杂度 O(n * B)，其中 n 为节点数，q 为查询数，B = 18 为二进制位数。
// ============================================================================
// clang-format on

class BinarySumTrie {
    int count;
    BinarySumTrie[] children = new BinarySumTrie[2];

    void add(int num, int delta, int bit) {
        count += delta;
        if (bit < 0) {
            return;
        }
        int b = (num >> bit) & 1;
        if (children[b] == null) {
            children[b] = new BinarySumTrie();
        }
        children[b].add(num, delta, bit - 1);
    }

    void collect(int prefix, int bit, List<Integer> output) {
        if (count == 0) {
            return;
        }
        if (bit < 0) {
            output.add(prefix);
            return;
        }
        if (children[0] != null) {
            children[0].collect(prefix, bit - 1, output);
        }
        if (children[1] != null) {
            children[1].collect(prefix | (1 << bit), bit - 1, output);
        }
    }

    boolean exists(int num, int bit) {
        if (count == 0) {
            return false;
        }
        if (bit < 0) {
            return true;
        }
        int b = (num >> bit) & 1;
        return children[b] != null && children[b].exists(num, bit - 1);
    }

    int findKth(int k, int bit) {
        if (k > count) {
            return -1;
        }
        if (bit < 0) {
            return 0;
        }
        int leftCount = children[0] == null ? 0 : children[0].count;
        if (k <= leftCount) {
            return children[0].findKth(k, bit - 1);
        }
        if (children[1] != null) {
            return (1 << bit) + children[1].findKth(k - leftCount, bit - 1);
        }
        return -1;
    }
}

class Solution {
    private static final int BITS = 17;

    public int[] kthSmallest(int[] par, int[] vals, int[][] queries) {
        int n = par.length;
        List<Integer>[] tree = new List[n];
        Arrays.setAll(tree, i -> new ArrayList<>());
        for (int i = 1; i < n; ++i) {
            tree[par[i]].add(i);
        }
        int[] pathXor = vals.clone();
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int node = cur[0], acc = cur[1];
            // 显式栈前序遍历计算每个节点到根的路径异或和
            pathXor[node] ^= acc;
            List<Integer> children = tree[node];
            for (int i = children.size() - 1; i >= 0; --i) {
                stk.push(new int[] {children.get(i), pathXor[node]});
            }
        }

        List<int[]>[] nodeQueries = new List[n];
        Arrays.setAll(nodeQueries, i -> new ArrayList<>());
        for (int i = 0; i < queries.length; ++i) {
            nodeQueries[queries[i][0]].add(new int[] {queries[i][1], i});
        }

        BinarySumTrie[] pool = new BinarySumTrie[n];
        int[] result = new int[queries.length];
        stk.clear();
        stk.push(new int[] {0, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int node = cur[0], state = cur[1];
            if (state == 0) {
                pool[node] = new BinarySumTrie();
                pool[node].add(pathXor[node], 1, BITS);
                // 压入完成态 (node, 1) 并逆序压入子节点，模拟后序遍历
                stk.push(new int[] {node, 1});
                List<Integer> children = tree[node];
                for (int i = children.size() - 1; i >= 0; --i) {
                    stk.push(new int[] {children.get(i), 0});
                }
                continue;
            }
            for (int child : tree[node]) {
                // 启发式合并：交换引用确保小树并入大树
                if (pool[node].count < pool[child].count) {
                    BinarySumTrie tmp = pool[node];
                    pool[node] = pool[child];
                    pool[child] = tmp;
                }
                List<Integer> got = new ArrayList<>();
                pool[child].collect(0, BITS, got);
                for (int val : got) {
                    if (!pool[node].exists(val, BITS)) {
                        pool[node].add(val, 1, BITS);
                    }
                }
            }
            for (int[] q : nodeQueries[node]) {
                // 回答挂在当前节点上的全部第 k 小查询
                result[q[1]] = pool[node].count < q[0] ? -1 : pool[node].findKth(q[0], BITS);
            }
        }
        return result;
    }
}
