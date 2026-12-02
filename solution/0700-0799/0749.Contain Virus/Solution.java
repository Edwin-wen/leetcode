// clang-format off
// ============================================================================
// 749. 隔离病毒 - 方法一：多轮 DFS 连通块分析 + 模拟扩散
//
// 【算法思路】
// 按天模拟病毒扩散与围墙隔离过程，用网格状态区分：0 未感染、1 活跃感染、-1 已被防火墙永久隔离。
// 每一天执行以下步骤：
// 1. 通过 DFS 找出所有活跃病毒（值为 1）连通块 areas[t]，同时统计隔离该连通块所需的防火墙数 c[t]（即面向值为 0 邻格的共享边数），以及该块下一晚将感染的去重未感染格子集合 boundaries[t]。
// 2. 若不存在活跃连通块则结束；否则找出 boundaries[idx].size() 最大（威胁最大）的连通块 idx，将 c[idx] 累加到总墙数 ans，并把该连通块格子标记为 -1（已隔离）。
// 3. 其余未被隔离的活跃连通块向四周值为 0 的相邻格子扩散一圈（置为 1），随后进入下一天。
//
// 【图示推演】
// 示例 2: grid = [[1,1,1],[1,0,1],[1,1,1]]
// 第 1 天: 仅 1 个环状活跃连通块，面向中心 0 有 4 条共享边 (c[0]=4, boundaries={(1,1)})
// 选该唯一连通块封墙: ans += 4, 全部 1 改为 -1
// 第 2 天: 无活跃病毒连通块 -> 循环终止，返回 4
//
// 【复杂度分析】
// 时间复杂度 O(m * n * (m + n))（最多进行 O(m + n) 轮模拟，每轮全图遍历复杂度 O(mn)），空间复杂度 O(mn)。
// ============================================================================
// clang-format on

class Solution {
    private static final int[] DIRS = {-1, 0, 1, 0, -1};
    private List<Integer> c = new ArrayList<>();
    private List<List<Integer>> areas = new ArrayList<>();
    private List<Set<Integer>> boundaries = new ArrayList<>();
    private int[][] infected;
    private boolean[][] vis;
    private int m;
    private int n;

    public int containVirus(int[][] isInfected) {
        infected = isInfected;
        m = infected.length;
        n = infected[0].length;
        vis = new boolean[m][n];
        int ans = 0;
        while (true) {
            for (boolean[] row : vis) {
                Arrays.fill(row, false);
            }
            c.clear();
            areas.clear();
            boundaries.clear();
            for (int i = 0; i < m; ++i) {
                for (int j = 0; j < n; ++j) {
                    // 遍历网格对每个未访问活跃病毒连通块运行 DFS
                    if (infected[i][j] == 1 && !vis[i][j]) {
                        c.add(0);
                        areas.add(new ArrayList<>());
                        boundaries.add(new HashSet<>());
                        dfs(i, j);
                    }
                }
            }
            if (areas.isEmpty()) {
                break;
            }
            // 挑选边界威胁最大的连通块 idx，加上所需防火墙数 c[idx]
            int idx = max(boundaries);
            ans += c.get(idx);
            for (int t = 0; t < areas.size(); ++t) {
                if (t == idx) {
                    for (int v : areas.get(t)) {
                        int i = v / n, j = v % n;
                        // 把最危险连通块标记为 -1 永久隔离，其余区域继续向外扩散一圈
                        infected[i][j] = -1;
                    }
                } else {
                    for (int v : areas.get(t)) {
                        int i = v / n, j = v % n;
                        for (int k = 0; k < 4; ++k) {
                            int x = i + DIRS[k], y = j + DIRS[k + 1];
                            if (x >= 0 && x < m && y >= 0 && y < n && infected[x][y] == 0) {
                                infected[x][y] = 1;
                            }
                        }
                    }
                }
            }
        }
        return ans;
    }

    private int max(List<Set<Integer>> boundaries) {
        int idx = 0;
        int mx = boundaries.get(0).size();
        for (int i = 1; i < boundaries.size(); ++i) {
            int t = boundaries.get(i).size();
            if (mx < t) {
                mx = t;
                idx = i;
            }
        }
        return idx;
    }

    private void dfs(int i, int j) {
        vis[i][j] = true;
        int idx = areas.size() - 1;
        areas.get(idx).add(i * n + j);
        for (int k = 0; k < 4; ++k) {
            int x = i + DIRS[k], y = j + DIRS[k + 1];
            if (x >= 0 && x < m && y >= 0 && y < n) {
                if (infected[x][y] == 1 && !vis[x][y]) {
                    dfs(x, y);
                // 邻接未感染格时累计共享边防火墙数并记录去重后的威胁单元格
                } else if (infected[x][y] == 0) {
                    c.set(idx, c.get(idx) + 1);
                    boundaries.get(idx).add(x * n + y);
                }
            }
        }
    }
}