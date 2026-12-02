// clang-format off
// ============================================================================
// 2276. 统计区间中的整数数目 - 方法一：线段树（动态开点）
//
// 【算法思路】
// 坐标范围高达 [1, 10^9]，无法预先建树，采用动态开点线段树按需创建子节点。
// 每个节点维护所辖区间 [l, r] 内已被覆盖的整数个数 v，以及区间全覆盖懒标记 add。
// add(left, right) 将区间 [left, right] 标记为全覆盖（v = r - l + 1）并在递归访问子节点前通过 pushdown 动态开点及下传懒标记；count() 直接查询根节点覆盖总数。
//
// 【图示推演】
// 操作序列：add(2,3), add(7,10), count(), add(5,8), count()：
//   add(2,3)  -> [2,3] 覆盖数 = 2，根 v = 2
//   add(7,10) -> [7,10] 覆盖数 = 4，根 v = 6 -> count() 返回 6
//   add(5,8)  -> [5,6] 新增 2，[7,8] 已覆盖不重复计 -> 根 v = 8 -> count() 返回 8
//
// 【复杂度分析】
// 时间复杂度：单次 add 为 O(log n)，单次 count 为 O(1) 或 O(log n)，其中 n = 10^9 为值域范围。
// 空间复杂度：O(m log n)，其中 m 为 add 操作次数，每次最多动态创建 O(log n) 个节点。
// ============================================================================
// clang-format on

class Node {
public:
    Node(int l, int r)
        : l(l)
        , r(r)
        , mid((l + r) / 2)
        , v(0)
        , add(0)
        , left(nullptr)
        , right(nullptr) {}

    int l, r, mid, v, add;
    Node* left;
    Node* right;
};

class SegmentTree {
public:
    SegmentTree()
        : root(new Node(1, 1000000001)) {}

    void modify(int l, int r, int v, Node* node = nullptr) {
        if (node == nullptr) {
            node = root;
        }
        if (l > r) {
            return;
        }
        // 当前节点区间完全被 [l, r] 覆盖，直接置满并打上懒标记
        if (node->l >= l && node->r <= r) {
            node->v = node->r - node->l + 1;
            node->add = v;
            return;
        }
        // 下传懒标记并在需要时动态创建左右子节点
        pushdown(node);
        if (l <= node->mid) {
            modify(l, r, v, node->left);
        }
        if (r > node->mid) {
            modify(l, r, v, node->right);
        }
        // 回溯时汇总左右子节点的已覆盖整数数量
        pushup(node);
    }

    int query(int l, int r, Node* node = nullptr) {
        if (node == nullptr) {
            node = root;
        }
        if (l > r) {
            return 0;
        }
        if (node->l >= l && node->r <= r) {
            return node->v;
        }
        pushdown(node);
        int v = 0;
        if (l <= node->mid) {
            v += query(l, r, node->left);
        }
        if (r > node->mid) {
            v += query(l, r, node->right);
        }
        return v;
    }

private:
    Node* root;

    void pushup(Node* node) {
        node->v = node->left->v + node->right->v;
    }

    void pushdown(Node* node) {
        if (node->left == nullptr) {
            node->left = new Node(node->l, node->mid);
        }
        if (node->right == nullptr) {
            node->right = new Node(node->mid + 1, node->r);
        }
        if (node->add != 0) {
            Node* left = node->left;
            Node* right = node->right;
            left->add = node->add;
            right->add = node->add;
            left->v = left->r - left->l + 1;
            right->v = right->r - right->l + 1;
            node->add = 0;
        }
    }
};

class CountIntervals {
public:
    CountIntervals() {}

    void add(int left, int right) {
        tree.modify(left, right, 1);
    }

    int count() {
        return tree.query(1, 1000000000);
    }

private:
    SegmentTree tree;
};

/**
 * Your CountIntervals object will be instantiated and called as such:
 * CountIntervals* obj = new CountIntervals();
 * obj->add(left,right);
 * int param_2 = obj->count();
 */