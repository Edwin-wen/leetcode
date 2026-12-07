// clang-format off
// ============================================================================
// 2872. 可以被 K 整除连通块的最大数目 - 方法二：显式栈
//
// 【算法思路】
// 算法核心与方法一相同：自底向上统计子树权值和，每遇到能被 k 整除的子树就将连通块计数加 1。
// 为避免链状树导致递归深度达到 n 而爆栈，改用显式栈模拟后序遍历。
// 栈帧为 (节点 i, 父节点 fa, 状态 state)：state==0 时先压入 (i, fa, 1) 再压入所有子节点；state==1 时汇总所有子节点的 sub[j] 并判断 s % k == 0。
//
// 【图示推演】
// 显式栈后序遍历状态流转（节点 i，父节点 fa）：
// 1. 弹出 (i, fa, 0)：首次访问 i，先压入 (i, fa, 1) 作为回溯标记
// 2. 遍历邻居 j != fa，压入 (j, i, 0)，确保所有子树先完成计算
// 3. 弹出 (i, fa, 1)：此时所有子节点 sub[j] 均已就绪
// 4. 计算 sub[i] = values[i] + sum(sub[j])，若 sub[i] % k == 0 则 ans++
//
// 【复杂度分析】
// - 时间复杂度 O(n)，每个节点入栈出栈各两次。
// - 空间复杂度 O(n)，用于存储邻接表、子树和数组 sub 及显式栈。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxKDivisibleComponents(int n, vector<vector<int>>& edges, vector<int>& values, int k) {
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        vector<long long> sub(n);
        int ans = 0;
        vector<array<int, 3>> stk{{0, -1, 0}};
        while (!stk.empty()) {
            auto [i, fa, state] = stk.back();
            stk.pop_back();
            if (state == 0) {
                // 先压入状态 1 的回溯帧，待子节点全部处理完后再汇总
                stk.push_back({i, fa, 1});
                for (int j : g[i]) {
                    if (j != fa) {
                        // 将子节点按状态 0 压栈以继续向下展开
                        stk.push_back({j, i, 0});
                    }
                }
            } else {
                long long s = values[i];
                for (int j : g[i]) {
                    if (j != fa) {
                        s += sub[j];
                    }
                }
                // 当前子树和能被 k 整除，计入一个合法连通块
                ans += s % k == 0;
                sub[i] = s;
            }
        }
        return ans;
    }
};
