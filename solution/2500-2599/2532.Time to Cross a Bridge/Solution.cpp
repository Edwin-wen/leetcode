// clang-format off
// ============================================================================
// 2532. 过桥的时间 - 方法一：四个优先队列 + 事件驱动模拟
// 【算法思路】
// 先按效率从高到低（left + right 升序，相同时原下标升序）对工人排序，排序后下标越大效率越低、过桥优先级越高。
// 使用四个优先队列模拟状态：waitInLeft / waitInRight（大根堆，按效率最低优先）存放两岸等待过桥的工人；workInLeft / workInRight（小根堆，按完成时刻最早优先）存放正在仓库装卸箱子的工人。
// 事件驱动推进时钟 cur：每轮先把完成时刻 <= cur 的装卸工人移回对应等待堆；若两岸均无等待过桥者，直接将 cur 快进到最早的装卸完成时刻；否则优先让右岸等待者过桥（若所有箱子已搬完且右岸无人，直接返回 cur），若右岸无人且还有剩余箱子 n > 0 则派左岸等待者过桥并令 n 减 1。
// 【图示推演】
// 以 n=1, k=3, time=[[1,1,2,1],[1,1,3,1],[1,1,4,1]] 为例（排序后 0,1,2 效率递减）：
//   t=0: 派效率最低的工人 2 左->右 (耗时 1)，n=0，t=1 开始 pick (完成于 t=2)
//   t=1: 无等待者 -> 快进 cur=2 -> 工人 2 进入 waitInRight
//   t=2: 工人 2 右->左 (耗时 4) -> cur=6，此时 n=0 且右岸空 -> 返回 6。
// 【复杂度分析】
// 时间复杂度：O((n + k) log k)；空间复杂度：O(k)。
// ============================================================================
// clang-format on

class Solution {
public:
    int findCrossingTime(int n, int k, vector<vector<int>>& time) {
        using pii = pair<int, int>;
        for (int i = 0; i < k; ++i) {
            time[i].push_back(i);
        }
        // 按过桥总耗时升序、原下标升序排序，下标越大效率越低
        sort(time.begin(), time.end(), [](auto& a, auto& b) {
            int x = a[0] + a[2], y = b[0] + b[2];
            return x == y ? a[4] < b[4] : x < y;
        });
        int cur = 0;
        priority_queue<int> waitInLeft, waitInRight;
        priority_queue<pii, vector<pii>, greater<pii>> workInLeft, workInRight;
        for (int i = 0; i < k; ++i) {
            waitInLeft.push(i);
        }
        while (true) {
            while (!workInLeft.empty()) {
                auto [t, i] = workInLeft.top();
                if (t > cur) {
                    break;
                }
                workInLeft.pop();
                waitInLeft.push(i);
            }
            while (!workInRight.empty()) {
                auto [t, i] = workInRight.top();
                if (t > cur) {
                    break;
                }
                workInRight.pop();
                waitInRight.push(i);
            }
            bool leftToGo = n > 0 && !waitInLeft.empty();
            bool rightToGo = !waitInRight.empty();
            // 当前两岸均无可过桥工人，将时钟快进到最早的装卸完成时刻
            if (!leftToGo && !rightToGo) {
                int nxt = 1 << 30;
                if (!workInLeft.empty()) {
                    nxt = min(nxt, workInLeft.top().first);
                }
                if (!workInRight.empty()) {
                    nxt = min(nxt, workInRight.top().first);
                }
                cur = nxt;
                continue;
            }
            // 右岸等待者优先过桥；若已无剩余箱子且右岸清空则返回 cur
            if (rightToGo) {
                int i = waitInRight.top();
                waitInRight.pop();
                cur += time[i][2];
                if (n == 0 && waitInRight.empty() && workInRight.empty()) {
                    return cur;
                }
                workInLeft.push({cur + time[i][3], i});
            } else {
                // 左岸派出效率最低的工人去右岸搬运下一个箱子
                int i = waitInLeft.top();
                waitInLeft.pop();
                cur += time[i][0];
                --n;
                workInRight.push({cur + time[i][1], i});
            }
        }
    }
};