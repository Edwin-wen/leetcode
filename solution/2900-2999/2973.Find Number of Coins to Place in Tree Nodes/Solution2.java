// clang-format off
// ============================================================================
// 2973. 树中每个节点放置的金币数目 - 方法二：显式栈 + 排序
//
// 【算法思路】
// 核心思想与方法一相同：每个子树只需向上传递最小的 2 个和最大的 3 个开销（最多 5 个），即可算出最大三数乘积。
// 为避免树退化为长链时递归深度达到 2*10^4 导致栈溢出，改用显式栈模拟后序遍历，栈帧记录 (节点 a, 父节点 fa, 状态 state)。
// state == 0 时先压入退出标记 (a, fa, 1) 再压入各子节点 (b, a, 0)；state == 1 时子节点结果 sub[b] 均已就绪，合并排序、更新 ans[a] 并截断为最多 5 个元素存入 sub[a]。
//
// 【图示推演】
// 以链 0-1-2 为例，栈操作流程：
//   弹出 (0,-1,0) -> 压入 (0,-1,1), (1,0,0)
//   弹出 (1,0,0)  -> 压入 (1,0,1),  (2,1,0)
//   弹出 (2,1,0)  -> 压入 (2,1,1) -> 弹出 (2,1,1) 计算 sub[2]
//   依次弹出 (1,0,1) 合并 sub[2] -> 弹出 (0,-1,1) 合并 sub[1] 并计算 ans[0]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个节点入栈出栈常数次，合并截断总开销 O(n log n)。
// 空间复杂度：O(n)，存储邻接表、显式栈与各节点截断后的开销列表 sub。
// ============================================================================
// clang-format on

class Solution {
    public long[] placedCoins(int[][] edges, int[] cost) {
        int n = cost.length;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (int[] e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        long[] ans = new long[n];
        Arrays.fill(ans, 1);
        List<Integer>[] sub = new List[n];
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, -1, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int a = cur[0], fa = cur[1], state = cur[2];
            // 首次访问先压入后序处理帧 state=1，再将子节点入栈
            if (state == 0) {
                stk.push(new int[] {a, fa, 1});
                for (int b : g[a]) {
                    if (b != fa) {
                        stk.push(new int[] {b, a, 0});
                    }
                }
            } else {
                List<Integer> res = new ArrayList<>();
                res.add(cost[a]);
                for (int b : g[a]) {
                    if (b != fa) {
                        res.addAll(sub[b]);
                    }
                }
                Collections.sort(res);
                int m = res.size();
                if (m >= 3) {
                    // 子节点结果就绪后合并排序，计算最大三数乘积更新 ans[a]
                    long x = (long) res.get(m - 1) * res.get(m - 2) * res.get(m - 3);
                    long y = (long) res.get(0) * res.get(1) * res.get(m - 1);
                    ans[a] = Math.max(0, Math.max(x, y));
                }
                if (m > 5) {
                    // 截断保留最小 2 个与最大 3 个开销存入 sub[a]
                    res = new ArrayList<>(List.of(
                        res.get(0), res.get(1), res.get(m - 3), res.get(m - 2), res.get(m - 1)));
                }
                sub[a] = res;
            }
        }
        return ans;
    }
}
