// clang-format off
// ============================================================================
// 2056. 棋盘上有效移动组合的数目 - 方法一：DFS 回溯 + 时空冲突检测
// 【算法思路】
// 棋子数 n <= 4 且棋盘为 8x8，按棋子编号 0..n-1 依次 DFS 枚举每个棋子的「停留原地」或「选定方向与步数」方案。
// 用 dist[i][x][y] 记录第 i 个棋子经过 (x, y) 的时刻，end[i] 记录其终点及到达时刻：每步向前移动前用 checkPass 校验无同时同格且未撞上已停住的棋子；尝试停步前用 checkStop 校验此前所有棋子均不会在 >= t 时刻经过或停留于该格。
// 【图示推演】
// DFS(i) 安排第 i 个棋子：
//   1) 尝试原地不动 (x, y, t=0)：若 checkStop 通过 -> 递归 DFS(i+1)
//   2) 枚举该棋子合法方向 (dx, dy)，步数 nt = 1, 2, ...：
//      - 若越界或 checkPass 失败 -> 终止该方向
//      - 记录 dist[i][nx][ny]=nt, end[i]=(nx,ny,nt)，若 checkStop 通过 -> 递归 DFS(i+1)
// 【复杂度分析】
// 时间复杂度：O((8 * 7)^n) 级别（实际受冲突剪枝远小于上界），其中 n <= 4。
// 空间复杂度：O(n * 8^2)，用于存储各棋子的时空轨迹数组 dist 与终点 end。
// ============================================================================
// clang-format on

class Solution {
public:
    int countCombinations(vector<string>& pieces, vector<vector<int>>& positions) {
        int n = pieces.size();
        const int m = 9;
        int ans = 0;

        vector<vector<vector<int>>> dist(n, vector<vector<int>>(m, vector<int>(m, -1)));
        vector<vector<int>> end(n, vector<int>(3));

        const int rookDirs[4][2] = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        const int bishopDirs[4][2] = {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
        const int queenDirs[8][2] = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

        auto resetDist = [&](int i) {
            for (int j = 0; j < m; j++) {
                for (int k = 0; k < m; k++) {
                    dist[i][j][k] = -1;
                }
            }
        };

        auto checkStop = [&](int i, int x, int y, int t) -> bool {
            for (int j = 0; j < i; j++) {
                // 停步检测：此前棋子不能在 >= t 时刻经过或停留在当前格 (x, y)
                if (dist[j][x][y] >= t) {
                    return false;
                }
            }
            return true;
        };

        auto checkPass = [&](int i, int x, int y, int t) -> bool {
            for (int j = 0; j < i; j++) {
                // 途经检测：不能与此前棋子同时到达 (x, y)，也不能撞上已停在 (x, y) 的棋子
                if (dist[j][x][y] == t) {
                    return false;
                }
                if (end[j][0] == x && end[j][1] == y && end[j][2] <= t) {
                    return false;
                }
            }
            return true;
        };

        auto isValid = [&](int x, int y) -> bool {
            return x >= 1 && x < m && y >= 1 && y < m;
        };

        auto getDirs = [&](const string& piece) -> const int(*)[2] {
            char c = piece[0];
            if (c == 'r') {
                return rookDirs;
            }
            if (c == 'b') {
                return bishopDirs;
            }
            return queenDirs;
        };

        auto dfs = [&](this auto&& dfs, int i) -> void {
            if (i >= n) {
                ans++;
                return;
            }

            int x = positions[i][0], y = positions[i][1];
            resetDist(i);
            dist[i][x][y] = 0;
            end[i] = {x, y, 0};

            if (checkStop(i, x, y, 0)) {
                dfs(i + 1);
            }

            const int(*dirs)[2] = getDirs(pieces[i]);
            int dirsSize = (pieces[i][0] == 'q') ? 8 : 4;

            for (int d = 0; d < dirsSize; d++) {
                resetDist(i);
                dist[i][x][y] = 0;
                int nx = x + dirs[d][0], ny = y + dirs[d][1], nt = 1;

                // 沿当前方向逐步推进，每合法到达一格即尝试在此停步并递归下一个棋子
                while (isValid(nx, ny) && checkPass(i, nx, ny, nt)) {
                    dist[i][nx][ny] = nt;
                    end[i] = {nx, ny, nt};
                    if (checkStop(i, nx, ny, nt)) {
                        dfs(i + 1);
                    }
                    nx += dirs[d][0];
                    ny += dirs[d][1];
                    nt++;
                }
            }
        };

        dfs(0);
        return ans;
    }
};
