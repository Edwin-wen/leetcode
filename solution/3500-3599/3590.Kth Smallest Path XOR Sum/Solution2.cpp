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
        const int bits = 17;
        vector<vector<int>> tree(n);
        for (int i = 1; i < n; ++i) {
            tree[par[i]].push_back(i);
        }
        vector<int> pathXor = vals;
        vector<pair<int, int>> stk;
        stk.emplace_back(0, 0);
        while (!stk.empty()) {
            auto [node, acc] = stk.back();
            stk.pop_back();
            // 显式栈前序遍历计算每个节点到根的路径异或和
            pathXor[node] ^= acc;
            for (int i = (int) tree[node].size() - 1; i >= 0; --i) {
                stk.emplace_back(tree[node][i], pathXor[node]);
            }
        }
        vector<vector<pair<int, int>>> nodeQueries(n);
        for (int i = 0; i < (int) queries.size(); ++i) {
            nodeQueries[queries[i][0]].push_back({queries[i][1], i});
        }
        vector<BinarySumTrie*> pool(n, nullptr);
        vector<int> result(queries.size(), 0);
        stk.clear();
        stk.emplace_back(0, 0);
        while (!stk.empty()) {
            auto [node, state] = stk.back();
            stk.pop_back();
            if (state == 0) {
                pool[node] = new BinarySumTrie();
                pool[node]->add(pathXor[node], 1, bits);
                // 压入完成态 (node, 1) 并逆序压入子节点，模拟后序遍历
                stk.emplace_back(node, 1);
                for (int i = (int) tree[node].size() - 1; i >= 0; --i) {
                    stk.emplace_back(tree[node][i], 0);
                }
                continue;
            }
            for (int child : tree[node]) {
                // 启发式合并：将较小字典树中的元素收集并去重并入较大字典树
                if (pool[node]->count < pool[child]->count) {
                    swap(pool[node], pool[child]);
                }
                vector<int> got;
                pool[child]->collect(0, bits, got);
                for (int val : got) {
                    if (!pool[node]->exists(val, bits)) {
                        pool[node]->add(val, 1, bits);
                    }
                }
            }
            for (auto [k, idx] : nodeQueries[node]) {
                // 回答挂在当前节点上的全部第 k 小查询
                result[idx] = pool[node]->count < k ? -1 : pool[node]->findKth(k, bits);
            }
        }
        return result;
    }
};
