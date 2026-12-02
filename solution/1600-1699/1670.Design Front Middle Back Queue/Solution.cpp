// clang-format off
// ============================================================================
// 1670. 设计前中后队列 - 方法一：两个双端队列
//
// 【算法思路】
// 将队列拆分为前半部分 q1 和后半部分两个双端队列 q2，并通过 rebalance 始终维持不变式：
// len(q1) <= len(q2) <= len(q1) + 1（即 q2 比 q1 最多多 1 个元素）。
// pushFront/pushMiddle 分别插到 q1 首/尾，pushBack 插到 q2 尾，每次操作后调用 rebalance。
// popMiddle 时：若两队列等长则弹出 q1 尾（靠前中点），否则弹出 q2 头；popFront/popBack 分别从 q1 首（空则 q2 首）与 q2 尾弹出。
//
// 【图示推演】
//   pushFront(1): q1=[1], q2=[] -> rebalance -> q1=[], q2=[1]
//   pushBack(2):  q1=[], q2=[1,2] -> rebalance -> q1=[1], q2=[2]
//   pushMiddle(3): q1=[1,3], q2=[2] -> rebalance -> q1=[1], q2=[3,2]
//   popMiddle():  len(q1)<len(q2) -> 弹出 q2 头 3 -> q1=[1], q2=[2]
//
// 【复杂度分析】
// 时间复杂度：所有 push / pop 操作均为 O(1)。
// 空间复杂度：O(n)，其中 n 为队列中元素总数。
// ============================================================================
// clang-format on

class FrontMiddleBackQueue {
public:
    FrontMiddleBackQueue() {
    }

    void pushFront(int val) {
        q1.push_front(val);
        rebalance();
    }

    void pushMiddle(int val) {
        q1.push_back(val);
        rebalance();
    }

    void pushBack(int val) {
        q2.push_back(val);
        rebalance();
    }

    int popFront() {
        if (q1.empty() && q2.empty()) return -1;
        int val = 0;
        if (q1.size()) {
            val = q1.front();
            q1.pop_front();
        } else {
            val = q2.front();
            q2.pop_front();
        }
        rebalance();
        return val;
    }

    int popMiddle() {
        if (q1.empty() && q2.empty()) return -1;
        int val = 0;
        // 两队列等长时中间偏前元素为 q1 队尾，否则为 q2 队首
        if (q1.size() == q2.size()) {
            val = q1.back();
            q1.pop_back();
        } else {
            val = q2.front();
            q2.pop_front();
        }
        rebalance();
        return val;
    }

    int popBack() {
        if (q2.empty()) return -1;
        int val = q2.back();
        q2.pop_back();
        rebalance();
        return val;
    }

private:
    deque<int> q1;
    deque<int> q2;

    void rebalance() {
        // 若 q1 比 q2 长，将 q1 队尾挪至 q2 队首
        if (q1.size() > q2.size()) {
            q2.push_front(q1.back());
            q1.pop_back();
        }
        // 若 q2 比 q1 多超过 1 个，将 q2 队首挪至 q1 队尾
        if (q2.size() > q1.size() + 1) {
            q1.push_back(q2.front());
            q2.pop_front();
        }
    }
};

/**
 * Your FrontMiddleBackQueue object will be instantiated and called as such:
 * FrontMiddleBackQueue* obj = new FrontMiddleBackQueue();
 * obj->pushFront(val);
 * obj->pushMiddle(val);
 * obj->pushBack(val);
 * int param_4 = obj->popFront();
 * int param_5 = obj->popMiddle();
 * int param_6 = obj->popBack();
 */