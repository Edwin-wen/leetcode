// clang-format off
// ============================================================================
// 1942. 最小未被占据椅子的编号 - 方法一：排序 + 双优先队列（小根堆）
//
// 【题目描述】
// 有 n 个朋友在举办一个派对，这些朋友从 0 到 n - 1 编号。派对里有 无数 张椅子，编号为 0 到 infinity 。当一个朋友到达派对时，他会占据 编号最小 且未被占据的椅子。
//
// - 比方说，当一个朋友到达时，如果椅子 0 ，1 和 5 被占据了，那么他会占据 2 号椅子。
//
// 当一个朋友离开派对时，他的椅子会立刻变成未占据状态。如果同一时刻有另一个朋友到达，可以立即占据这张椅子。
//
// 给你一个下标从 0 开始的二维整数数组 times ，其中 times[i] = [arrival_i, leaving_i] 表示第 i 个朋友到达和离开的时刻，同时给你一个整数 targetFriend 。所有到达时间 互不相同 。
//
// 请你返回编号为 targetFriend 的朋友占据的 椅子编号 。
//
// 示例 1：
//
// 输入：times = [[1,4],[2,3],[4,6]], targetFriend = 1
// 输出：1
// 解释：
// - 朋友 0 时刻 1 到达，占据椅子 0 。
// - 朋友 1 时刻 2 到达，占据椅子 1 。
// - 朋友 1 时刻 3 离开，椅子 1 变成未占据。
// - 朋友 0 时刻 4 离开，椅子 0 变成未占据。
// - 朋友 2 时刻 4 到达，占据椅子 0 。
// 朋友 1 占据椅子 1 ，所以返回 1 。
//
// 示例 2：
//
// 输入：times = [[3,10],[1,5],[2,6]], targetFriend = 0
// 输出：2
// 解释：
// - 朋友 1 时刻 1 到达，占据椅子 0 。
// - 朋友 2 时刻 2 到达，占据椅子 1 。
// - 朋友 0 时刻 3 到达，占据椅子 2 。
// - 朋友 1 时刻 5 离开，椅子 0 变成未占据。
// - 朋友 2 时刻 6 离开，椅子 1 变成未占据。
// - 朋友 0 时刻 10 离开，椅子 2 变成未占据。
// 朋友 0 占据椅子 2 ，所以返回 2 。
//
// 提示：
//
// - n == times.length
//
// - 2 <= n <= 10^4
//
// - times[i].length == 2
//
// - 1 <= arrival_i < leaving_i <= 10^5
//
// - 0 <= targetFriend <= n - 1
//
// - 每个 arrival_i 时刻 互不相同 。
//
// 【算法思路】
// 为每位朋友绑定原始编号后，按到达时间 arrival 升序排序。
// 维护两个小根堆：idle 存储当前所有空闲椅子编号（初始为 0..n-1），busy 存储 (离开时间 leaving, 椅子编号 chair)。
// 按到达顺序处理每位朋友：先将 busy 中所有 leaving <= arrival 的已离开朋友弹出并归还椅子到 idle，再从 idle 堆顶取出最小编号椅子分配给当前朋友，若为 targetFriend 则直接返回。
//
// 【图示推演】
// 以 times = [[1,4],[2,3],[4,6]], targetFriend = 1 为例：
//   初始 idle = {0, 1, 2}, busy = {}
//   朋友 0 (到达 1, 离开 4)：取椅子 0 → busy={(4,0)}, idle={1,2}
//   朋友 1 (到达 2, 离开 3)：busy 堆顶 4 > 2 无归还，取椅子 1 → 命中 targetFriend，返回 1。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与每张椅子的入堆/出堆操作均为 O(n log n)。
// 空间复杂度：O(n)，两个优先队列最多各存储 n 个元素。
// ============================================================================
// clang-format on

class Solution {
public:
    int smallestChair(vector<vector<int>>& times, int targetFriend) {
        using pii = pair<int, int>;
        priority_queue<pii, vector<pii>, greater<pii>> busy;
        priority_queue<int, vector<int>, greater<int>> idle;
        int n = times.size();
        for (int i = 0; i < n; ++i) {
            times[i].push_back(i);
            idle.push(i);
        }
        // 按到达时间升序排序，模拟派对入场顺序
        ranges::sort(times);
        for (const auto& e : times) {
            int arrival = e[0], leaving = e[1], i = e[2];
            // 将所有在当前到达时刻前（含同时）已离开的朋友占据的椅子归还到 idle
            while (!busy.empty() && busy.top().first <= arrival) {
                idle.push(busy.top().second);
                busy.pop();
            }
            // 分配当前编号最小的空闲椅子给该朋友
            int j = idle.top();
            if (i == targetFriend) {
                return j;
            }
            idle.pop();
            busy.emplace(leaving, j);
        }
        return -1;
    }
};
