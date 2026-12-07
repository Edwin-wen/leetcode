// clang-format off
// ============================================================================
// 353. 贪吃蛇 - 方法一：双端队列 + 哈希集合模拟
//
// 【题目描述】
// 请你设计一个 贪吃蛇游戏，该游戏将会在一个 屏幕尺寸 = 宽度 x 高度 的屏幕上运行。如果你不熟悉这个游戏，可以 点击这里 在线试玩。
//
// 起初时，蛇在左上角的 (0, 0) 位置，身体长度为 1 个单位。
//
// 你将会被给出一个数组形式的食物位置序列 food ，其中 food[i] = (r_i, c_i) 。当蛇吃到食物时，身子的长度会增加 1 个单位，得分也会 +1 。
//
// 食物不会同时出现，会按列表的顺序逐一显示在屏幕上。比方讲，第一个食物被蛇吃掉后，第二个食物才会出现。
//
// 当一个食物在屏幕上出现时，保证 不会 出现在被蛇身体占据的格子里。
//
// 如果蛇越界（与边界相撞）或者头与 移动后 的身体相撞（即，身长为 4 的蛇无法与自己相撞），游戏结束。
//
// 实现 SnakeGame 类：
//
// - SnakeGame(int width, int height, int[][] food) 初始化对象，屏幕大小为 height x width ，食物位置序列为 food
//
// - int move(String direction) 返回蛇在方向 direction 上移动后的得分。如果游戏结束，返回 -1 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：
// ["SnakeGame", "move", "move", "move", "move", "move", "move"]
// [[3, 2, [[1, 2], [0, 1]]], ["R"], ["D"], ["R"], ["U"], ["L"], ["U"]]
// 输出：
// [null, 0, 0, 1, 1, 2, -1]
//
// 解释：
// SnakeGame snakeGame = new SnakeGame(3, 2, [[1, 2], [0, 1]]);
// snakeGame.move("R"); // 返回 0
// snakeGame.move("D"); // 返回 0
// snakeGame.move("R"); // 返回 1 ，蛇吃掉了第一个食物，同时第二个食物出现在 (0, 1)
// snakeGame.move("U"); // 返回 1
// snakeGame.move("L"); // 返回 2 ，蛇吃掉了第二个食物，没有出现更多食物
// snakeGame.move("U"); // 返回 -1 ，蛇与边界相撞，游戏结束
//
// 提示：
//
// - 1
//
// - 1
//
// - food[i].length == 2
//
// - 0
//
// - 0
//
// - direction.length == 1
//
// - direction is 'U', 'D', 'L', or 'R'.
//
// - 最多调用 10^4 次 move 方法
//
// 【算法思路】
// 用双端队列 q 按顺序存放蛇身占据的网格坐标（队头为蛇头、队尾为蛇尾），并用哈希集合 vis 同步记录蛇身坐标以支持 O(1) 碰撞检测。
// 每次 move(direction) 计算蛇头的新坐标 (x, y)：
// 1）若新坐标越界，直接游戏结束返回 -1；
// 2）若当前食物存在且新坐标恰好命中 food[idx]，则得分与食物下标加 1，蛇尾不动（蛇身变长）；否则必须先弹出队尾蛇尾并从 vis 中移除——注意必须先移尾再判撞身，才能允许蛇头紧贴着旧蛇尾原本的位置移动；
// 3）若新坐标仍在 vis 中，说明咬到自身返回 -1；否则将新蛇头压入队首并加入 vis，返回当前得分。
//
// 【图示推演】
// 以 width=3, height=2, food=[[1,2],[0,1]] 为例：
//   初始: q=[(0,0)], score=0
//   R -> (0,1): 无食物 -> 移尾(0,0), 头入(0,1) -> q=[(0,1)], score=0
//   D -> (1,1): 无食物 -> 移尾(0,1), 头入(1,1) -> q=[(1,1)], score=0
//   R -> (1,2): 吃到食物[1,2] -> 留尾, 头入(1,2) -> q=[(1,2),(1,1)], score=1
//   U -> (0,2): 无食物 -> 移尾(1,1), 头入(0,2) -> q=[(0,2),(1,2)], score=1
//
// 【复杂度分析】
// 时间复杂度：每次 move() 为 O(1)（基于双端队列与哈希集合；若数组头部插入则为 O(L)，L 为蛇长）。
// 空间复杂度：O(F)，其中 F 为食物总数，蛇身最长不超过 F + 1。
// ============================================================================
// clang-format on

class SnakeGame {
    private int m;
    private int n;
    private int[][] food;
    private int score;
    private int idx;
    private Deque<Integer> q = new ArrayDeque<>();
    private Set<Integer> vis = new HashSet<>();

    public SnakeGame(int width, int height, int[][] food) {
        m = height;
        n = width;
        this.food = food;
        q.offer(0);
        vis.add(0);
    }

    public int move(String direction) {
        int p = q.peekFirst();
        int i = p / n, j = p % n;
        int x = i, y = j;
        if ("U".equals(direction)) {
            --x;
        } else if ("D".equals(direction)) {
            ++x;
        } else if ("L".equals(direction)) {
            --y;
        } else {
            ++y;
        }
        // 新蛇头越界则游戏结束
        if (x < 0 || x >= m || y < 0 || y >= n) {
            return -1;
        }
        // 吃到当前食物，得分和食物索引递增且不移除蛇尾
        if (idx < food.length && x == food[idx][0] && y == food[idx][1]) {
            ++score;
            ++idx;
        } else {
            // 未吃到食物时先弹出蛇尾并移出集合，避免误判紧随旧尾的移动
            int t = q.pollLast();
            vis.remove(t);
        }
        int cur = f(x, y);
        // 判断新蛇头是否撞击蛇身
        if (vis.contains(cur)) {
            return -1;
        }
        // 更新蛇头至队首与哈希集合
        q.offerFirst(cur);
        vis.add(cur);
        return score;
    }

    private int f(int i, int j) {
        return i * n + j;
    }
}

/**
 * Your SnakeGame object will be instantiated and called as such:
 * SnakeGame obj = new SnakeGame(width, height, food);
 * int param_1 = obj.move(direction);
 */