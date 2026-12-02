// clang-format off
// ============================================================================
// 909. 蛇梯棋 - 方法一：BFS
//
// 【算法思路】
// 1. 将棋盘编号 1..n^2 视为无权图节点，每次掷骰可从当前编号 x 尝试走到 y ∈ [x+1, min(x+6, n^2)]，求到达 n^2 的最少掷骰次数即无权图最短路，使用 BFS 求解。
// 2. 编号 y 到二维坐标 (i, j) 的蛇形映射：先求自底向上的行号 i = (y-1)/n 与列偏移 j = (y-1)%n；若 i 为奇数行则列翻转 j = n-1-j；最后行翻转 i = n-1-i。
// 3. 若 board[i][j] != -1，则必须传送到 z = board[i][j]（否则 z = y）；使用 vis 避免重复入队，首次出队 n^2 时的层数即为最少步数。
//
// 【图示推演】
// 以 2x2 棋盘 board = [[-1, 4], [-1, 3]] 为例（编号：底行 1->2，顶行 4<-3）：
//   第 0 层：q = [1]
//   第 1 层：x=1 掷骰可达 y=2(梯子->3), y=3(无->3), y=4(无->4) -> q = [3, 4]
//   第 2 层：出队 4 == n^2，返回最少步数 1（或同层检出）。
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，每个编号最多入队一次，每次最多枚举 6 个后继。
// - 空间复杂度：O(n^2)，队列与访问标记数组 vis 的大小均为 O(n^2)。
// ============================================================================
// clang-format on

class Solution {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(1);
        int m = n * n;
        boolean[] vis = new boolean[m + 1];
        vis[1] = true;
        for (int ans = 0; !q.isEmpty(); ++ans) {
            for (int k = q.size(); k > 0; --k) {
                int x = q.poll();
                // 首次到达终点 n^2，当前 BFS 层数即为最少掷骰次数
                if (x == m) {
                    return ans;
                }
                for (int y = x + 1; y <= Math.min(x + 6, m); ++y) {
                    // 将编号 y 按蛇形规则映射为矩阵坐标 (i, j)
                    int i = (y - 1) / n, j = (y - 1) % n;
                    if (i % 2 == 1) {
                        j = n - j - 1;
                    }
                    i = n - i - 1;
                    // 遇到蛇或梯子则强制传送至目的地，否则停留在 y
                    int z = board[i][j] == -1 ? y : board[i][j];
                    // 未访问过的目标格子入队并标记
                    if (!vis[z]) {
                        vis[z] = true;
                        q.offer(z);
                    }
                }
            }
        }
        return -1;
    }
}