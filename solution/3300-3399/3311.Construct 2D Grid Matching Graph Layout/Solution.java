// clang-format off
// ============================================================================
// 3311. 构造符合图结构的二维矩阵 - 方法一：按度数构造首行 + 逐行递推
// 【题目描述】
// 给你一个二维整数数组 edges ，它表示一棵 n 个节点的 无向 图，其中 edges[i] = [u_i, v_i] 表示节点 u_i 和 v_i 之间有一条边。
//
// 请你构造一个二维矩阵，满足以下条件：
//
// - 矩阵中每个格子 一一对应 图中 0 到 n - 1 的所有节点。
//
// - 矩阵中两个格子相邻（横 的或者 竖 的）当且仅当 它们对应的节点在 edges 中有边连接。
//
// 题目保证 edges 可以构造一个满足上述条件的二维矩阵。
//
// 请你返回一个符合上述要求的二维整数数组，如果存在多种答案，返回任意一个。
//
// 示例 1：
//
// 输入：n = 4, edges = [[0,1],[0,2],[1,3],[2,3]]
//
// 输出：[[3,1],[2,0]]
//
// 解释：
//
// [图示见题面]
//
// 示例 2：
//
// 输入：n = 5, edges = [[0,1],[1,3],[2,3],[2,4]]
//
// 输出：[[4,2,3,1,0]]
//
// 解释：
//
// [图示见题面]
//
// 示例 3：
//
// 输入：n = 9, edges = [[0,1],[0,4],[0,5],[1,7],[2,3],[2,4],[2,5],[3,6],[4,6],[4,7],[6,8],[7,8]]
//
// 输出：[[8,6,3],[7,4,2],[1,0,5]]
//
// 解释：
//
// [图示见题面]
//
// 提示：
//
// - 2 <= n <= 5 * 10^4
//
// - 1 <= edges.length <= 10^5
//
// - edges[i] = [u_i, v_i]
//
// - 0 <= u_i < v_i < n
//
// - 图中的边互不相同。
//
// - 输入保证 edges 可以形成一个符合上述条件的二维矩阵。
//
// 【算法思路】
// 网格图中每个节点的度数直接刻画了其位置：度为 1 必为单列/单行网格的端点；若无度为 1 且无度为 4，则是两列（或两行）网格，两个相邻的度为 2 节点构成首行；否则存在内部 4 度点，从一个 2 度角出发沿度数 < 4 的边界点走到下一个 2 度角即得首行。
// 确定首行 row 后，后续每一行中每个格子正下方的节点恰好是上一行对应节点尚未访问过的唯一邻居，因此标记当前行已访问并逐行向下推导，即可在 O(n) 时间内构造出完整矩阵。
// 【图示推演】
// n = 9 (3x3 网格): 度为 2 的角点有 4 个，度为 3 的边点有 4 个，度为 4 的中心点有 1 个
// 构造首行: 从某 2 度角 8 出发 -> 沿度 < 4 的边走到 6 (度3) -> 到达另一 2 度角 3 => row = [8, 6, 3]
// 第 2 行: 分别取 8, 6, 3 未访问的唯一邻居 -> [7, 4, 2]
// 第 3 行: 分别取 7, 4, 2 未访问的唯一邻居 -> [1, 0, 5]
// 【复杂度分析】
// 时间复杂度：O(n)，网格图边数小于 2n，建图与逐行构造均为线性。
// 空间复杂度：O(n)，用于存储邻接表、访问标记和结果矩阵。
// ============================================================================
// clang-format on

class Solution {
    public int[][] constructGridLayout(int n, int[][] edges) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int[] e : edges) {
            int u = e[0], v = e[1];
            g[u].add(v);
            g[v].add(u);
        }

        int[] deg = new int[5];
        Arrays.fill(deg, -1);

        // 记录每种度数对应的代表节点以判断网格类型
        for (int x = 0; x < n; x++) {
            deg[g[x].size()] = x;
        }

        List<Integer> row = new ArrayList<>();
        // 分 1 列、2 列和 >=3 列三种情况构造第一行
        if (deg[1] != -1) {
            row.add(deg[1]);
        } else if (deg[4] == -1) {
            int x = deg[2];
            for (int y : g[x]) {
                if (g[y].size() == 2) {
                    row.add(x);
                    row.add(y);
                    break;
                }
            }
        } else {
            int x = deg[2];
            row.add(x);
            int pre = x;
            x = g[x].get(0);
            while (g[x].size() > 2) {
                row.add(x);
                for (int y : g[x]) {
                    if (y != pre && g[y].size() < 4) {
                        pre = x;
                        x = y;
                        break;
                    }
                }
            }
            row.add(x);
        }

        List<List<Integer>> res = new ArrayList<>();
        res.add(new ArrayList<>(row));

        boolean[] vis = new boolean[n];
        int rowSize = row.size();
        // 标记当前行已访问，取每个节点未访问邻居组成下一行
        for (int i = 0; i < n / rowSize - 1; i++) {
            for (int x : row) {
                vis[x] = true;
            }
            List<Integer> nxt = new ArrayList<>();
            for (int x : row) {
                for (int y : g[x]) {
                    if (!vis[y]) {
                        nxt.add(y);
                        break;
                    }
                }
            }
            res.add(new ArrayList<>(nxt));
            row = nxt;
        }

        int[][] ans = new int[res.size()][rowSize];
        for (int i = 0; i < res.size(); i++) {
            for (int j = 0; j < rowSize; j++) {
                ans[i][j] = res.get(i).get(j);
            }
        }
        return ans;
    }
}
