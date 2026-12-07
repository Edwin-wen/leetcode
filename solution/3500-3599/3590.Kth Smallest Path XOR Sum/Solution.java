// clang-format off
// ============================================================================
// 3590. 第 K 小的路径异或和 - 方法一：二进制字典树 + 启发式合并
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
