// clang-format off
// ============================================================================
// 841. 钥匙和房间 - 方法三：显式栈迭代 DFS
// 【算法思路】
// 当房间钥匙连成长链时，递归 DFS 的调用深度可达 n = 1000（在 Python 等语言中可能触发递归上限）。
// 改用显式栈 stk 模拟深度优先搜索：初始压入房间 0，每次弹出栈顶房间 i，若已访问则跳过，否则标记 vis[i] = true 并将 rooms[i] 中所有钥匙压入栈。
// 循环结束后检查是否所有房间均已被标记为已访问。
// 【图示推演】
// 以 rooms = [[1], [2], [3], []] 为例：
//   初始 stk=[0] -> 弹 0 压 1 -> 弹 1 压 2 -> 弹 2 压 3 -> 弹 3
//   vis = [true, true, true, true]，全部可达返回 true。
// 【复杂度分析】
// 时间复杂度：O(n + m)，每个房间展开一次，每把钥匙入栈出栈一次。
// 空间复杂度：O(n + m)，用于访问标记数组与显式栈。
// ============================================================================
// clang-format on

class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] vis = new boolean[n];
        Deque<Integer> stk = new ArrayDeque<>();
        stk.push(0);
        while (!stk.isEmpty()) {
            // 显式栈弹出栈顶房间，跳过已访问节点
            int i = stk.pop();
            if (vis[i]) {
                continue;
            }
            vis[i] = true;
            for (int j : rooms.get(i)) {
                // 将房间内的全部钥匙压入栈中
                stk.push(j);
            }
        }
        // 遍历 vis 数组确认是否全部房间可达
        for (boolean v : vis) {
            if (!v) {
                return false;
            }
        }
        return true;
    }
}
