// clang-format off
// ============================================================================
// 1273. 删除树节点 - 方法二：显式栈模拟后序遍历
// 【题目描述】
// 给你一棵以节点 0 为根节点的树，定义如下：
//
// - 节点的总数为 nodes 个；
//
// - 第 i 个节点的值为 value[i] ；
//
// - 第 i 个节点的父节点是 parent[i] 。
//
// 请你删除节点值之和为 0 的每一棵子树。
//
// 在完成所有删除之后，返回树中剩余节点的数目。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：nodes = 7, parent = [-1,0,0,1,2,2,2], value = [1,-2,4,0,-2,-1,-1]
// 输出：2
//
// 示例 2：
//
// 输入：nodes = 7, parent = [-1,0,0,1,2,2,2], value = [1,-2,4,0,-2,-1,-2]
// 输出：6
//
// 示例 3：
//
// 输入：nodes = 5, parent = [-1,0,1,0,0], value = [-672,441,18,728,378]
// 输出：5
//
// 示例 4：
//
// 输入：nodes = 5, parent = [-1,0,0,1,1], value = [-686,-842,616,-739,-746]
// 输出：5
//
// 提示：
//
// - 1 <= nodes <= 10^4
//
// - parent.length == nodes
//
// - 0 <= parent[i] <= nodes - 1
//
// - parent[0] == -1 表示节点 0 是树的根。
//
// - value.length == nodes
//
// - -10^5 <= value[i] <= 10^5
//
// - 题目输入数据 保证 是一棵 有效的树 。
//
// 【算法思路】
// 当树退化为长度为 n（最大 10^4）的链时，递归 DFS 可能导致调用栈过深，因此改用显式栈模拟后序遍历。
// 栈中元素为 (节点 i, 状态 state)：state = 0 表示首次进入节点，先重新压入 (i, 1) 再压入所有子节点 (j, 0)。
// 当弹出 state = 1 时，所有子节点已计算完毕，直接汇总 sum[j] 与 cnt[j]；若总权和 s == 0 则将 cnt[i] 置为 0。
// 【图示推演】
// 以 0 -> [1, 2] 为例，栈变化过程（栈顶在右）：
//   初始：[(0,0)]
//   弹出 (0,0) -> 压入 (0,1), (1,0), (2,0)  栈：[(0,1), (1,0), (2,0)]
//   依次处理完子树 2 和子树 1，写入 sum[2],cnt[2] 与 sum[1],cnt[1]
//   最后弹出 (0,1) -> 汇总子节点结果，判断 sum[0] 是否为 0，得到 cnt[0]
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈、出栈各两次；空间复杂度：O(n)，用于邻接表、显式栈与结果数组。
// ============================================================================
// clang-format on

class Solution {
    public int deleteTreeNodes(int nodes, int[] parent, int[] value) {
        List<Integer>[] g = new List[nodes];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int i = 1; i < nodes; ++i) {
            g[parent[i]].add(i);
        }
        int[] sum = new int[nodes];
        int[] cnt = new int[nodes];
        // 用双端队列作为显式栈模拟后序遍历
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int i = cur[0], state = cur[1];
            // 状态 0：压入回溯标记 (i, 1) 并依次压入子节点
            if (state == 0) {
                stk.push(new int[] {i, 1});
                for (int j : g[i]) {
                    stk.push(new int[] {j, 0});
                }
            } else {
                int s = value[i], m = 1;
                for (int j : g[i]) {
                    s += sum[j];
                    m += cnt[j];
                }
                // 状态 1：汇总子节点权和与节点数，权和为 0 则清零
                if (s == 0) {
                    m = 0;
                }
                sum[i] = s;
                cnt[i] = m;
            }
        }
        return cnt[0];
    }
}
