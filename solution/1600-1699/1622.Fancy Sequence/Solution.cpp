// clang-format off
// ============================================================================
// 1622. 奇妙序列 - 方法一：动态开点线段树
// 【算法思路】
// append 在末尾插入新值，addAll 与 multAll 对当前前缀 [1, n] 统一做区间加和区间乘，getIndex 做单点查询，可用动态开点线段树在 [1, 10^5] 上维护。
// 每个节点维护区间和 v 以及乘法懒标记 mul、加法懒标记 add（语义为先乘 mul 再加 add）；合并新标记 (m2, a2) 时更新为 mul' = mul * m2，add' = add * m2 + a2，下传时按相同规则作用到左右子节点。
// 【图示推演】
// 以 append(2) -> addAll(3) -> append(7) -> multAll(2) 为例：
// append(2): n=1, modify(1,1, mul=1, add=2) -> [2]
// addAll(3): modify(1,1, mul=1, add=3) -> 节点 [1,1] 变为 5
// append(7): n=2, modify(2,2, mul=1, add=7) -> [5, 7]
// multAll(2): modify(1,2, mul=2, add=0) -> 标记下传后 getIndex(0)=10, getIndex(1)=14
// 【复杂度分析】
// 时间复杂度：单次操作 O(log N)，总复杂度 O(m log N)，其中 N = 10^5，m 为操作次数。
// 空间复杂度：O(m log N)，动态开点仅创建访问到的树节点。
// ============================================================================
// clang-format on

const int MOD = 1e9 + 7;

class Node {
public:
    Node* left = nullptr;
    Node* right = nullptr;
    int l, r, mid;
    long long v = 0, add = 0, mul = 1;

    Node(int l, int r)
        : l(l)
        , r(r)
        , mid((l + r) >> 1) {}
};

class SegmentTree {
public:
    SegmentTree()
        : root(new Node(1, 1e5 + 1)) {}

    void modify(int l, int r, int mul, int add) {
        modify(l, r, mul, add, root);
    }

    int query(int l, int r) {
        return query(l, r, root);
    }

private:
    Node* root;

    void modify(int l, int r, int mul, int add, Node* node) {
        if (l > r) {
            return;
        }
        if (node->l >= l && node->r <= r) {
            apply(node, mul, add);
            return;
        }
        pushdown(node);
        if (l <= node->mid) {
            modify(l, r, mul, add, node->left);
        }
        if (r > node->mid) {
            modify(l, r, mul, add, node->right);
        }
        pushup(node);
    }

    int query(int l, int r, Node* node) {
        if (l > r) {
            return 0;
        }
        if (node->l >= l && node->r <= r) {
            return node->v;
        }
        pushdown(node);
        int v = 0;
        if (l <= node->mid) {
            v = (v + query(l, r, node->left)) % MOD;
        }
        if (r > node->mid) {
            v = (v + query(l, r, node->right)) % MOD;
        }
        return v;
    }

    void apply(Node* node, long long mul, long long add) {
        // 先乘后加更新区间和与懒标记：(x*m1+a1)*m2+a2 = x*(m1*m2)+(a1*m2+a2)
        node->v = (node->v * mul + (node->r - node->l + 1) * add) % MOD;
        node->add = (node->add * mul + add) % MOD;
        node->mul = node->mul * mul % MOD;
    }

    void pushup(Node* node) {
        node->v = (node->left->v + node->right->v) % MOD;
    }

    void pushdown(Node* node) {
        if (!node->left) {
            node->left = new Node(node->l, node->mid);
        }
        if (!node->right) {
            node->right = new Node(node->mid + 1, node->r);
        }
        if (node->add || node->mul != 1) {
            // 将当前节点的乘加懒标记下传给左右子节点并重置自身标记
            apply(node->left, node->mul, node->add);
            apply(node->right, node->mul, node->add);
            node->add = 0;
            node->mul = 1;
        }
    }
};

class Fancy {
public:
    void append(int val) {
        ++n;
        tree.modify(n, n, 1, val);
    }

    void addAll(int inc) {
        tree.modify(1, n, 1, inc);
    }

    void multAll(int m) {
        // 区间乘等价于 mul=m, add=0 的统一修改
        tree.modify(1, n, m, 0);
    }

    int getIndex(int idx) {
        return idx >= n ? -1 : tree.query(idx + 1, idx + 1);
    }

private:
    int n = 0;
    SegmentTree tree;
};
