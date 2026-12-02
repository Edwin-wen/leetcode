// clang-format off
// ============================================================================
// 582. 杀掉进程 - 方法一：DFS（邻接表递归遍历）
//
// 【算法思路】
// 根据平行数组 pid 和 ppid 建立有向邻接表 g，其中 g[p] 存放父进程 p 的所有直接子进程。
// 从待杀进程 kill 出发进行深度优先搜索，将访问到的每个节点及其子树全部加入结果列表。
//
// 【图示推演】
//   pid = [1, 3, 10, 5], ppid = [3, 0, 5, 3], kill = 5
//   建图: 0 -> [3],  3 -> [1, 5],  5 -> [10]
//   DFS(5): 收集 5 -> 遍历子进程 10 -> 收集 10 -> 返回 [5, 10]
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
        // 建立父进程到子进程列表的邻接表映射
        for (int i = 0; i < n; ++i) {
            g[ppid[i]].push_back(pid[i]);
        }
        vector<int> ans;
        // 从待杀进程出发递归收集当前节点及所有子孙进程
        function<void(int)> dfs = [&](int i) {
            ans.push_back(i);
            // 遍历当前进程的全部直接子进程继续深搜
            for (int j : g[i]) {
                dfs(j);
            }
        };
        dfs(kill);
        return ans;
    }
};
