// clang-format off
// ============================================================================
// 2056. 棋盘上有效移动组合的数目 - 方法一：DFS 回溯 + 时空冲突检测
// 【题目描述】
// 有一个 8 x 8 的棋盘，它包含 n 个棋子（棋子包括车，后和象三种）。给你一个长度为 n 的字符串数组 pieces ，其中 pieces[i] 表示第 i 个棋子的类型（车，后或象）。除此以外，还给你一个长度为 n 的二维整数数组 positions ，其中 positions[i] = [r_i, c_i] 表示第 i 个棋子现在在棋盘上的位置为 (r_i, c_i) ，棋盘下标从 1 开始。
//
// 每个棋子的移动中，首先选择移动的 方向 ，然后选择 移动的步数 ，同时你要确保移动过程中棋子不能移到棋盘以外的地方。棋子需按照以下规则移动：
//
// - 车可以 水平或者竖直 从 (r, c) 沿着方向 (r+1, c)，(r-1, c)，(r, c+1) 或者 (r, c-1) 移动。
//
// - 后可以 水平竖直或者斜对角 从 (r, c) 沿着方向 (r+1, c)，(r-1, c)，(r, c+1)，(r, c-1)，(r+1, c+1)，(r+1, c-1)，(r-1, c+1)，(r-1, c-1) 移动。
//
// - 象可以 斜对角 从 (r, c) 沿着方向 (r+1, c+1)，(r+1, c-1)，(r-1, c+1)，(r-1, c-1) 移动。
//
// 你必须同时 移动 棋盘上的每一个棋子。移动组合 包含所有棋子的 移动 。每一秒，每个棋子都沿着它们选择的方向往前移动 一步 ，直到它们到达目标位置。所有棋子从时刻 0 开始移动。如果在某个时刻，两个或者更多棋子占据了同一个格子，那么这个移动组合 不有效 。
//
// 请你返回 有效 移动组合的数目。
//
// 注意：
//
// - 初始时，不会有两个棋子 在 同一个位置 。
//
// - 有可能在一个移动组合中，有棋子不移动。
//
// - 如果两个棋子 直接相邻 且两个棋子下一秒要互相占据对方的位置，可以将它们在同一秒内 交换位置 。
//
// 示例 1:
//
// [图示见题面]
//
// 输入：pieces = ["rook"], positions = [[1,1]]
// 输出：15
// 解释：上图展示了棋子所有可能的移动。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：pieces = ["queen"], positions = [[1,1]]
// 输出：22
// 解释：上图展示了棋子所有可能的移动。
//
// 示例 3:
//
// [图示见题面]
//
// 输入：pieces = ["bishop"], positions = [[4,3]]
// 输出：12
// 解释：上图展示了棋子所有可能的移动。
//
// 示例 4:
//
// [图示见题面]
//
// 输入：pieces = ["rook","rook"], positions = [[1,1],[8,8]]
// 输出：223
// 解释：每个车有 15 种移动，所以总共有 15 * 15 = 225 种移动组合。
// 但是，有两个是不有效的移动组合：
// - 将两个车都移动到 (8, 1) ，会导致它们在同一个格子相遇。
// - 将两个车都移动到 (1, 8) ，会导致它们在同一个格子相遇。
// 所以，总共有 225 - 2 = 223 种有效移动组合。
// 注意，有两种有效的移动组合，分别是一个车在 (1, 8) ，另一个车在 (8, 1) 。
// 即使棋盘状态是相同的，这两个移动组合被视为不同的，因为每个棋子移动操作是不相同的。
//
// 示例 5：
//
// [图示见题面]
//
// 输入：pieces = ["queen","bishop"], positions = [[5,7],[3,4]]
// 输出：281
// 解释：总共有 12 * 24 = 288 种移动组合。
// 但是，有一些不有效的移动组合：
// - 如果后停在 (6, 7) ，它会阻挡象到达 (6, 7) 或者 (7, 8) 。
// - 如果后停在 (5, 6) ，它会阻挡象到达 (5, 6) ，(6, 7) 或者 (7, 8) 。
// - 如果象停在 (5, 2) ，它会阻挡后到达 (5, 2) 或者 (5, 1) 。
// 在 288 个移动组合当中，281 个是有效的。
//
// 提示：
//
// - n == pieces.length
//
// - n == positions.length
//
// - 1 <= n <= 4
//
// - pieces 只包含字符串 "rook" ，"queen" 和 "bishop" 。
//
// - 棋盘上最多只有一个后。
//
// - 1 <= r_i, c_i <= 8
//
// - 每一个 positions[i] 互不相同。
//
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
