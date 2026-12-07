// clang-format off
// ============================================================================
// 3590. 第 K 小的路径异或和 - 方法二：显式栈上的启发式合并
//
// 【题目描述】
// 给定一棵以节点 0 为根的无向树，带有 n 个节点，按 0 到 n - 1 编号。每个节点 i 有一个整数值 vals[i]，并且它的父节点通过 par[i] 给出。
//
// 从根节点 0 到节点 u 的 路径异或和 定义为从根节点到节点 u 的路径上所有节点 i 的 vals[i] 的按位异或，包括节点 u。
//
// 给定一个 2 维整数数组 queries，其中 queries[j] = [u_j, k_j]。对于每个查询，找到以 u_j 为根的子树的所有节点中，第 k_j 小 的 不同 路径异或和。如果子树中 不同 的异或路径和少于 k_j，答案为 -1。
//
// 返回一个整数数组，其中第 j 个元素是第 j 个查询的答案。
//
// 在有根树中，节点 v 的子树包括 v 以及所有经过 v 到达根节点路径上的节点，即 v 及其后代节点。
//
// 示例 1：
//
// 输入：par = [-1,0,0], vals = [1,1,1], queries = [[0,1],[0,2],[0,3]]
//
// 输出：[0,1,-1]
//
// 解释：
//
// [图示见题面]
//
// 路径异或值：
//
// - 节点 0：1
//
// - 节点 1：1 XOR 1 = 0
//
// - 节点 2：1 XOR 1 = 0
//
// 0 的子树：以节点 0 为根的子树包括节点 [0, 1, 2]，路径异或值为 [1, 0, 0]。不同的异或值为 [0, 1]。
//
// 查询：
//
// - queries[0] = [0, 1]：节点 0 的子树中第 1 小的不同路径异或值为 0。
//
// - queries[1] = [0, 2]：节点 0 的子树中第 2 小的不同路径异或值为 1。
//
// - queries[2] = [0, 3]：由于子树中只有两个不同路径异或值，答案为 -1。
//
// 输出：[0, 1, -1]
//
// 示例 2：
//
// 输入：par = [-1,0,1], vals = [5,2,7], queries = [[0,1],[1,2],[1,3],[2,1]]
//
// 输出：[0,7,-1,0]
//
// 解释：
//
// [图示见题面]
//
// 路径异或值：
//
// - 节点 0：5
//
// - 节点 1：5 XOR 2 = 7
//
// - 节点 2：5 XOR 2 XOR 7 = 0
//
// 子树与不同路径异或值：
//
// - 0 的子树：以节点 0 为根的子树包含节点 [0, 1, 2]，路径异或值为 [5, 7, 0]。不同的异或值为 [0, 5, 7]。
//
// - 1 的子树：以节点 1 为根的子树包含节点 [1, 2]，路径异或值为 [7, 0]。不同的异或值为 [0, 7]。
//
// - 2 的子树：以节点 2 为根的子树包含节点 [2]，路径异或值为 [0]。不同的异或值为 [0]。
//
// 查询：
//
// - queries[0] = [0, 1]：节点 0 的子树中，第 1 小的不同路径异或值为 0。
//
// - queries[1] = [1, 2]：节点 1 的子树中，第 2 小的不同路径异或值为 7。
//
// - queries[2] = [1, 3]：由于子树中只有两个不同路径异或值，答案为 -1。
//
// - queries[3] = [2, 1]：节点 2 的子树中，第 1 小的不同路径异或值为 0。
//
// 输出：[0, 7, -1, 0]
//
// 提示：
//
// - 1 <= n == vals.length <= 5 * 10^4
//
// - 0 <= vals[i] <= 10^5
//
// - par.length == n
//
// - par[0] == -1
//
// - 对于 [1, n - 1] 中的 i，0 <= par[i] < n
//
// - 1 <= queries.length <= 5 * 10^4
//
// - queries[j] == [u_j, k_j]
//
// - 0 <= u_j < n
//
// - 1 <= k_j <= n
//
// - 输出保证父数组 par 表示一棵合法的树。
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
