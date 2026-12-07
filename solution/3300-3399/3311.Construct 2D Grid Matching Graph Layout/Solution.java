// clang-format off
// ============================================================================
// 3311. 构造符合图结构的二维矩阵 - 方法一：按度数构造首行 + 逐行递推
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
