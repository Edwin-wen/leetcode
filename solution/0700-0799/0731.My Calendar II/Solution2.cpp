// clang-format off
// ============================================================================
// 731. 我的日程安排表 II - 方法二：动态开点线段树
//
// 【题目描述】
// 实现一个程序来存放你的日程安排。如果要添加的时间内不会导致三重预订时，则可以存储这个新的日程安排。
//
// 当三个日程安排有一些时间上的交叉时（例如三个日程安排都在同一时间内），就会产生 三重预订。
//
// 事件能够用一对整数 startTime 和 endTime 表示，在一个半开区间的时间 [startTime, endTime) 上预定。实数 x 的范围为 startTime <= x < endTime。
//
// 实现 MyCalendarTwo 类：
//
// - MyCalendarTwo() 初始化日历对象。
//
// - boolean book(int startTime, int endTime) 如果可以将日程安排成功添加到日历中而不会导致三重预订，返回 true。否则，返回 false 并且不要将该日程安排添加到日历中。
//
// 示例 1：
//
// 输入：
// ["MyCalendarTwo", "book", "book", "book", "book", "book", "book"]
// [[], [10, 20], [50, 60], [10, 40], [5, 15], [5, 10], [25, 55]]
// 输出：
// [null, true, true, true, false, true, true]
//
// 解释：
// MyCalendarTwo myCalendarTwo = new MyCalendarTwo();
// myCalendarTwo.book(10, 20); // 返回 True，能够预定该日程。
// myCalendarTwo.book(50, 60); // 返回 True，能够预定该日程。
// myCalendarTwo.book(10, 40); // 返回 True，该日程能够被重复预定。
// myCalendarTwo.book(5, 15); // 返回 False，该日程导致了三重预定，所以不能预定。
// myCalendarTwo.book(5, 10); // 返回 True，能够预定该日程，因为它不使用已经双重预订的时间 10。
// myCalendarTwo.book(25, 55); // 返回 True，能够预定该日程，因为时间段 [25, 40) 将被第三个日程重复预定，时间段 [40, 50) 将被单独预定，而时间段 [50, 55) 将被第二个日程重复预定。
//
// 提示：
//
// - 0 <= start < end <= 10^9
//
// - 最多调用 book 1000 次。
//
// 【算法思路】
// 时间坐标可达 10^9，采用动态开点线段树在值域 [1, 10^9 + 1] 上维护区间最大重叠次数 v 与懒标记 add。
// 为避免坐标 0 的边界问题，将半开区间 [startTime, endTime) 整体右移 1 映射为闭区间 [startTime + 1, endTime]。
// 预订前先 query 该区间最大值，若 >= 2 则再加 1 会三重重叠，直接返回 false；否则执行区间加 1。
//
// 【图示推演】
// 根节点 [1, 1e9+1] (v=0, add=0)
// book(10, 20) -> 查 [11, 20] 最大值 0 < 2 -> 修改 [11, 20] += 1
// book(10, 40) -> 查 [11, 40] 最大值 1 < 2 -> 修改 [11, 40] += 1 ([11,20] 变为 2)
// book(5, 15)  -> 查 [6, 15] 与 [11, 15] 重叠得最大值 2 >= 2 -> 拒绝返回 false
//
// 【复杂度分析】
// 时间复杂度 O(n log U)，空间复杂度 O(n log U)，其中 n 为预订次数，U = 10^9。
// ============================================================================
// clang-format on

class Node {
public:
    int l, r, mid, v, add;
    Node* left;
    Node* right;

    Node(int l, int r)
        : l(l)
        , r(r)
        , mid((l + r) >> 1)
        , v(0)
        , add(0)
        , left(nullptr)
        , right(nullptr) {}
};

class SegmentTree {
public:
    Node* root;

    SegmentTree() {
        root = new Node(1, 1e9 + 1);
    }

    void modify(int l, int r, int v, Node* node = nullptr) {
        if (l > r) {
            return;
        }
        if (node == nullptr) {
            node = root;
        }

        // 当前节点区间被目标区间完全覆盖时，直接更新最大值并打上懒标记
        if (node->l >= l && node->r <= r) {
            node->v += v;
            node->add += v;
            return;
        }
        pushdown(node);
        if (l <= node->mid) {
            modify(l, r, v, node->left);
        }
        if (r > node->mid) {
            modify(l, r, v, node->right);
        }
        pushup(node);
    }

    int query(int l, int r, Node* node = nullptr) {
        if (l > r) {
            return 0;
        }
        if (node == nullptr) {
            node = root;
        }

        if (node->l >= l && node->r <= r) {
            return node->v;
        }
        // 下传懒标记并动态创建左右子节点后递归查询区间最大值
        pushdown(node);
        int v = 0;
        if (l <= node->mid) {
            v = max(v, query(l, r, node->left));
        }
        if (r > node->mid) {
            v = max(v, query(l, r, node->right));
        }
        return v;
    }

private:
    void pushup(Node* node) {
        node->v = max(node->left->v, node->right->v);
    }

    void pushdown(Node* node) {
        if (node->left == nullptr) {
            node->left = new Node(node->l, node->mid);
        }
        if (node->right == nullptr) {
            node->right = new Node(node->mid + 1, node->r);
        }
        if (node->add) {
            node->left->v += node->add;
            node->right->v += node->add;
            node->left->add += node->add;
            node->right->add += node->add;
            node->add = 0;
        }
    }
};

class MyCalendarTwo {
public:
    SegmentTree tree;

    MyCalendarTwo() {}

    bool book(int startTime, int endTime) {
        // 右移一位转为闭区间 [startTime+1, endTime] 查询当前最大预订次数
        if (tree.query(startTime + 1, endTime) >= 2) {
            return false;
        }
        tree.modify(startTime + 1, endTime, 1);
        return true;
    }
};

/**
 * Your MyCalendarTwo object will be instantiated and called as such:
 * MyCalendarTwo* obj = new MyCalendarTwo();
 * bool param_1 = obj->book(startTime,endTime);
 */
