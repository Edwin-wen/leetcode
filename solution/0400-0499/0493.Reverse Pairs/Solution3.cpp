// clang-format off
// ============================================================================
// 493. 翻转对 - 方法三：离散化 + 线段树
//
// 【题目描述】
// 给定一个数组 nums ，如果 i < j 且 nums[i] > 2*nums[j] 我们就将 (i, j) 称作一个重要翻转对。
//
// 你需要返回给定数组中的重要翻转对的数量。
//
// 示例 1:
//
// 输入: [1,3,2,3,1]
// 输出: 2
//
// 示例 2:
//
// 输入: [2,4,3,5,1]
// 输出: 3
//
// 注意:
//
// - 给定数组的长度不会超过50000。
//
// - 输入数组中的所有数字都在32位整数的表示范围内。
//
// 【算法思路】
// 先将所有 nums[i] 与 2 * nums[i] 共同去重排序完成离散化映射，随后建立维护值域频次和的动态区间线段树。
// 倒序遍历 nums：对每个 nums[i]，查询线段树区间 [1, rank(nums[i]) - 1] 的元素总数累加到答案，再将 rank(2 * nums[i]) 位置频次加一并向上 pushup。
//
// 【图示推演】
// 离散化值域 [1..M] 对应线段树根节点区间：
// 倒序到位置 i 时，树内恰好存有所有 j > i 的 2 * nums[j] 频次
// query(1, 1, rank(nums[i]) - 1) -> 统计所有 2 * nums[j] < nums[i] 的计数
// modify(1, rank(2 * nums[i]), +1) -> 计入当前位置供更左侧元素查询
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)。
// ============================================================================
// clang-format on

class Node {
public:
    int l;
    int r;
    int v;
};

class SegmentTree {
public:
    vector<Node*> tr;

    SegmentTree(int n) {
        tr.resize(4 * n);
        for (int i = 0; i < tr.size(); ++i) tr[i] = new Node();
        build(1, 1, n);
    }

    void build(int u, int l, int r) {
        tr[u]->l = l;
        tr[u]->r = r;
        if (l == r) return;
        int mid = (l + r) >> 1;
        build(u << 1, l, mid);
        build(u << 1 | 1, mid + 1, r);
    }

    void modify(int u, int x, int v) {
        if (tr[u]->l == x && tr[u]->r == x) {
            tr[u]->v += v;
            return;
        }
        int mid = (tr[u]->l + tr[u]->r) >> 1;
        if (x <= mid)
            modify(u << 1, x, v);
        else
            modify(u << 1 | 1, x, v);
        pushup(u);
    }

    void pushup(int u) {
        tr[u]->v = tr[u << 1]->v + tr[u << 1 | 1]->v;
    }

    int query(int u, int l, int r) {
        if (tr[u]->l >= l && tr[u]->r <= r) return tr[u]->v;
        int mid = (tr[u]->l + tr[u]->r) >> 1;
        int v = 0;
        if (l <= mid) v = query(u << 1, l, r);
        if (r > mid) v += query(u << 1 | 1, l, r);
        return v;
    }
};

class Solution {
public:
    int reversePairs(vector<int>& nums) {
        set<long long> s;
        // 联合原值与 2 * num 做有序离散化映射
        for (int num : nums) {
            s.insert(num);
            s.insert(num * 2ll);
        }
        unordered_map<long long, int> m;
        int idx = 0;
        for (long long num : s) m[num] = ++idx;
        SegmentTree* tree = new SegmentTree(m.size());
        int ans = 0;
        for (int i = nums.size() - 1; i >= 0; --i) {
            // 线段树查询 [1, rank(nums[i]) - 1] 区间内的已插入元素和
            ans += tree->query(1, 1, m[nums[i]] - 1);
            // 将 2 * nums[i] 的离散化坐标频次加一并维护父节点和
            tree->modify(1, m[nums[i] * 2ll], 1);
        }
        return ans;
    }
};