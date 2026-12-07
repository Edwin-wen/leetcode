// clang-format off
// ============================================================================
// 2049. 统计最高分的节点数目 - 方法二：显式栈
// 【题目描述】
// 给你一棵根节点为 0 的 二叉树 ，它总共有 n 个节点，节点编号为 0 到 n - 1 。同时给你一个下标从 0 开始的整数数组 parents 表示这棵树，其中 parents[i] 是节点 i 的父节点。由于节点 0 是根，所以 parents[0] == -1 。
//
// 一个子树的 大小 为这个子树内节点的数目。每个节点都有一个与之关联的 分数 。求出某个节点分数的方法是，将这个节点和与它相连的边全部 删除 ，剩余部分是若干个 非空 子树，这个节点的 分数 为所有这些子树 大小的乘积 。
//
// 请你返回有 最高得分 节点的 数目 。
//
// 示例 1:
//
// [图示见题面]
//
// 输入：parents = [-1,2,0,2,0]
// 输出：3
// 解释：
// - 节点 0 的分数为：3 * 1 = 3
// - 节点 1 的分数为：4 = 4
// - 节点 2 的分数为：1 * 1 * 2 = 2
// - 节点 3 的分数为：4 = 4
// - 节点 4 的分数为：4 = 4
// 最高得分为 4 ，有三个节点得分为 4 （分别是节点 1，3 和 4 ）。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：parents = [-1,2,0]
// 输出：2
// 解释：
// - 节点 0 的分数为：2 = 2
// - 节点 1 的分数为：2 = 2
// - 节点 2 的分数为：1 * 1 = 1
// 最高分数为 2 ，有两个节点分数为 2 （分别为节点 0 和 1 ）。
//
// 提示：
//
// - n == parents.length
//
// - 2 <= n <= 10^5
//
// - parents[0] == -1
//
// - 对于 i != 0 ，有 0 <= parents[i] <= n - 1
//
// - parents 表示一棵二叉树。
//
// 【算法思路】
// 当树退化为长度为 10^5 的链时，递归 DFS 可能触发栈溢出。使用显式栈模拟后序遍历可彻底避免递归深度限制。
// 栈中状态为 (i, fa, state)：首次弹出 state=0 时压入离开标记 (i, fa, 1) 及所有子节点 (j, i, 0)；再次弹出 state=1 时所有子节点子树大小 sz[j] 已就绪，据此累乘计算 score 与 sz[i] 并更新最高分计数。
// 【图示推演】
// 示例：parents = [-1, 2, 0]（链 0 -> 2 -> 1，n = 3）
//   出栈顺序（后序离开态 state=1）：1 -> 2 -> 0
//   离开 1：sz[1]=1, 上方块 3-1=2 -> score=2 (mx=2, ans=1)
//   离开 2：sz[2]=2, 孩子 1(1), 上方块 3-2=1 -> score=1
//   离开 0：sz[0]=3, 孩子 2(2) -> score=2 (mx=2, ans=2)
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈出栈各两次。
// 空间复杂度：O(n)，用于存储邻接表、子树大小数组与显式栈。
// ============================================================================
// clang-format on

class Solution {
    public int countHighestScoreNodes(int[] parents) {
        int n = parents.length;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int i = 1; i < n; ++i) {
            g[parents[i]].add(i);
        }
        int ans = 0;
        long mx = 0;
        int[] sz = new int[n];
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, -1, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int i = cur[0], fa = cur[1], state = cur[2];
            if (state == 0) {
                // 压入离开态 state=1 后压入子节点，保证子节点先于父节点结算
                stk.push(new int[] {i, fa, 1});
                for (int j : g[i]) {
                    if (j != fa) {
                        stk.push(new int[] {j, i, 0});
                    }
                }
            } else {
                int cnt = 1;
                long score = 1;
                for (int j : g[i]) {
                    if (j != fa) {
                        // 离开态结算：读取已算好的孩子子树大小 sz[j] 计算分数
                        int t = sz[j];
                        cnt += t;
                        score *= t;
                    }
                }
                // 累乘上方连通块大小 n - cnt 并更新最高分计数
                if (n - cnt > 0) {
                    score *= n - cnt;
                }
                if (mx < score) {
                    mx = score;
                    ans = 1;
                } else if (mx == score) {
                    ++ans;
                }
                sz[i] = cnt;
            }
        }
        return ans;
    }
}
