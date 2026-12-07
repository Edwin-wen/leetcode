// clang-format off
// ============================================================================
// 3812. 翻转树上最少边 - 方法二：显式栈
// 【题目描述】
// 给你一棵包含 n 个节点的 无向树，节点编号从 0 到 n - 1。该树由长度为 n - 1 的二维整数数组 edges 表示，其中 edges[i] = [a_i, b_i] 表示树中节点 a_i 和 b_i 之间存在一条边。
//
// 另外给你两个长度为 n 的 二进制 字符串 start 和 target。对于每个节点 x，start[x] 是其初始颜色，而 target[x] 是其目标颜色。
//
// 在一次操作中，你可以选择下标为 i 的一条边并 翻转 它的两个端点。也就是说，如果这条边是 [u, v]，那么节点 u 和 v 的颜色 各自 从 '0' 变为 '1'，或者从 '1' 变为 '0'。
//
// 返回一个边下标数组，执行这些边对应的操作可以将 start 转换为 target。在所有有效序列中找出 长度最短 的序列，以 升序 返回边下标。
//
// 如果无法将 start 转换为 target，则返回一个仅包含单个元素 -1 的数组。
//
// 示例 1：
//
// [图示见题面]
//
// 输入： n = 3, edges = [[0,1],[1,2]], start = "010", target = "100"
//
// 输出： [0]
//
// 解释：
//
// 翻转下标为 0 的边，这会改变节点 0 和 1 的颜色。
//
// 字符串从 "010" 变为 "100"，与目标匹配。
//
// 示例 2：
//
// [图示见题面]
//
// 输入： n = 7, edges = [[0,1],[1,2],[2,3],[3,4],[3,5],[1,6]], start = "0011000", target = "0010001"
//
// 输出： [1,2,5]
//
// 解释：
//
// - 翻转下标为 1 的边，改变节点 1 和 2 的颜色。
//
// - 翻转下标为 2 的边，改变节点 2 和 3 的颜色。
//
// - 翻转下标为 5 的边，改变节点 1 和 6 的颜色。
//
// 执行这些操作后，结果字符串变为 "0010001"，与目标匹配。
//
// 示例 3：
//
// [图示见题面]
//
// 输入： n = 2, edges = [[0,1]], start = "00", target = "01"
//
// 输出： [-1]
//
// 解释：
//
// 不存在可以将 "00" 转换为 "01" 的边翻转序列。因此，我们返回 [-1]。
//
// 提示：
//
// - 2 <= n == start.length == target.length <= 10^5
//
// - edges.length == n - 1
//
// - edges[i] = [a_i, b_i]
//
// - 0 <= a_i, b_i < n
//
// - start[i] 是 '0' 或 '1'。
//
// - target[i] 是 '0' 或 '1'。
//
// - 输入数据保证 edges 构成一棵有效的树。
//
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
    public List<Integer> minimumFlips(int n, int[][] edges, String start, String target) {
        List<int[]>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int i = 0; i < n - 1; ++i) {
            int a = edges[i][0], b = edges[i][1];
            g[a].add(new int[] {b, i});
            g[b].add(new int[] {a, i});
        }
        List<Integer> ans = new ArrayList<>();
        boolean[] need = new boolean[n];
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, -1, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int a = cur[0], fa = cur[1], state = cur[2];
            if (state == 0) {
                // 进入节点时先压回离开标记，再压入所有子节点
                stk.push(new int[] {a, fa, 1});
                for (var e : g[a]) {
                    int b = e[0];
                    if (b != fa) {
                        stk.push(new int[] {b, a, 0});
                    }
                }
            } else {
                boolean rev = start.charAt(a) != target.charAt(a);
                for (var e : g[a]) {
                    int b = e[0], i = e[1];
                    // 后序离开时根据子节点 need[b] 决定是否翻转边 i 并更新 rev
                    if (b != fa && need[b]) {
                        ans.add(i);
                        rev = !rev;
                    }
                }
                need[a] = rev;
            }
        }
        // 根节点仍需翻转时返回 [-1]
        if (need[0]) {
            return List.of(-1);
        }
        Collections.sort(ans);
        return ans;
    }
}
