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
