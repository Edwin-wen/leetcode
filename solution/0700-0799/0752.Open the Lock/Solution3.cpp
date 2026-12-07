// clang-format off
// ============================================================================
// 752. 打开转盘锁 - 方法三：A* 算法
// 【题目描述】
// 你有一个带有四个圆形拨轮的转盘锁。每个拨轮都有10个数字： '0', '1', '2', '3', '4', '5', '6', '7', '8', '9' 。每个拨轮可以自由旋转：例如把 '9' 变为 '0'，'0' 变为 '9' 。每次旋转都只能旋转一个拨轮的一位数字。
//
// 锁的初始数字为 '0000' ，一个代表四个拨轮的数字的字符串。
//
// 列表 deadends 包含了一组死亡数字，一旦拨轮的数字和列表里的任何一个元素相同，这个锁将会被永久锁定，无法再被旋转。
//
// 字符串 target 代表可以解锁的数字，你需要给出解锁需要的最小旋转次数，如果无论如何不能解锁，返回 -1 。
//
// 示例 1:
//
// 输入：deadends = ["0201","0101","0102","1212","2002"], target = "0202"
// 输出：6
// 解释：
// 可能的移动序列为 "0000" -> "1000" -> "1100" -> "1200" -> "1201" -> "1202" -> "0202"。
// 注意 "0000" -> "0001" -> "0002" -> "0102" -> "0202" 这样的序列是不能解锁的，
// 因为当拨动到 "0102" 时这个锁就会被锁定。
//
// 示例 2:
//
// 输入: deadends = ["8888"], target = "0009"
// 输出：1
// 解释：把最后一位反向旋转一次即可 "0000" -> "0009"。
//
// 示例 3:
//
// 输入: deadends = ["8887","8889","8878","8898","8788","8988","7888","9888"], target = "8888"
// 输出：-1
// 解释：无法旋转到目标数字且不被锁定。
//
// 提示：
//
// - 1 <= deadends.length <= 500
//
// - deadends[i].length == 4
//
// - target.length == 4
//
// - target 不在 deadends 之中
//
// - target 和 deadends[i] 仅由若干位数字组成
//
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