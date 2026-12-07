// clang-format off
// ============================================================================
// 1197. 进击的骑士 - 方法二：双向 BFS
// 【题目描述】
// 一个坐标可以从 -infinity 延伸到 +infinity 的 无限大的 棋盘上，你的 骑士 驻扎在坐标为 [0, 0] 的方格里。
//
// 骑士的走法和中国象棋中的马相似，走 “日” 字：即先向左（或右）走 1 格，再向上（或下）走 2 格；或先向左（或右）走 2 格，再向上（或下）走 1 格。
//
// 每次移动，他都可以按图示八个方向之一前进。
//
// [图示见题面]
//
// 返回 骑士前去征服坐标为 [x, y] 的部落所需的最小移动次数 。本题确保答案是一定存在的。
//
// 示例 1：
//
// 输入：x = 2, y = 1
// 输出：1
// 解释：[0, 0] → [2, 1]
//
// 示例 2：
//
// 输入：x = 5, y = 5
// 输出：4
// 解释：[0, 0] → [2, 1] → [4, 2] → [3, 4] → [5, 5]
//
// 提示：
//
// - -300 <= x, y <= 300
//
// - 0 <= |x| + |y| <= 300
//
// 【算法思路】
// 1. 维护从起点 (0, 0) 与终点 (x, y) 同时出发的两个队列 q1、q2，以及对应的已访问步数映射 m1、m2。
// 2. 每次优先扩展节点数较少的一侧队列一整层，若扩展出的新坐标已存在于另一侧的映射中，则两侧相遇，返回两段步数之和。
// 【图示推演】
// 起点 (0,0) -> q1, 终点 (5,5) -> q2
// 两侧交替扩展更小队列，各自记录到起点/终点的步数 m1、m2
// 当某步扩展到交点 p 使 p 同时属于 m1 与 m2 时，最短步数 = step + 1 + m2[p] = 4
// 【复杂度分析】
// 时间复杂度：O((|x| + |y|)^2)，实际扩展节点数远少于单向 BFS；空间复杂度：O((|x| + |y|)^2)。
// ============================================================================
// clang-format on

typedef pair<int, int> PII;

class Solution {
public:
    int n = 700;

    int minKnightMoves(int x, int y) {
        if (x == 0 && y == 0) return 0;
        x += 310;
        y += 310;
        unordered_map<int, int> m1;
        unordered_map<int, int> m2;
        m1[310 * n + 310] = 0;
        m2[x * n + y] = 0;
        queue<PII> q1;
        queue<PII> q2;
        q1.push({310, 310});
        q2.push({x, y});
        while (!q1.empty() && !q2.empty()) {
            // 每次优先扩展节点数较少的队列以减小搜索树
            int t = q1.size() <= q2.size() ? extend(m1, m2, q1) : extend(m2, m1, q2);
            if (t != -1) return t;
        }
        return -1;
    }

    int extend(unordered_map<int, int>& m1, unordered_map<int, int>& m2, queue<PII>& q) {
        vector<vector<int>> dirs = {{-2, 1}, {-1, 2}, {1, 2}, {2, 1}, {2, -1}, {1, -2}, {-1, -2}, {-2, -1}};
        for (int k = q.size(); k > 0; --k) {
            auto p = q.front();
            q.pop();
            int i = p.first, j = p.second;
            int step = m1[i * n + j];
            for (auto& dir : dirs) {
                // 若当前侧已访问则跳过，避免走回头路
                int x = i + dir[0], y = j + dir[1];
                // 若另一侧已访问该点，双向相遇即得最短步数
                if (m1.count(x * n + y)) continue;
                if (m2.count(x * n + y)) return step + 1 + m2[x * n + y];
                m1[x * n + y] = step + 1;
                q.push({x, y});
            }
        }
        return -1;
    }
};