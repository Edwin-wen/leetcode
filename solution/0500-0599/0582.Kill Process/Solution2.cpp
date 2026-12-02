// clang-format off
// ============================================================================
// 582. 杀掉进程 - 方法二：显式栈（迭代先序遍历）
//
// 【算法思路】
// 先由 pid 与 ppid 构建父到子的邻接表 g[p]。当进程链很长时深搜可能触发递归栈溢出，故改用显式栈迭代遍历。
// 每次从栈顶弹出进程 i 记入答案，并将其子进程列表按逆序压入栈中，以模拟先序遍历收集全部后代。
//
// 【图示推演】
//   g = {0:[3], 3:[1,5], 5:[10]}, kill = 3:
//   stk=[3] -> 弹出 3, 逆序压 5,1 -> stk=[5,1]
//   弹出 1 -> stk=[5] -> 弹出 5, 压 10 -> stk=[10] -> 弹出 10 -> [3,1,5,10]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为进程总数。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> killProcess(vector<int>& pid, vector<int>& ppid, int kill) {
        unordered_map<int, vector<int>> g;
        int n = pid.size();
        // 建立父到子的邻接表 g
        for (int i = 0; i < n; ++i) {
            g[ppid[i]].push_back(pid[i]);
        }
        vector<int> ans;
        vector<int> stk = {kill};
        // 使用显式栈迭代遍历子树，避免深链递归爆栈
        while (!stk.empty()) {
            int i = stk.back();
            stk.pop_back();
            ans.push_back(i);
            auto it = g.find(i);
            if (it == g.end()) {
                continue;
            }
            auto& children = it->second;
            // 逆序将子进程压栈，保证弹出顺序与先序遍历一致
            for (int k = (int) children.size() - 1; k >= 0; --k) {
                stk.push_back(children[k]);
            }
        }
        return ans;
    }
};
