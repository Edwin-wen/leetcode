// clang-format off
// ============================================================================
// 2059. 转化数字的最小运算数 - 方法三：双向 BFS
// 【题目描述】
// 给你一个下标从 0 开始的整数数组 nums ，该数组由 互不相同 的数字组成。另给你两个整数 start 和 goal 。
//
// 整数 x 的值最开始设为 start ，你打算执行一些运算使 x 转化为 goal 。你可以对数字 x 重复执行下述运算：
//
// 如果 0 <= x <= 1000 ，那么，对于数组中的任一下标 i（0 <= i < nums.length），可以将 x 设为下述任一值：
//
// - x + nums[i]
//
// - x - nums[i]
//
// - x ^ nums[i]（按位异或 XOR）
//
// 注意，你可以按任意顺序使用每个 nums[i] 任意次。使 x 越过 0 <= x <= 1000 范围的运算同样可以生效，但该该运算执行后将不能执行其他运算。
//
// 返回将 x = start 转化为 goal 的最小操作数；如果无法完成转化，则返回 -1 。
//
// 示例 1：
//
// 输入：nums = [2,4,12], start = 2, goal = 12
// 输出：2
// 解释：
// 可以按 2 → 14 → 12 的转化路径进行，只需执行下述 2 次运算：
// - 2 + 12 = 14
// - 14 - 2 = 12
//
// 示例 2：
//
// 输入：nums = [3,5,7], start = 0, goal = -4
// 输出：2
// 解释：
// 可以按 0 → 3 → -4 的转化路径进行，只需执行下述 2 次运算：
// - 0 + 3 = 3
// - 3 - 7 = -4
// 注意，最后一步运算使 x 超过范围 0 <= x <= 1000 ，但该运算仍然可以生效。
//
// 示例 3：
//
// 输入：nums = [2,8,16], start = 0, goal = 1
// 输出：-1
// 解释：
// 无法将 0 转化为 1
//
// 提示：
//
// - 1 <= nums.length <= 1000
//
// - -10^9 <= nums[i], goal <= 10^9
//
// - 0 <= start <= 1000
//
// - start != goal
//
// - nums 中的所有整数互不相同
//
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