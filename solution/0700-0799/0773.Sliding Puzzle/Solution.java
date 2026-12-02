// clang-format off
// ============================================================================
// 773. 滑动谜题 - 方法一：BFS
//
// 【算法思路】
// 将 2x3 棋盘按行优先拉平为长度为 6 的字符串，总状态数至多为 6! = 720 种，求最少移动次数等价于无权图最短路问题。
// 从初始状态字符串 start 出发进行广度优先搜索（BFS），利用哈希集合 vis 记录已访问过的棋盘状态避免重复扩展。
// 每层出队后还原到 2x3 棋盘，找到空格 0 并与其上下左右相邻砖瓦交换生成下一状态；首次到达目标状态 「123450」 时的层数即为最少步数。
//
// 【图示推演】
// 示例：board = [[1, 2, 3], [4, 0, 5]]
// 初始状态 start = 「123405」，目标状态 end = 「123450」
// 第1层扩展（0 与上、左、右交换）：
//   -> 「103425」（上）、 「123045」（左）、 「123450」（右）
// 命中目标 「123450」，立即返回步数 1
//
// 【复杂度分析】
// - 时间复杂度：O((mn)! * mn)，其中 m = 2, n = 3，总状态数为 (mn)! = 720，每次状态转换耗时 O(mn)。
// - 空间复杂度：O((mn)! * mn)，队列和已访问集合最多存储 (mn)! 个长度为 mn 的状态字符串。
// ============================================================================
// clang-format on

class Solution {
    private String[] t = new String[6];
    private int[][] board;

    public int slidingPuzzle(int[][] board) {
        this.board = board;
        // 编码初始棋盘状态并校验是否已处于目标状态 「123450」
        String start = gets();
        String end = "123450";
        if (end.equals(start)) {
            return 0;
        }
        Set<String> vis = new HashSet<>();
        Deque<String> q = new ArrayDeque<>();
        q.offer(start);
        vis.add(start);
        int ans = 0;
        // 分层广度优先搜索，ans 记录当前移动步数
        while (!q.isEmpty()) {
            ++ans;
            for (int n = q.size(); n > 0; --n) {
                String x = q.poll();
                // 反序列化当前状态并生成空格 0 向四个方向滑动后的新状态
                setb(x);
                for (String y : next()) {
                    // 命中目标状态立即返回最少移动次数
                    if (y.equals(end)) {
                        return ans;
                    }
                    if (!vis.contains(y)) {
                        vis.add(y);
                        q.offer(y);
                    }
                }
            }
        }
        return -1;
    }

    private String gets() {
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 3; ++j) {
                t[i * 3 + j] = String.valueOf(board[i][j]);
            }
        }
        return String.join("", t);
    }

    private void setb(String s) {
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 3; ++j) {
                board[i][j] = s.charAt(i * 3 + j) - '0';
            }
        }
    }

    private int[] find0() {
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 3; ++j) {
                if (board[i][j] == 0) {
                    return new int[] {i, j};
                }
            }
        }
        return new int[] {0, 0};
    }

    private List<String> next() {
        int[] p = find0();
        int i = p[0], j = p[1];
        int[] dirs = {-1, 0, 1, 0, -1};
        List<String> res = new ArrayList<>();
        for (int k = 0; k < 4; ++k) {
            int x = i + dirs[k];
            int y = j + dirs[k + 1];
            if (x >= 0 && x < 2 && y >= 0 && y < 3) {
                swap(i, j, x, y);
                res.add(gets());
                swap(i, j, x, y);
            }
        }
        return res;
    }

    private void swap(int i, int j, int x, int y) {
        int t = board[i][j];
        board[i][j] = board[x][y];
        board[x][y] = t;
    }
}