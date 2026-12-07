// clang-format off
// ============================================================================
// 773. 滑动谜题 - 方法二：A* 算法
//
// 【题目描述】
// 在一个 2 x 3 的板上（board）有 5 块砖瓦，用数字 1~5 来表示, 以及一块空缺用 0 来表示。一次 移动 定义为选择 0 与一个相邻的数字（上下左右）进行交换.
//
// 最终当板 board 的结果是 [[1,2,3],[4,5,0]] 谜板被解开。
//
// 给出一个谜板的初始状态 board ，返回最少可以通过多少次移动解开谜板，如果不能解开谜板，则返回 -1 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：board = [[1,2,3],[4,0,5]]
// 输出：1
// 解释：交换 0 和 5 ，1 步完成
//
// 示例 2:
//
// [图示见题面]
//
// 输入：board = [[1,2,3],[5,4,0]]
// 输出：-1
// 解释：没有办法完成谜板
//
// 示例 3:
//
// [图示见题面]
//
// 输入：board = [[4,1,2],[5,0,3]]
// 输出：5
// 解释：
// 最少完成谜板的最少移动次数是 5 ，
// 一种移动路径:
// 尚未移动: [[4,1,2],[5,0,3]]
// 移动 1 次: [[4,1,2],[0,5,3]]
// 移动 2 次: [[0,1,2],[4,5,3]]
// 移动 3 次: [[1,0,2],[4,5,3]]
// 移动 4 次: [[1,2,0],[4,5,3]]
// 移动 5 次: [[1,2,3],[4,5,0]]
//
// 提示：
//
// - board.length == 2
//
// - board[i].length == 3
//
// - 0 <= board[i][j] <= 5
//
// - board[i][j] 中每个值都 不同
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
public:
    int m = 2;
    int n = 3;

    int slidingPuzzle(vector<vector<int>>& board) {
        string start, seq;
        string end = "123450";
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                start += char(board[i][j] + '0');
                if (board[i][j] != 0) seq += char(board[i][j] + '0');
            }
        }
        // 统计非零数字的逆序对数，若为奇数则与目标奇偶性不符，必无解
        if (!check(seq)) return -1;
        typedef pair<int, string> PIS;
        priority_queue<PIS, vector<PIS>, greater<PIS>> q;
        unordered_map<string, int> dist;
        dist[start] = 0;
        // 小根堆按「已走步数 + 曼哈顿启发距离」排序
        q.push({f(start), start});
        vector<int> dirs = {-1, 0, 1, 0, -1};
        while (!q.empty()) {
            PIS t = q.top();
            q.pop();
            string state = t.second;
            int step = dist[state];
            if (state == end) return step;
            // 状态首次出队即为最短路；定位空格 0 并枚举四邻交换更新 dist
            int p1 = state.find('0');
            int i = p1 / n, j = p1 % n;
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x < 0 || x >= m || y < 0 || y >= n) continue;
                int p2 = x * n + y;
                swap(state[p1], state[p2]);
                if (!dist.count(state) || dist[state] > step + 1) {
                    dist[state] = step + 1;
                    q.push({step + 1 + f(state), state});
                }
                swap(state[p1], state[p2]);
            }
        }
        return -1;
    }

    bool check(string s) {
        int n = s.size();
        int cnt = 0;
        for (int i = 0; i < n; ++i)
            for (int j = i; j < n; ++j)
                if (s[i] > s[j])
                    ++cnt;
        return cnt % 2 == 0;
    }

    // 启发函数 f：累加数字 1~5 到各自目标位置的曼哈顿距离
    int f(string s) {
        int ans = 0;
        for (int i = 0; i < m * n; ++i) {
            if (s[i] == '0') continue;
            int num = s[i] - '1';
            ans += abs(num / n - i / n) + abs(num % n - i % n);
        }
        return ans;
    }
};