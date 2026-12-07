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
public:
    int count = 0;
    BinarySumTrie* children[2]{};

    void add(int num, int delta, int bit) {
        count += delta;
        if (bit < 0) {
            return;
        }
        int b = (num >> bit) & 1;
        if (!children[b]) {
            children[b] = new BinarySumTrie();
        }
        children[b]->add(num, delta, bit - 1);
    }

    void collect(int prefix, int bit, vector<int>& output) {
        if (count == 0) {
            return;
        }
        if (bit < 0) {
            output.push_back(prefix);
            return;
        }
        if (children[0]) {
            children[0]->collect(prefix, bit - 1, output);
        }
        if (children[1]) {
            children[1]->collect(prefix | (1 << bit), bit - 1, output);
        }
    }

    bool exists(int num, int bit) {
        if (count == 0) {
            return false;
        }
        if (bit < 0) {
            return true;
        }
        int b = (num >> bit) & 1;
        return children[b] && children[b]->exists(num, bit - 1);
    }

    int findKth(int k, int bit) {
        if (k > count) {
            return -1;
        }
        if (bit < 0) {
            return 0;
        }
        int leftCount = children[0] ? children[0]->count : 0;
        // 在二进制字典树中按左子树（0 分支）元素个数二分定位第 k 小值
        if (k <= leftCount) {
            return children[0]->findKth(k, bit - 1);
        }
        if (children[1]) {
            return (1 << bit) + children[1]->findKth(k - leftCount, bit - 1);
        }
        return -1;
    }
};

class Solution {
public:
    vector<int> kthSmallest(vector<int>& par, vector<int>& vals, vector<vector<int>>& queries) {
        int n = par.size();
        tree.assign(n, {});
        for (int i = 1; i < n; ++i) {
            tree[par[i]].push_back(i);
        }
        pathXor = vals;
        computeXor(0, 0);
        nodeQueries.assign(n, {});
        for (int i = 0; i < (int) queries.size(); ++i) {
            nodeQueries[queries[i][0]].push_back({queries[i][1], i});
        }
        pool.assign(n, nullptr);
        result.assign(queries.size(), 0);
        dfs(0);
        return result;
    }

private:
    static constexpr int BITS = 17;
    vector<vector<int>> tree;
    vector<int> pathXor;
    vector<vector<pair<int, int>>> nodeQueries;
    vector<BinarySumTrie*> pool;
    vector<int> result;

    void computeXor(int node, int acc) {
        pathXor[node] ^= acc;
        for (int child : tree[node]) {
            computeXor(child, pathXor[node]);
        }
    }

    void dfs(int node) {
        pool[node] = new BinarySumTrie();
        pool[node]->add(pathXor[node], 1, BITS);
        for (int child : tree[node]) {
            dfs(child);
            // 启发式合并：始终将元素较少的子树字典树合并到较大的字典树中
            if (pool[node]->count < pool[child]->count) {
                swap(pool[node], pool[child]);
            }
            vector<int> vals;
            pool[child]->collect(0, BITS, vals);
            for (int val : vals) {
                if (!pool[node]->exists(val, BITS)) {
                    // 仅插入大树中尚未存在的异或值，保证字典树内元素互异
                    pool[node]->add(val, 1, BITS);
                }
            }
        }
        for (auto [k, idx] : nodeQueries[node]) {
            // 子树合并完成后，在线回答挂在当前节点上的全部第 k 小查询
            result[idx] = pool[node]->count < k ? -1 : pool[node]->findKth(k, BITS);
        }
    }
};
