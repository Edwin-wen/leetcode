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
