// clang-format off
// ============================================================================
// 3249. 统计好节点的数目 - 方法二：显式栈
// 【算法思路】
// 为避免链状树导致递归栈溢出，使用显式栈模拟后序遍历，栈中元素为 (节点 a, 父节点 fa, 状态 state)。
// 首次访问（state = 0）时先将 (a, fa, 1) 压栈作为离开标记，再将所有子节点以 state = 0 压栈；再次弹出（state = 1）时各子节点子树大小已存于 sz 中，比较是否全相等并累加答案与写回 sz[a]。
// 【图示推演】
// 入栈: (0, -1, 0) -> 弹出转压 (0, -1, 1) 与子节点 (1, 0, 0), (2, 0, 0)
// 子节点先完成离开态 state=1，计算并写入 sz[1], sz[2]
// 最后弹出 (0, -1, 1)，读取 sz[1] 与 sz[2] 判定好节点并写入 sz[0]
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为树的节点数。
// ============================================================================
// clang-format on

class Solution {
    public int countGoodNodes(int[][] edges) {
        int n = edges.length + 1;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        int ans = 0;
        int[] sz = new int[n];
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, -1, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int a = cur[0], fa = cur[1], state = cur[2];
            if (state == 0) {
                // 进入节点时先压入离开标记 state=1，再压入所有子节点
                stk.push(new int[] {a, fa, 1});
                for (int b : g[a]) {
                    if (b != fa) {
                        stk.push(new int[] {b, a, 0});
                    }
                }
            } else {
                int pre = -1, cnt = 1, ok = 1;
                for (int b : g[a]) {
                    if (b != fa) {
                        int curSz = sz[b];
                        cnt += curSz;
                        if (pre < 0) {
                            pre = curSz;
                        // 离开节点时比较各子节点子树大小是否完全一致
                        } else if (pre != curSz) {
                            ok = 0;
                        }
                    }
                }
                ans += ok;
                // 记录当前节点子树大小供父节点后续读取
                sz[a] = cnt;
            }
        }
        return ans;
    }
}
