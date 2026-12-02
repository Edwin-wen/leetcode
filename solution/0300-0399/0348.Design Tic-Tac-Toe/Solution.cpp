// clang-format off
// ============================================================================
// 348. 设计井字棋 - 方法一：行/列/对角线计数
//
// 【算法思路】
// 在 n x n 棋盘上，每次落子只需检查当前玩家是否凑齐了某一行、某一列或两条对角线之一共 n 个棋子。
// 为每位玩家各维护一个长度为 2n + 2 的计数数组：下标 0..n-1 记录各行棋子数，n..2n-1 记录各列棋子数，2n 记录主对角线（row == col），2n + 1 记录副对角线（row + col == n - 1）。
// 每次 move(row, col, player) 只需将对应最多 4 个槽位计数加 1，并检查是否任一槽位达到 n，即可在 O(1) 时间内判定胜负。
//
// 【图示推演】
// 以 n = 3 玩家 1 依次落子 (0,0)、(2,2)、(1,1) 为例（槽位 0..2 为行，3..5 为列，6 为主对角线，7 为副对角线）：
//   move(0,0,1): cur[0]=1, cur[3]=1, cur[6]=1
//   move(2,2,1): cur[2]=1, cur[5]=1, cur[6]=2
//   move(1,1,1): cur[1]=1, cur[4]=1, cur[6]=3 == n -> 玩家 1 获胜
//
// 【复杂度分析】
// 时间复杂度：每次 move() 为 O(1)。
// 空间复杂度：O(n)，两位玩家各维护长度为 2n + 2 的计数表。
// ============================================================================
// clang-format on

class TicTacToe {
private:
    int n;
    vector<vector<int>> cnt;

public:
    TicTacToe(int n)
        : n(n)
        , cnt(2, vector<int>((n << 1) + 2, 0)) {
    }

    int move(int row, int col, int player) {
        vector<int>& cur = cnt[player - 1];
        // 累加该玩家在行 row 与列 col 上的棋子计数
        ++cur[row];
        ++cur[n + col];
        // 若落在主对角线，更新槽位 2n
        if (row == col) {
            ++cur[n << 1];
        }
        // 若落在副对角线，更新槽位 2n + 1
        if (row + col == n - 1) {
            ++cur[n << 1 | 1];
        }
        // 任一涉及方向凑齐 n 个棋子即判胜
        if (cur[row] == n || cur[n + col] == n || cur[n << 1] == n || cur[n << 1 | 1] == n) {
            return player;
        }
        return 0;
    }
};

/**
 * Your TicTacToe object will be instantiated and called as such:
 * TicTacToe* obj = new TicTacToe(n);
 * int param_1 = obj->move(row,col,player);
 */