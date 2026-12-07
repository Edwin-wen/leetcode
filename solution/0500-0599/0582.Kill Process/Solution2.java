// clang-format off
// ============================================================================
// 582. 杀掉进程 - 方法二：显式栈（迭代先序遍历）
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
    public List<Integer> killProcess(List<Integer> pid, List<Integer> ppid, int kill) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        int n = pid.size();
        // 构建父进程指向子进程列表的邻接表
        for (int i = 0; i < n; ++i) {
            g.computeIfAbsent(ppid.get(i), k -> new ArrayList<>()).add(pid.get(i));
        }
        List<Integer> ans = new ArrayList<>();
        Deque<Integer> stk = new ArrayDeque<>();
        stk.push(kill);
        // 使用 ArrayDeque 显式栈替代系统调用栈遍历整棵子树
        while (!stk.isEmpty()) {
            int i = stk.pop();
            ans.add(i);
            List<Integer> children = g.getOrDefault(i, List.of());
            // 逆序压栈子进程使列表中靠前的子节点先出栈
            for (int k = children.size() - 1; k >= 0; --k) {
                stk.push(children.get(k));
            }
        }
        return ans;
    }
}
