// clang-format off
// ============================================================================
// 3508. 设计路由器 - 方法一：哈希表 + 队列 + 二分查找
// 【算法思路】
// 需要同时支持 O(1) 判重、O(1) FIFO 淘汰/转发以及 O(log n) 按目的地与时间区间统计，因此组合四种数据结构：哈希集合 vis 存三元组判重，双端队列 q 按到达顺序缓存数据包，哈希表 d[dest] 存该目的地所有到达包的时间戳（按题目保证单调递增），哈希表 idx[dest] 记录该目的地已被转发的包数量（逻辑左边界）。
// addPacket：先在 vis 中判重；若队列已达 memoryLimit 则先调用 forwardPacket 淘汰最旧包；再入队、记录 vis 并追加时间戳到 d[destination]。
// forwardPacket：弹出队首包，从 vis 移除并令 idx[d]++（无需从时间戳数组头部删除，避免 O(n) 移动）。getCount：在 d[destination] 从 idx[destination] 开始的未转发有序后缀上二分查找 [startTime, endTime] 的元素个数。
// 【图示推演】
// 假设 memoryLimit = 2：
//   addPacket(1, 10, 5)  -> q=[(1,10,5)], d[10]=[5], idx[10]=0
//   addPacket(2, 10, 8)  -> q=[(1,10,5),(2,10,8)], d[10]=[5,8], idx[10]=0
//   addPacket(3, 10, 12) -> 满容先淘汰 (1,10,5) -> idx[10]=1; 再入队 -> d[10]=[5,8,12]
//   getCount(10, 5, 12)  -> 仅在 d[10][1..] = [8,12] 上二分 -> 返回 2。
// 【复杂度分析】
// 时间复杂度：addPacket 与 forwardPacket 均为均摊 O(1)，getCount 为 O(log n)（n 为该目的地历史数据包数）。
// 空间复杂度：O(Q)，其中 Q 为 addPacket 的总调用次数。
// ============================================================================
// clang-format on

class Router {
private:
    int lim;
    unordered_set<string> vis;
    deque<array<int, 3>> q;
    unordered_map<int, int> idx;
    unordered_map<int, vector<int>> d;

    string f(int a, int b, int c) {
        return to_string(a) + "#" + to_string(b) + "#" + to_string(c);
    }

public:
    Router(int memoryLimit) {
        lim = memoryLimit;
    }

    bool addPacket(int source, int destination, int timestamp) {
        string x = f(source, destination, timestamp);
        // 在哈希集合 vis 中检查三元组是否已存在，避免重复入队
        if (vis.count(x)) {
            return false;
        }
        vis.insert(x);
        // 达到内存上限时先转发淘汰队首最旧数据包
        if ((int) q.size() >= lim) {
            forwardPacket();
        }
        q.push_back({source, destination, timestamp});
        d[destination].push_back(timestamp);
        return true;
    }

    vector<int> forwardPacket() {
        if (q.empty()) {
            return {};
        }
        auto packet = q.front();
        q.pop_front();
        int s = packet[0], d_ = packet[1], t = packet[2];
        vis.erase(f(s, d_, t));
        idx[d_]++;
        return {s, d_, t};
    }

    int getCount(int destination, int startTime, int endTime) {
        auto& ls = d[destination];
        int k = idx[destination];
        // 从已转发偏移量 k 开始，在有序时间戳后缀上二分统计 [startTime, endTime] 数量
        auto i = lower_bound(ls.begin() + k, ls.end(), startTime);
        auto j = lower_bound(ls.begin() + k, ls.end(), endTime + 1);
        return j - i;
    }
};

/**
 * Your Router object will be instantiated and called as such:
 * Router* obj = new Router(memoryLimit);
 * bool param_1 = obj->addPacket(source,destination,timestamp);
 * vector<int> param_2 = obj->forwardPacket();
 * int param_3 = obj->getCount(destination,startTime,endTime);
 */
