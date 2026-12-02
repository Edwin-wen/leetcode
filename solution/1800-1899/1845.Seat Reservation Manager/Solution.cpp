// clang-format off
// ============================================================================
// 1845. 座位预约管理系统 - 方法一：优先队列（小根堆）
//
// 【算法思路】
// 1. 使用小根堆 q 维护当前所有可预约的座位编号，初始化时将 1 到 n 全部加入小根堆。
// 2. reserve() 操作直接弹出堆顶元素，即当前编号最小的可预约座位。
// 3. unreserve(seatNumber) 操作将归还的座位编号重新压入小根堆，供后续预约。
//
// 【图示推演】
// 以 n = 5 为例：
//   初始化：q = [1, 2, 3, 4, 5]
//   reserve() -> 弹出 1，q = [2, 3, 4, 5]
//   reserve() -> 弹出 2，q = [3, 4, 5]
//   unreserve(2) -> 压入 2，q = [2, 3, 4, 5]
//   reserve() -> 弹出 2，q = [3, 4, 5]
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(n) 或 O(n log n)，reserve 和 unreserve 均为 O(log n)。
// - 空间复杂度：O(n)，小根堆最多存储 n 个座位编号。
// ============================================================================
// clang-format on

class SeatManager {
public:
    SeatManager(int n) {
        for (int i = 1; i <= n; ++i) {
            // 初始化将 1..n 所有空闲座位入小根堆
            q.push(i);
        }
    }

    int reserve() {
        // 弹出堆顶即最小可预约座位编号
        int seat = q.top();
        q.pop();
        return seat;
    }

    void unreserve(int seatNumber) {
        // 取消预约，将座位编号重新放回小根堆
        q.push(seatNumber);
    }

private:
    priority_queue<int, vector<int>, greater<int>> q;
};

/**
 * Your SeatManager object will be instantiated and called as such:
 * SeatManager* obj = new SeatManager(n);
 * int param_1 = obj->reserve();
 * obj->unreserve(seatNumber);
 */