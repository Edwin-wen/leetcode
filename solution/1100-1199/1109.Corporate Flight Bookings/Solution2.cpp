// clang-format off
// ============================================================================
// 1109. 航班预订统计 - 方法二：树状数组 + 差分思想
// 【算法思路】
// 结合差分思想与树状数组（Binary Indexed Tree）：对每条预订 [first, last, seats]，在树状数组的 first 位置单点加 seats，在 last + 1 位置单点减 seats。
// 树状数组支持 O(log n) 的单点更新与前缀和查询，最终对每个位置 i = 1..n 查询前缀和，即得到第 i 个航班的座位总数。
// 【图示推演】
// 树状数组维护差分序列（1-based）：
// update(first, +seats)   ──> 沿 x += x & -x 向上更新节点 c[x]
// update(last+1, -seats)  ──> 沿 x += x & -x 抵消区间右端之后的增量
// query(i)                ──> 沿 x -= x & -x 累加前缀和，得第 i 个航班座位数
// 【复杂度分析】
// 时间复杂度：O((m + n) log n)，其中 n 为航班数，m 为预订记录数。
// 空间复杂度：O(n)，用于存储树状数组 c。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
public:
    BinaryIndexedTree(int _n)
        : n(_n)
        , c(_n + 1) {}

    void update(int x, int delta) {
        while (x <= n) {
            c[x] += delta;
            // 按 lowbit 向上更新覆盖 x 的所有树状数组节点
            x += x & -x;
        }
    }

    int query(int x) {
        int s = 0;
        while (x) {
            s += c[x];
            // 按 lowbit 向下累加前缀和
            x -= x & -x;
        }
        return s;
    }

private:
    int n;
    vector<int> c;
};

class Solution {
public:
    vector<int> corpFlightBookings(vector<vector<int>>& bookings, int n) {
        BinaryIndexedTree* tree = new BinaryIndexedTree(n);
        for (auto& e : bookings) {
            int first = e[0], last = e[1], seats = e[2];
            // 差分思想：在 first 处加 seats
            tree->update(first, seats);
            // 差分思想：在 last+1 处减 seats
            tree->update(last + 1, -seats);
        }
        vector<int> ans(n);
        for (int i = 0; i < n; ++i) {
            // 查询前缀和 [1..i+1]，即第 i+1 个航班座位数
            ans[i] = tree->query(i + 1);
        }
        return ans;
    }
};