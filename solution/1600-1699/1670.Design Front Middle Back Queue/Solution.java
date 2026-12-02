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
    private Deque<Integer> q1 = new ArrayDeque<>();
    private Deque<Integer> q2 = new ArrayDeque<>();

    public FrontMiddleBackQueue() {
    }

    public void pushFront(int val) {
        q1.offerFirst(val);
        rebalance();
    }

    public void pushMiddle(int val) {
        q1.offerLast(val);
        rebalance();
    }

    public void pushBack(int val) {
        q2.offerLast(val);
        rebalance();
    }

    public int popFront() {
        if (q1.isEmpty() && q2.isEmpty()) {
            return -1;
        }
        int val = q1.isEmpty() ? q2.pollFirst() : q1.pollFirst();
        rebalance();
        return val;
    }

    public int popMiddle() {
        if (q1.isEmpty() && q2.isEmpty()) {
            return -1;
        }
        // 两队列等长时取 q1 队尾，否则取 q2 队首作为中间元素
        int val = q1.size() == q2.size() ? q1.pollLast() : q2.pollFirst();
        rebalance();
        return val;
    }

    public int popBack() {
        if (q2.isEmpty()) {
            return -1;
        }
        int val = q2.pollLast();
        rebalance();
        return val;
    }

    private void rebalance() {
        // q1 过长时将 q1 队尾移至 q2 队首
        if (q1.size() > q2.size()) {
            q2.offerFirst(q1.pollLast());
        }
        // q2 比 q1 多超过 1 个时将 q2 队首移至 q1 队尾
        if (q2.size() > q1.size() + 1) {
            q1.offerLast(q2.pollFirst());
        }
    }
}

/**
 * Your FrontMiddleBackQueue object will be instantiated and called as such:
 * FrontMiddleBackQueue obj = new FrontMiddleBackQueue();
 * obj.pushFront(val);
 * obj.pushMiddle(val);
 * obj.pushBack(val);
 * int param_4 = obj.popFront();
 * int param_5 = obj.popMiddle();
 * int param_6 = obj.popBack();
 */