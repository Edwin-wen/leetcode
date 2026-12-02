// clang-format off
// ============================================================================
// 752. 打开转盘锁 - 方法三：A* 算法
// 【算法思路】
// 在 BFS 基础上引入启发式估价函数 f(state)，计算当前状态各位数字到 target 对应位的最小环形旋转次数之和。由于忽略了死亡数字限制，f(state) 必然不超过真实剩余步数，满足可采纳性。
// 使用小根堆（优先队列）按 dist[state] + f(state) 从小到大弹出状态；每次松弛邻居时若发现更短路径则更新 dist 并入堆。当 target 首次出堆时，其 dist 即为全局最短旋转次数。
// 【图示推演】
// 以起点 「0000」、目标 「0202」 为例：
//   f(「0000」) = 0 + 2 + 0 + 2 = 4，入堆 (4, 「0000」)
//   弹出 「0000」 后，邻居 「0100」 的 f = 3，总估价 1 + 3 = 4，优先于 「9000」(1 + 5 = 6) 扩展
//   持续沿估价最小的方向推进，直至 「0202」 首次出堆返回 dist[「0202」]。
// 【复杂度分析】
// 时间复杂度：O(b^d * d * log(b^d) + m * d)，最坏情况与堆优化 Dijkstra 同阶，实际因启发函数引导而大幅剪枝。
// 空间复杂度：O(b^d * d + m * d)，用于存储优先队列、距离表 dist 及死亡数字集合。
// ============================================================================
// clang-format on

class Solution {
public:
    string target;

    int openLock(vector<string>& deadends, string target) {
        if (target == "0000") return 0;
        unordered_set<string> s(deadends.begin(), deadends.end());
        if (s.count("0000")) return -1;
        string start = "0000";
        this->target = target;
        typedef pair<int, string> PIS;
        // 小根堆按 dist + f(state) 排序，优先弹出估价最小的状态
        priority_queue<PIS, vector<PIS>, greater<PIS>> q;
        unordered_map<string, int> dist;
        dist[start] = 0;
        q.push({f(start), start});
        while (!q.empty()) {
            PIS t = q.top();
            q.pop();
            string state = t.second;
            int step = dist[state];
            // 目标状态首次出堆时即找到最短路径
            if (state == target) return step;
            for (string& t : next(state)) {
                if (s.count(t)) continue;
                // 松弛相邻状态：发现更短步数时更新 dist 并入堆
                if (!dist.count(t) || dist[t] > step + 1) {
                    dist[t] = step + 1;
                    q.push({step + 1 + f(t), t});
                }
            }
        }
        return -1;
    }

    int f(string s) {
        int ans = 0;
        for (int i = 0; i < 4; ++i) {
            int a = s[i] - '0';
            int b = target[i] - '0';
            if (a < b) {
                int t = a;
                a = b;
                b = t;
            }
            // 累加每位到目标位的最小环形距离作为启发值
            ans += min(b - a, a + 10 - b);
        }
        return ans;
    }

    vector<string> next(string& t) {
        vector<string> res;
        for (int i = 0; i < 4; ++i) {
            char c = t[i];
            t[i] = c == '0' ? '9' : (char) (c - 1);
            res.push_back(t);
            t[i] = c == '9' ? '0' : (char) (c + 1);
            res.push_back(t);
            t[i] = c;
        }
        return res;
    }
};