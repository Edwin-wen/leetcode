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
    private Map<Integer, List<Integer>> g = new HashMap<>();
    private List<Integer> ans = new ArrayList<>();

    public List<Integer> killProcess(List<Integer> pid, List<Integer> ppid, int kill) {
        int n = pid.size();
        // 构建父进程到直接子进程列表的哈希邻接表
        for (int i = 0; i < n; ++i) {
            g.computeIfAbsent(ppid.get(i), k -> new ArrayList<>()).add(pid.get(i));
        }
        dfs(kill);
        return ans;
    }

    private void dfs(int i) {
        // 收集当前节点，并递归杀死其所有后代进程
        ans.add(i);
        // 无子进程时返回空列表避免空指针
        for (int j : g.getOrDefault(i, Collections.emptyList())) {
            dfs(j);
        }
    }
}
