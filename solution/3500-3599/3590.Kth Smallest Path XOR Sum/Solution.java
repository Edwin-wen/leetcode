// clang-format off
// ============================================================================
// 3590. 第 K 小的路径异或和 - 方法一：二进制字典树 + 启发式合并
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
// 先通过一次 DFS 计算从根 0 到每个节点的路径异或和 pathXor[u]，并将所有查询按查询节点离线分组。
// 再自底向上 DFS：每个节点维护一棵存储子树内不同路径异或和的二进制字典树 BinarySumTrie，节点记录子树不同元素个数 count 以支持 O(B) 查询第 k 小。
// 合并父子节点字典树时采用启发式合并（小树并入大树）：若父节点树较小则交换指针，仅收集较小树中的元素并去重插入大树，随后回答挂在当前节点的全部查询。
//
// 【图示推演】
// 以 par = [-1, 0, 0], vals = [1, 1, 1] 为例：
// 路径异或和：pathXor[0]=1, pathXor[1]=0, pathXor[2]=0
// 子树 1 Trie: {0}, 子树 2 Trie: {0}
// 节点 0 合并子树 1、2 后去重得 Trie: {0, 1} (count=2)
// 查询 [0,1]->0, [0,2]->1, [0,3]->count<3 返回 -1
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
        // 根据 0 分支计数判断第 k 小值落在 0 分支还是 1 分支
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
        computeXor(0, 0, tree, pathXor);

        List<int[]>[] nodeQueries = new List[n];
        Arrays.setAll(nodeQueries, i -> new ArrayList<>());
        for (int i = 0; i < queries.length; ++i) {
            nodeQueries[queries[i][0]].add(new int[] {queries[i][1], i});
        }

        BinarySumTrie[] pool = new BinarySumTrie[n];
        int[] result = new int[queries.length];
        dfs(0, tree, pathXor, nodeQueries, pool, result);
        return result;
    }

    private void computeXor(int node, int acc, List<Integer>[] tree, int[] pathXor) {
        pathXor[node] ^= acc;
        for (int child : tree[node]) {
            computeXor(child, pathXor[node], tree, pathXor);
        }
    }

    private void dfs(int node, List<Integer>[] tree, int[] pathXor, List<int[]>[] nodeQueries,
        BinarySumTrie[] pool, int[] result) {
        pool[node] = new BinarySumTrie();
        pool[node].add(pathXor[node], 1, BITS);
        for (int child : tree[node]) {
            dfs(child, tree, pathXor, nodeQueries, pool, result);
            // 启发式合并：确保 pool[node] 指向元素更多的字典树
            if (pool[node].count < pool[child].count) {
                BinarySumTrie tmp = pool[node];
                pool[node] = pool[child];
                pool[child] = tmp;
            }
            List<Integer> vals = new ArrayList<>();
            pool[child].collect(0, BITS, vals);
            for (int val : vals) {
                // 去重将较小子树中的路径异或值插入较大字典树
                if (!pool[node].exists(val, BITS)) {
                    pool[node].add(val, 1, BITS);
                }
            }
        }
        for (int[] q : nodeQueries[node]) {
            // 回答挂在当前节点上的全部查询
            result[q[1]] = pool[node].count < q[0] ? -1 : pool[node].findKth(q[0], BITS);
        }
    }
}
