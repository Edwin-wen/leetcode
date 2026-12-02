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

class TicTacToe {
    private n: number;
    private cnt: number[][];

    constructor(n: number) {
        this.n = n;
        this.cnt = [Array((n << 1) + 2).fill(0), Array((n << 1) + 2).fill(0)];
    }

    move(row: number, col: number, player: number): number {
        const cur = this.cnt[player - 1];
        // 行、列计数各自递增
        cur[row]++;
        cur[this.n + col]++;
        // 落在主对角线上时递增主对角线计数
        if (row === col) {
            cur[this.n << 1]++;
        }
        // 落在副对角线上时递增副对角线计数
        if (row + col === this.n - 1) {
            cur[(this.n << 1) | 1]++;
        }
        // 任一方向集齐 n 个棋子则当前玩家胜出
        if (
            cur[row] === this.n ||
            cur[this.n + col] === this.n ||
            cur[this.n << 1] === this.n ||
            cur[(this.n << 1) | 1] === this.n
        ) {
            return player;
        }
        return 0;
    }
}

/**
 * Your TicTacToe object will be instantiated and called as such:
 * var obj = new TicTacToe(n)
 * var param_1 = obj.move(row,col,player)
 */
