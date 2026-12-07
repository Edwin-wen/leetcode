// clang-format off
// ============================================================================
// 752. 打开转盘锁 - 方法二：双向 BFS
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
// 单向 BFS 在最坏情况下可能扩展近半个状态空间；由于起点 「0000」 和终点 target 均已知，可同时从两端出发进行双向 BFS，在中间相遇时即可拼出最短路径。
// 维护两个队列 q1、q2 及对应的距离哈希表 m1、m2，每轮优先选择元素数量更少的队列向外扩展一层。若扩展出的合法邻居已出现在另一方向的哈希表中，则两方向步数之和加 1 即为最短旋转次数。
// 【图示推演】
// 以起点 「0000」、终点 「0202」 为例：
//   正向 q1: 「0000」(0) -> 「1000」(1) -> 「1100」(2) -> 「1200」(3)
//   反向 q2: 「0202」(0) -> 「1202」(1) -> 「1201」(2) -> 「1200」(3)
//   状态 「1200」 在 m1 和 m2 中相遇，总步数 = 3 + 3 = 6。
// 【复杂度分析】
// 时间复杂度：O(b^d * d^2 + m * d)，双向扩展显著减少实际访问的状态数，其中 b = 10, d = 4。
// 空间复杂度：O(b^d * d + m * d)，用于存储双端队列、距离哈希表与死亡数字集合。
// ============================================================================
// clang-format on

class Solution {
public:
    unordered_set<string> s;
    string start;
    string target;

    int openLock(vector<string>& deadends, string target) {
        if (target == "0000") return 0;
        for (auto d : deadends) s.insert(d);
        if (s.count("0000")) return -1;
        this->start = "0000";
        this->target = target;
        return bfs();
    }

    int bfs() {
        unordered_map<string, int> m1;
        unordered_map<string, int> m2;
        m1[start] = 0;
        m2[target] = 0;
        queue<string> q1{{start}};
        queue<string> q2{{target}};
        while (!q1.empty() && !q2.empty()) {
            // 优先扩展节点数更少的队列，缩小搜索树规模
            int t = q1.size() <= q2.size() ? extend(m1, m2, q1) : extend(m2, m1, q2);
            if (t != -1) return t;
        }
        return -1;
    }

    int extend(unordered_map<string, int>& m1, unordered_map<string, int>& m2, queue<string>& q) {
        for (int n = q.size(); n > 0; --n) {
            string p = q.front();
            int step = m1[p];
            q.pop();
            for (string t : next(p)) {
                // 跳过死亡数字或本方向已访问过的状态
                if (s.count(t) || m1.count(t)) continue;
                // 若另一方向已访问该状态，则两方向步数之和即为最短路
                if (m2.count(t)) return step + 1 + m2[t];
                m1[t] = step + 1;
                q.push(t);
            }
        }
        return -1;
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