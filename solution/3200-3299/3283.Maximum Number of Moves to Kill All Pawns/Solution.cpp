// clang-format off
// ============================================================================
// 3283. 吃掉所有兵需要的最多移动次数 - 方法一：BFS + 状态压缩 + 记忆化搜索
// 【题目描述】
// 给你一个 50 x 50 的国际象棋棋盘，棋盘上有 一个 马和一些兵。给你两个整数 kx 和 ky ，其中 (kx, ky) 表示马所在的位置，同时还有一个二维数组 positions ，其中 positions[i] = [x_i, y_i] 表示第 i 个兵在棋盘上的位置。
//
// Alice 和 Bob 玩一个回合制游戏，Alice 先手。玩家的一次操作中，可以执行以下操作：
//
// - 玩家选择一个仍然在棋盘上的兵，然后移动马，通过 最少 的 步数 吃掉这个兵。注意 ，玩家可以选择 任意 一个兵，不一定 要选择从马的位置出发 最少 移动步数的兵。
//
// - 在马吃兵的过程中，马 可能 会经过一些其他兵的位置，但这些兵 不会 被吃掉。只有 选中的兵在这个回合中被吃掉。
//
// Alice 的目标是 最大化 两名玩家的 总 移动次数，直到棋盘上不再存在兵，而 Bob 的目标是 最小化 总移动次数。
//
// 假设两名玩家都采用 最优 策略，请你返回可以达到的 最大 总移动次数。
//
// 在一次 移动 中，如下图所示，马有 8 个可以移动到的位置，每个移动位置都是沿着坐标轴的一个方向前进 2 格，然后沿着垂直的方向前进 1 格。
//
// [图示见题面]
//
// 示例 1：
//
// 输入：kx = 1, ky = 1, positions = [[0,0]]
//
// 输出：4
//
// 解释：
//
// [图示见题面]
//
// 马需要移动 4 步吃掉 (0, 0) 处的兵。
//
// 示例 2：
//
// 输入：kx = 0, ky = 2, positions = [[1,1],[2,2],[3,3]]
//
// 输出：8
//
// 解释：
//
// [图示见题面]
//
// - Alice 选择 (2, 2) 处的兵，移动马吃掉它需要 2 步：(0, 2) -> (1, 4) -> (2, 2) 。
//
// - Bob 选择 (3, 3) 处的兵，移动马吃掉它需要 2 步：(2, 2) -> (4, 1) -> (3, 3) 。
//
// - Alice 选择 (1, 1) 处的兵，移动马吃掉它需要 4 步：(3, 3) -> (4, 1) -> (2, 2) -> (0, 3) -> (1, 1) 。
//
// 示例 3：
//
// 输入：kx = 0, ky = 0, positions = [[1,2],[2,4]]
//
// 输出：3
//
// 解释：
//
// - Alice 选择 (2, 4) 处的兵，移动马吃掉它需要 2 步：(0, 0) -> (1, 2) -> (2, 4) 。注意，(1, 2) 处的兵不会被吃掉。
//
// - Bob 选择 (1, 2) 处的兵，移动马吃掉它需要 1 步：(2, 4) -> (1, 2) 。
//
// 提示：
//
// - 0 <= kx, ky <= 49
//
// - 1 <= positions.length <= 15
//
// - positions[i].length == 2
//
// - 0 <= positions[i][0], positions[i][1] <= 49
//
// - positions[i] 两两互不相同。
//
// - 输入保证对于所有 0 <= i < positions.length ，都有 positions[i] != [kx, ky] 。
//
// 【算法思路】
// 棋盘大小为 50x50，兵数 n <= 15。首先分别以每个兵和马的初始位置为起点做一次 BFS，预处理出点 i 到棋盘任意格 (x, y) 的马步最短距离 dist[i][x][y]。
// 随后用状态压缩博弈记忆化搜索 dfs(last, state, k)：last 表示马当前所在点编号（0..n-1 为兵，n 为起点），state 为剩余兵的位掩码，k 表示当前回合（1 为 Alice 取最大值，0 为 Bob 取最小值），枚举下一个要吃的兵进行转移。
// 【图示推演】
// 示例: kx=0, ky=2, positions=[[1,1],[2,2],[3,3]] (n=3)
// 1. BFS 预处理 dist[0..3][50][50]
// 2. 博弈搜索入口: dfs(last=3, state=111, k=1(Alice))
//    Alice 选兵1(2,2) 步数2 -> dfs(1, 101, 0(Bob))
//    Bob 选兵0或兵2(各2步) -> Alice 吃最后一个(4步) -> 2+2+4=8
// 【复杂度分析】
// 时间复杂度 O(n * m^2 + n^2 * 2^n)，空间复杂度 O(n * m^2 + n * 2^n)，其中 m = 50 为棋盘边长，n 为兵数。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxMoves(int kx, int ky, vector<vector<int>>& positions) {
        int n = positions.size();
        const int m = 50;
        const int dx[8] = {1, 1, 2, 2, -1, -1, -2, -2};
        const int dy[8] = {2, -2, 1, -1, 2, -2, 1, -1};
        // dist[i][x][y] 记录起点/第 i 个兵到 (x, y) 的马步最短距离
        int dist[n + 1][m][m];
        memset(dist, -1, sizeof(dist));
        for (int i = 0; i <= n; ++i) {
            int x = (i < n) ? positions[i][0] : kx;
            int y = (i < n) ? positions[i][1] : ky;
            queue<pair<int, int>> q;
            q.push({x, y});
            dist[i][x][y] = 0;
            // 按层 BFS 扩展马的 8 个跳跃方向，计算最短步数
            for (int step = 1; !q.empty(); ++step) {
                for (int k = q.size(); k > 0; --k) {
                    auto [x1, y1] = q.front();
                    q.pop();
                    for (int j = 0; j < 8; ++j) {
                        int x2 = x1 + dx[j], y2 = y1 + dy[j];
                        if (x2 >= 0 && x2 < m && y2 >= 0 && y2 < m && dist[i][x2][y2] == -1) {
                            dist[i][x2][y2] = step;
                            q.push({x2, y2});
                        }
                    }
                }
            }
        }

        int f[n + 1][1 << n][2];
        memset(f, -1, sizeof(f));
        // 记忆化博弈搜索：last 为当前位置，state 为剩余兵掩码，k=1 为 Alice
        auto dfs = [&](this auto&& dfs, int last, int state, int k) -> int {
            if (state == 0) {
                return 0;
            }
            if (f[last][state][k] != -1) {
                return f[last][state][k];
            }
            int res = (k == 1) ? 0 : INT_MAX;

            for (int i = 0; i < positions.size(); ++i) {
                int x = positions[i][0], y = positions[i][1];
                if ((state >> i) & 1) {
                    // 枚举吃掉第 i 个兵后的子状态总步数
                    int t = dfs(i, state ^ (1 << i), k ^ 1) + dist[last][x][y];
                    if (k == 1) {
                        // Alice 回合最大化总步数，Bob 回合最小化总步数
                        res = max(res, t);
                    } else {
                        res = min(res, t);
                    }
                }
            }
            return f[last][state][k] = res;
        };
        return dfs(n, (1 << n) - 1, 1);
    }
};
