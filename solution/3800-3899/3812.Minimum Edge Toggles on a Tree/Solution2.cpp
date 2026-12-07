// clang-format off
// ============================================================================
// 3812. 翻转树上最少边 - 方法二：显式栈
// 【算法思路】
// 当树退化为长度为 10^5 的长链时，递归 DFS 可能触发栈溢出，因此使用显式栈模拟后序遍历。
// 栈中存放三元组 (a, fa, state)：state=0 表示首次进入节点，先压回 (a, fa, 1) 作为离开标记，再将所有子节点以 state=0 压栈。
// state=1 表示子树已全部处理完毕，此时汇总各子节点的 need[b]：若为真则记录边下标并将当前需求 rev 取反，最终写入 need[a]。
// 【图示推演】
// 示例：0 -(e0)- 1 -(e1)- 2, start = 「010」, target = 「100」
//   入栈顺序：(0,-1,0) -> 展开为 (0,-1,1), (1,0,0) -> 展开为 (0,-1,1), (1,0,1), (2,1,0)
//   弹出 (2,1,0)->(2,1,1): need[2] = ('0'!='0') = false
//   弹出 (1,0,1): 子节点 2 无需翻转，need[1] = ('1'!='0') = true
//   弹出 (0,-1,1): need[1]=true -> 选边 e0，rev 由 true 取反为 false -> need[0]=false
// 根节点 need[0] 为假，排序后返回 [0]
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为树中节点数。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> minimumFlips(int n, vector<vector<int>>& edges, string start, string target) {
        vector<vector<pair<int, int>>> g(n);
        for (int i = 0; i < n - 1; ++i) {
            int a = edges[i][0], b = edges[i][1];
            g[a].push_back({b, i});
            g[b].push_back({a, i});
        }
        vector<int> ans;
        vector<char> need(n);
        vector<array<int, 3>> stk{{0, -1, 0}};
        while (!stk.empty()) {
            auto cur = stk.back();
            stk.pop_back();
            int a = cur[0], fa = cur[1], state = cur[2];
            if (state == 0) {
                // 首次访问节点时先压入离开标记 state=1，保证子树先于当前节点结算
                stk.push_back({a, fa, 1});
                for (auto [b, i] : g[a]) {
                    if (b != fa) {
                        stk.push_back({b, a, 0});
                    }
                }
            } else {
                bool rev = start[a] != target[a];
                for (auto [b, i] : g[a]) {
                    // 离开阶段汇总子节点需求：需翻转则记录边 i 并取反当前节点需求
                    if (b != fa && need[b]) {
                        ans.push_back(i);
                        rev = !rev;
                    }
                }
                need[a] = rev;
            }
        }
        // 若根节点 need[0] 仍为真，说明无解返回 {-1}
        if (need[0]) {
            return {-1};
        }
        ranges::sort(ans);
        return ans;
    }
};
