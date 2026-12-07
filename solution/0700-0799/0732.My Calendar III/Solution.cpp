// clang-format off
// ============================================================================
// 732. 我的日程安排表 III - 方法一：动态开点线段树
//
// 【题目描述】
// 当 k 个日程存在一些非空交集时（即, k 个日程包含了一些相同时间），就会产生 k 次预订。
//
// 给你一些日程安排 [startTime, endTime) ，请你在每个日程安排添加后，返回一个整数 k ，表示所有先前日程安排会产生的最大 k 次预订。
//
// 实现一个 MyCalendarThree 类来存放你的日程安排，你可以一直添加新的日程安排。
//
// - MyCalendarThree() 初始化对象。
//
// - int book(int startTime, int endTime) 返回一个整数 k ，表示日历中存在的 k 次预订的最大值。
//
// 示例：
//
// 输入：
// ["MyCalendarThree", "book", "book", "book", "book", "book", "book"]
// [[], [10, 20], [50, 60], [10, 40], [5, 15], [5, 10], [25, 55]]
// 输出：
// [null, 1, 1, 2, 3, 3, 3]
//
// 解释：
// MyCalendarThree myCalendarThree = new MyCalendarThree();
// myCalendarThree.book(10, 20); // 返回 1 ，第一个日程安排可以预订并且不存在相交，所以最大 k 次预订是 1 次预订。
// myCalendarThree.book(50, 60); // 返回 1 ，第二个日程安排可以预订并且不存在相交，所以最大 k 次预订是 1 次预订。
// myCalendarThree.book(10, 40); // 返回 2 ，第三个日程安排 [10, 40) 与第一个日程安排相交，所以最大 k 次预订是 2 次预订。
// myCalendarThree.book(5, 15); // 返回 3 ，剩下的日程安排的最大 k 次预订是 3 次预订。
// myCalendarThree.book(5, 10); // 返回 3
// myCalendarThree.book(25, 55); // 返回 3
//
// 提示：
//
// - 0 <= startTime < endTime <= 10^9
//
// - 每个测试用例，调用 book 函数最多不超过 400次
//
// 【算法思路】
// 由于时间坐标范围达到 [0, 10^9]，使用动态开点线段树在 [1, 10^9 + 1] 上维护区间最大覆盖次数 v 与懒标记 add。
// 每次调用 book(start, end) 都会接受该预订，把半开区间 [start, end) 映射为闭区间 [start + 1, end] 并执行区间加 1。
// 修改完成后直接查询整棵线段树根节点覆盖范围 [1, 10^9 + 1] 的最大值，即为当前全局最大 k 次预订。
//
// 【图示推演】
// 根节点 [1, 1e9+1] (v=0)
// 1. book(10, 20) -> [11, 20] += 1 -> 全局 max = 1
// 2. book(50, 60) -> [51, 60] += 1 -> 全局 max = 1
// 3. book(10, 40) -> [11, 40] += 1 -> [11, 20] 升至 2 -> 全局 max = 2
// 4. book(5, 15)  -> [6, 15]  += 1 -> [11, 15] 升至 3 -> 全局 max = 3
//
// 【复杂度分析】
// 时间复杂度 O(n log U)，空间复杂度 O(n log U)，其中 n 为调用次数，U = 10^9。
// ============================================================================
// clang-format on

class Node {
public:
    Node* left;
    Node* right;
    int l;
    int r;
    int mid;
    int v;
    int add;

    Node(int l, int r) {
        this->l = l;
        this->r = r;
        this->mid = (l + r) >> 1;
        this->left = this->right = nullptr;
        v = add = 0;
    }
};

class SegmentTree {
private:
    Node* root;

public:
    SegmentTree() {
        root = new Node(1, 1e9 + 1);
    }

    void modify(int l, int r, int v) {
        modify(l, r, v, root);
    }

    void modify(int l, int r, int v, Node* node) {
        if (l > r) {
            return;
        }
        // 当前节点区间完全包含于修改区间内，直接累加最大值与懒标记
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

    int query(int l, int r) {
        return query(l, r, root);
    }

    int query(int l, int r, Node* node) {
        if (l > r) {
            return 0;
        }
        if (node->l >= l && node->r <= r) return node->v;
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

    void pushup(Node* node) {
        node->v = max(node->left->v, node->right->v);
    }

    // 动态创建左右子节点，并将父节点懒标记下推至子区间
    void pushdown(Node* node) {
        if (!node->left) {
            node->left = new Node(node->l, node->mid);
        }
        if (!node->right) {
            node->right = new Node(node->mid + 1, node->r);
        }
        if (node->add) {
            Node* left = node->left;
            Node* right = node->right;
            left->v += node->add;
            right->v += node->add;
            left->add += node->add;
            right->add += node->add;
            node->add = 0;
        }
    }
};

class MyCalendarThree {
public:
    SegmentTree* tree;

    MyCalendarThree() {
        tree = new SegmentTree();
    }

    int book(int start, int end) {
        // 将 [start, end) 映射为 [start + 1, end] 执行区间加 1 并查询全局最大值
        tree->modify(start + 1, end, 1);
        return tree->query(1, 1e9 + 1);
    }
};

/**
 * Your MyCalendarThree object will be instantiated and called as such:
 * MyCalendarThree* obj = new MyCalendarThree();
 * int param_1 = obj->book(start,end);
 */
