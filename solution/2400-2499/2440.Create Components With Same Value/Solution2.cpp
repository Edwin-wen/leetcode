// clang-format off
// ============================================================================
// 2440. 创建价值相同的连通块 - 方法二：枚举 + 显式栈
//
// 【算法思路】
// 与方法一相同，从大到小枚举总权和 s 的因子 k（目标单块权和 t = s / k）。为避免树退化为链时递归过深导致栈溢出，改用显式栈模拟后序遍历。
// 栈中存储三元组 (i, fa, state)：state == 0 表示首次进入，先将 (i, fa, 1) 压回栈底再压入所有子节点；state == 1 表示子节点均已算完，累加点权与子节点剩余和 sz[j]。若 x > t 直接返回 false，若 x == t 则置 sz[i] = 0 表示切开。
//
// 【图示推演】
// 显式栈后序状态流转 (节点 i, 父节点 fa):
//   弹出 (i, fa, 0) -> 压入 (i, fa, 1), 再压入所有子节点 (j, i, 0)
//   弹出 (i, fa, 1) -> x = nums[i] + sum(sz[j])
//     ├─ x > t  -> 失败返回 false
//     ├─ x == t -> sz[i] = 0 (切断与父节点的边)
//     └─ x < t  -> sz[i] = x (留给父节点合并)
//
// 【复杂度分析】
// - 时间复杂度：O(n * d(s))，其中 d(s) 为 s 的因子个数（O(sqrt(s))）。
// - 空间复杂度：O(n)，显式栈、邻接表与 sz 数组均占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int componentValue(vector<int>& nums, vector<vector<int>>& edges) {
        int n = nums.size();
        int s = accumulate(nums.begin(), nums.end(), 0);
        int mx = *max_element(nums.begin(), nums.end());
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        auto check = [&](int t) -> bool {
            vector<int> sz(n);
            vector<array<int, 3>> stk{{0, -1, 0}};
            while (!stk.empty()) {
                auto [i, fa, state] = stk.back();
                stk.pop_back();
                if (state == 0) {
                    // 首次访问节点：压入离开标记 state=1，再压入全部子节点
                    stk.push_back({i, fa, 1});
                    for (int j : g[i]) {
                        if (j != fa) {
                            stk.push_back({j, i, 0});
                        }
                    }
                } else {
                    int x = nums[i];
                    for (int j : g[i]) {
                        if (j != fa) {
                            x += sz[j];
                        }
                    }
                    if (x > t) {
                        return false;
                    }
                    // 后序离开节点：若权和等于 t 则置 0 表示切开，否则保留剩余和
                    sz[i] = x == t ? 0 : x;
                }
            }
            return sz[0] == 0;
        };
        // 从大到小枚举因子 k，调用显式栈后序遍历校验
        for (int k = min(n, s / mx); k > 1; --k) {
            if (s % k == 0 && check(s / k)) {
                return k - 1;
            }
        }
        return 0;
    }
};
