// clang-format off
// ============================================================================
// 315. 计算右侧小于当前元素的个数 - 方法二：离散化 + 线段树
//
// 【题目描述】
// 给你一个整数数组 nums ，按要求返回一个新数组 counts 。数组 counts 有该性质： counts[i] 的值是 nums[i] 右侧小于 nums[i] 的元素的数量。
//
// 示例 1：
//
// 输入：nums = [5,2,6,1]
// 输出：[2,1,1,0]
// 解释：
// 5 的右侧有 2 个更小的元素 (2 和 1)
// 2 的右侧仅有 1 个更小的元素 (1)
// 6 的右侧有 1 个更小的元素 (1)
// 1 的右侧有 0 个更小的元素
//
// 示例 2：
//
// 输入：nums = [-1]
// 输出：[0]
//
// 示例 3：
//
// 输入：nums = [-1,-1]
// 输出：[0,0]
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - -10^4 <= nums[i] <= 10^4
//
// 【算法思路】
// 与方法一相同，先将原数组去重并排序得到 1..k 的离散化值域映射。
// 在值域 [1, k] 上建立一棵线段树维护各排名出现频次之和。从右向左逆序遍历 nums，设当前元素排名为 x：
// 查询区间 [1, x - 1] 的节点频次和即为右侧严格小于 nums[i] 的元素数量，同时将排名 x 处的计数加 1（tree.modify(1, x, 1)）。
//
// 【图示推演】
// 示例：nums = [5, 2, 6, 1]，离散化值域 [1, 4]
// i=3 (1->1): 改位置1为1, 查[1,0]=0 -> ans[3]=0
// i=2 (6->4): 改位置4为1, 查[1,3]=1 -> ans[2]=1
// i=1 (2->2): 改位置2为1, 查[1,1]=1 -> ans[1]=1
// i=0 (5->3): 改位置3为1, 查[1,2]=2 -> ans[0]=2
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，离散化排序与 n 次线段树单点加 1、区间求和均为 O(n log n)。
// - 空间复杂度：O(n)，4n 大小的线段树及离散化结构占线性空间。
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
        // 线段树单点频次累加并向父节点 pushup 汇总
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
        // 若节点区间完全被查询区间包含则直接返回频次和
        if (tr[u]->l >= l && tr[u]->r <= r) return tr[u]->v;
        int mid = (tr[u]->l + tr[u]->r) >> 1;
        int v = 0;
        if (l <= mid) v += query(u << 1, l, r);
        if (r > mid) v += query(u << 1 | 1, l, r);
        return v;
    }
};

class Solution {
public:
    vector<int> countSmaller(vector<int>& nums) {
        unordered_set<int> s(nums.begin(), nums.end());
        vector<int> alls(s.begin(), s.end());
        sort(alls.begin(), alls.end());
        unordered_map<int, int> m;
        int n = alls.size();
        for (int i = 0; i < n; ++i) m[alls[i]] = i + 1;
        SegmentTree* tree = new SegmentTree(n);
        vector<int> ans(nums.size());
        for (int i = nums.size() - 1; i >= 0; --i) {
            int x = m[nums[i]];
            // 逆序遍历数组：更新排名 x 计数并查询 [1, x - 1] 区间和
            tree->modify(1, x, 1);
            ans[i] = tree->query(1, 1, x - 1);
        }
        return ans;
    }
};