// clang-format off
// ============================================================================
// 864. 获取所有钥匙的最短路径 - 方法一：状态压缩 + BFS
// 【算法思路】
// 钥匙数量 k 满足 1 <= k <= 6，可用 k 位二进制掩码 state 表示当前已收集到的钥匙集合，三元组 (i, j, state) 唯一刻画搜索状态。
// 先扫描网格定位起点 「@」 坐标 (si, sj) 并统计总钥匙数 k，将 (si, sj, 0) 入队并标记 vis[si][sj][0] = true。
// BFS 按层向外扩展四个方向：遇墙 「#」 或遇锁但对应二进制位尚未置 1 时跳过；若踩到小写字母钥匙则将其置入新掩码 nxt，未访问过的 (x, y, nxt) 入队。首次出队 state == (1 << k) - 1 时返回步数。
//
// 【图示推演】
// grid = [「@.a..」, 「###.#」, 「b.A.B」], k = 2 (a─>bit0, b─>bit1, 目标 11=3)
// 步 0: (0,0,00) 起点
// 步 2: (0,2,01) 拾得钥匙 「a」
// 步 4: (2,2,01) 持 「a」 通过锁 「A」
// 步 6: (2,0,11) 到达 「b」 拾得全部钥匙 ─> 等价最短步数按层返回
// （注：实际示例 1 从 (0,2) 往左返或绕行，最优 8 步返回）
//
// 【复杂度分析】
// 时间复杂度：O(m * n * 2^k)，网格尺寸 m * n，最多有 2^k 种钥匙组合状态。
// 空间复杂度：O(m * n * 2^k)，用于三维访问数组 vis 与 BFS 队列。
// ============================================================================
// clang-format on

class Solution {
    private int[] dirs = {-1, 0, 1, 0, -1};

    public int shortestPathAllKeys(String[] grid) {
        int m = grid.length, n = grid[0].length();
        int k = 0;
        int si = 0, sj = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                char c = grid[i].charAt(j);
                // 扫描网格获取总钥匙数 k 及起点位置 (si, sj)
                if (Character.isLowerCase(c)) {
                    ++k;
                } else if (c == '@') {
                    si = i;
                    sj = j;
                }
            }
        }
        Deque<int[]> q = new ArrayDeque<>();
        q.offer(new int[] {si, sj, 0});
        boolean[][][] vis = new boolean[m][n][1 << k];
        vis[si][sj][0] = true;
        int ans = 0;
        while (!q.isEmpty()) {
            for (int t = q.size(); t > 0; --t) {
                var p = q.poll();
                int i = p[0], j = p[1], state = p[2];
                // 首次出现 state == (1 << k) - 1 时说明集齐全部钥匙
                if (state == (1 << k) - 1) {
                    return ans;
                }
                for (int h = 0; h < 4; ++h) {
                    int x = i + dirs[h], y = j + dirs[h + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n) {
                        char c = grid[x].charAt(y);
                        // 跳过墙壁或当前持有钥匙尚未能打开的大写字母锁
                        if (c == '#'
                            || (Character.isUpperCase(c) && ((state >> (c - 'A')) & 1) == 0)) {
                            continue;
                        }
                        int nxt = state;
                        // 拾取小写字母钥匙并点亮状态掩码对应位
                        if (Character.isLowerCase(c)) {
                            nxt |= 1 << (c - 'a');
                        }
                        if (!vis[x][y][nxt]) {
                            vis[x][y][nxt] = true;
                            q.offer(new int[] {x, y, nxt});
                        }
                    }
                }
            }
            ++ans;
        }
        return -1;
    }
}