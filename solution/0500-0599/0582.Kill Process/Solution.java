// clang-format off
// ============================================================================
// 582. 杀掉进程 - 方法一：DFS（邻接表递归遍历）
//
// 【题目描述】
// 系统中存在 n 个进程，形成一个有根树结构。给你两个整数数组 pid 和 ppid ，其中 pid[i] 是第 i 个进程的 ID ，ppid[i] 是第 i 个进程的父进程 ID 。
//
// 每一个进程只有 一个父进程 ，但是可能会有 一个或者多个子进程 。只有一个进程的 ppid[i] = 0 ，意味着这个进程 没有父进程 。
//
// 当一个进程 被杀掉 的时候，它所有的子进程和后代进程都要被杀掉。
//
// 给你一个整数 kill 表示要杀掉进程的 ID ，返回被杀掉的进程的 ID 列表。可以按 任意顺序 返回答案。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：pid = [1,3,10,5], ppid = [3,0,5,3], kill = 5
// 输出：[5,10]
// 解释：涂为红色的进程是应该被杀掉的进程。
//
// 示例 2：
//
// 输入：pid = [1], ppid = [0], kill = 1
// 输出：[1]
//
// 提示：
//
// - n == pid.length
//
// - n == ppid.length
//
// - 1 <= n <= 5 * 10^4
//
// - 1 <= pid[i] <= 5 * 10^4
//
// - 0 <= ppid[i] <= 5 * 10^4
//
// - 仅有一个进程没有父进程
//
// - pid 中的所有值 互不相同
//
// - 题目数据保证 kill 在 pid 中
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
