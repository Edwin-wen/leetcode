// clang-format off
// ============================================================================
// 773. 滑动谜题 - 方法二：A* 算法
//
// 【算法思路】
// 滑动谜题中空格左右移动不改变非零数字序列的逆序对数，而上下移动（跨 2 格）使逆序对数奇偶性保持不变（因目标 「123450」 逆序数为 0），故若初始非零序列逆序对数为奇数则无解，可直接剪枝返回 -1。
// 对于可达状态，使用 A* 启发式搜索：以「已走步数 g + 曼哈顿距离估价 h」作为小根堆优先级，其中 h 为数字 1~5 当前坐标到目标坐标的曼哈顿距离之和（可采纳且一致的启发函数）。
// 每次从优先队列取出总估价最小的状态并更新邻居最短距离 dist，目标状态首次出队时的 dist 即为最少步数。
//
// 【图示推演】
// 示例：board = [[4, 1, 2], [5, 0, 3]]
// 非零序列 「41253」 逆序对数 = 3(4>1,2,3) + 1(5>3) = 4（偶数，有解）
// 初始估价 f(「412503」) = |0-1|+|0-0| + ... = 5，入堆 (0+5, 「412503」)
// 按 g + f 优先扩展更接近 「123450」 的方向，第 5 步出队 「123450」 返回 5
//
// 【复杂度分析】
// - 时间复杂度：O((mn)! * log((mn)!) * mn)，其中 m = 2, n = 3，实际借助启发函数剪枝远小于上界。
// - 空间复杂度：O((mn)! * mn)，用于优先队列和状态最短路哈希表 dist。
// ============================================================================
// clang-format on

class Solution {
    private int m = 2;
    private int n = 3;

    public int slidingPuzzle(int[][] board) {
        String start = "";
        String end = "123450";
        String seq = "";
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                start += board[i][j];
                if (board[i][j] != 0) {
                    seq += board[i][j];
                }
            }
        }
        // 通过非零序列逆序对奇偶性快速判断棋盘是否有解
        if (!check(seq)) {
            return -1;
        }
        PriorityQueue<Pair<Integer, String>> q
            = new PriorityQueue<>(Comparator.comparingInt(Pair::getKey));
        Map<String, Integer> dist = new HashMap<>();
        dist.put(start, 0);
        // 以 g + h 作为优先级入小根堆，h 为曼哈顿距离估价
        q.offer(new Pair<>(f(start), start));
        int[] dirs = {-1, 0, 1, 0, -1};
        while (!q.isEmpty()) {
            String state = q.poll().getValue();
            int step = dist.get(state);
            // 目标状态出队时即找到全局最优解，返回步数 step
            if (end.equals(state)) {
                return step;
            }
            int p1 = state.indexOf("0");
            int i = p1 / n, j = p1 % n;
            char[] s = state.toCharArray();
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n) {
                    int p2 = x * n + y;
                    swap(s, p1, p2);
                    String next = String.valueOf(s);
                    if (!dist.containsKey(next) || dist.get(next) > step + 1) {
                        dist.put(next, step + 1);
                        q.offer(new Pair<>(step + 1 + f(next), next));
                    }
                    swap(s, p1, p2);
                }
            }
        }
        return -1;
    }

    private void swap(char[] arr, int i, int j) {
        char t = arr[i];
        arr[i] = arr[j];
        arr[j] = t;
    }

    // 计算当前局面与目标局面之间的曼哈顿距离和作为启发值
    private int f(String s) {
        int ans = 0;
        for (int i = 0; i < m * n; ++i) {
            if (s.charAt(i) != '0') {
                int num = s.charAt(i) - '1';
                ans += Math.abs(i / n - num / n) + Math.abs(i % n - num % n);
            }
        }
        return ans;
    }

    private boolean check(String s) {
        int n = s.length();
        int cnt = 0;
        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                if (s.charAt(i) > s.charAt(j)) {
                    ++cnt;
                }
            }
        }
        return cnt % 2 == 0;
    }
}