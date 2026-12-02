// clang-format off
// ============================================================================
// 2059. 转化数字的最小运算数 - 方法三：双向 BFS
// 【算法思路】
// 加、减、异或三种运算互为可逆操作，因此可从 start 和 goal 两端同时执行分层 BFS，分别用哈希表 m1、m2 记录两端到达各状态的步数。
// 每轮优先扩展队列较短的一侧以控制搜索树规模；若扩展出的状态 y 已在另一侧哈希表中出现，则两端相遇，直接返回 step + 1 + m2[y]；否则仅将落在 [0, 1000] 内的未访问状态入队。
// 【图示推演】
// 示例：nums = [2, 4, 12], start = 2, goal = 12
//   初始：m1={2:0}, q1=[2]；m2={12:0}, q2=[12]
//   扩展 q1：2+12=14 入队，m1[14]=1
//   扩展 q2：12+2=14 命中 m1[14]=1 -> 返回 0 + 1 + 1 = 2。
// 【复杂度分析】
// 时间复杂度：O(M * n)，双向扩展在平均情况下显著减少实际访问的状态数。
// 空间复杂度：O(M + n)，用于存储双向队列与距离哈希表。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumOperations(vector<int>& nums, int start, int goal) {
        unordered_map<int, int> m1;
        unordered_map<int, int> m2;
        m1[start] = 0;
        m2[goal] = 0;
        queue<int> q1{{start}};
        queue<int> q2{{goal}};
        while (!q1.empty() && !q2.empty()) {
            // 每次优先扩展节点数较少的一侧队列以平衡双向搜索
            int t = q1.size() <= q2.size() ? extend(m1, m2, q1, nums) : extend(m2, m1, q2, nums);
            if (t != -1) return t;
        }
        return -1;
    }

    int extend(unordered_map<int, int>& m1, unordered_map<int, int>& m2, queue<int>& q, vector<int>& nums) {
        for (int i = q.size(); i > 0; --i) {
            int x = q.front();
            int step = m1[x];
            q.pop();
            for (int y : next(nums, x)) {
                if (m1.count(y)) continue;
                // 新状态在另一侧哈希表中出现，说明双向搜索相遇，返回总步数
                if (m2.count(y)) return step + 1 + m2[y];
                // 仅将 [0, 1000] 范围内的未访问中间状态加入本侧队列
                if (y >= 0 && y <= 1000) {
                    m1[y] = step + 1;
                    q.push(y);
                }
            }
        }
        return -1;
    }

    vector<int> next(vector<int>& nums, int x) {
        vector<int> res;
        for (int num : nums) {
            res.push_back(x + num);
            res.push_back(x - num);
            res.push_back(x ^ num);
        }
        return res;
    }
};