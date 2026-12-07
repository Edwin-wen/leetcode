// clang-format off
// ============================================================================
// 715. Range 模块 - 方法一：动态开点线段树
//
// 【题目描述】
// Range模块是跟踪数字范围的模块。设计一个数据结构来跟踪表示为 半开区间 的范围并查询它们。
//
// 半开区间 [left, right) 表示所有 left <= x < right 的实数 x 。
//
// 实现 RangeModule 类:
//
// - RangeModule() 初始化数据结构的对象。
//
// - void addRange(int left, int right) 添加 半开区间 [left, right)，跟踪该区间中的每个实数。添加与当前跟踪的数字部分重叠的区间时，应当添加在区间 [left, right) 中尚未跟踪的任何数字到该区间中。
//
// - boolean queryRange(int left, int right) 只有在当前正在跟踪区间 [left, right) 中的每一个实数时，才返回 true ，否则返回 false 。
//
// - void removeRange(int left, int right) 停止跟踪 半开区间 [left, right) 中当前正在跟踪的每个实数。
//
// 示例 1：
//
// 输入
// ["RangeModule", "addRange", "removeRange", "queryRange", "queryRange", "queryRange"]
// [[], [10, 20], [14, 16], [10, 14], [13, 15], [16, 17]]
// 输出
// [null, null, null, true, false, true]
//
// 解释
// RangeModule rangeModule = new RangeModule();
// rangeModule.addRange(10, 20);
// rangeModule.removeRange(14, 16);
// rangeModule.queryRange(10, 14); 返回 true （区间 [10, 14) 中的每个数都正在被跟踪）
// rangeModule.queryRange(13, 15); 返回 false（未跟踪区间 [13, 15) 中像 14, 14.03, 14.17 这样的数字）
// rangeModule.queryRange(16, 17); 返回 true （尽管执行了删除操作，区间 [16, 17) 中的数字 16 仍然会被跟踪）
//
// 提示：
//
// - 1 <= left < right <= 10^9
//
// - 在单个测试用例中，对 addRange 、 queryRange 和 removeRange 的调用总数不超过 10^4 次
//
// 【算法思路】
// 题目中区间端点范围为 [1, 10^9]，直接开静态数组无法容纳；而且每个操作针对实数半开区间 [left, right)。由于所有端点均为整数，对于实数半开区间 [left, right) 上的连续整数点覆盖问题，恰好等价于维护离散整数闭区间 [left, right - 1] 是否被完全覆盖。
// 使用「动态开点线段树 + 懒标记」维护区间覆盖状态：
// - 节点布尔值 v 表示该节点对应整段区间是否「全部」处于跟踪状态（父节点 v = left.v && right.v）；
// - 懒标记 add 取值 1（整段覆盖）、-1（整段清空）或 0（无待下传标记）；
// - addRange / removeRange 分别调用 modify(left, right - 1, 1 / -1) 区间赋值并向上 pushup；
// - queryRange 调用 query(left, right - 1)，命中整段直接返回 node.v，否则下传懒标记并将左右子区间查询结果按逻辑与（&&）合并。
//
// 【图示推演】
// 示例：addRange(10, 20) -> removeRange(14, 16) -> queryRange(10, 14) -> queryRange(13, 15)
// 转为整数闭区间操作：
// 1) modify(10, 19, +1): [10, 19] 置为 true
// 2) modify(14, 15, -1): [10, 13]=true, [14, 15]=false, [16, 19]=true
// 3) query(10, 13): 全部覆盖 -> true
// 4) query(13, 14): 13 为 true 且 14 为 false -> true && false = false
//
// 【复杂度分析】
// - 时间复杂度：每次 addRange、queryRange、removeRange 耗时均为 O(log C)，其中 C = 10^9 为值域上界。
// - 空间复杂度：O(m log C)，其中 m 为操作次数，每次操作最多动态开出 O(log C) 个新节点。
//
// 【语言实现说明】
// C++ 实现为 Node 提供了基于自由链表的对象内存池 CachedObj，批量预分配节点以降低动态开点频繁 new 带来的性能开销。
// ============================================================================
// clang-format on

template <class T>
class CachedObj {
public:
    // 对象内存池重载 operator new，从空闲链表分配 Node 以减少频繁堆分配开销
    void* operator new(size_t s) {
        if (!head) {
            T* a = new T[SIZE];
            for (size_t i = 0; i < SIZE; ++i)
                add(a + i);
        }
        T* p = head;
        head = head->CachedObj<T>::next;
        return p;
    }
    void operator delete(void* p, size_t) {
        if (p) add(static_cast<T*>(p));
    }
    virtual ~CachedObj() {}

protected:
    T* next;

private:
    static T* head;
    static const size_t SIZE;
    static void add(T* p) {
        p->CachedObj<T>::next = head;
        head = p;
    }
};
template <class T>
T* CachedObj<T>::head = 0;
template <class T>
const size_t CachedObj<T>::SIZE = 10000;
class Node : public CachedObj<Node> {
public:
    Node* left;
    Node* right;
    int add;
    bool v;
};

class SegmentTree {
private:
    Node* root;

public:
    SegmentTree() {
        root = new Node();
    }

    void modify(int left, int right, int v) {
        modify(left, right, v, 1, 1e9, root);
    }

    void modify(int left, int right, int v, int l, int r, Node* node) {
        // 区间被完全覆盖时，直接置状态 v 并打上区间赋值懒标记（1 添加 / -1 移除）
        if (l >= left && r <= right) {
            node->v = v == 1;
            node->add = v;
            return;
        }
        pushdown(node);
        int mid = (l + r) >> 1;
        if (left <= mid) modify(left, right, v, l, mid, node->left);
        if (right > mid) modify(left, right, v, mid + 1, r, node->right);
        pushup(node);
    }

    bool query(int left, int right) {
        return query(left, right, 1, 1e9, root);
    }

    bool query(int left, int right, int l, int r, Node* node) {
        // 查询整段完全包含时直接返回节点覆盖标志，否则下推标记取左右子区间逻辑与
        if (l >= left && r <= right) return node->v;
        pushdown(node);
        int mid = (l + r) >> 1;
        bool v = true;
        if (left <= mid) v = v && query(left, right, l, mid, node->left);
        if (right > mid) v = v && query(left, right, mid + 1, r, node->right);
        return v;
    }

    void pushup(Node* node) {
        // 仅当左右子区间均完全覆盖时父区间才算完全覆盖
        node->v = node->left && node->left->v && node->right && node->right->v;
    }

    void pushdown(Node* node) {
        if (!node->left) node->left = new Node();
        if (!node->right) node->right = new Node();
        if (node->add) {
            node->left->add = node->right->add = node->add;
            node->left->v = node->right->v = node->add == 1;
            node->add = 0;
        }
    }
};

class RangeModule {
public:
    SegmentTree* tree;

    RangeModule() {
        tree = new SegmentTree();
    }

    void addRange(int left, int right) {
        // 将半开区间 [left, right) 转为整数闭区间 [left, right - 1] 交给线段树处理
        tree->modify(left, right - 1, 1);
    }

    bool queryRange(int left, int right) {
        return tree->query(left, right - 1);
    }

    void removeRange(int left, int right) {
        tree->modify(left, right - 1, -1);
    }
};

/**
 * Your RangeModule object will be instantiated and called as such:
 * RangeModule* obj = new RangeModule();
 * obj->addRange(left,right);
 * bool param_2 = obj->queryRange(left,right);
 * obj->removeRange(left,right);
 */