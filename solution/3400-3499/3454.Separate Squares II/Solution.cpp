// clang-format off
// ============================================================================
// 3454. 分割正方形 II - 方法一：扫描线 + 线段树
//
// 【算法思路】
// 与 I 不同，重叠区域只统计一次，属于经典的矩形面积并问题。将每个正方形拆成下边 (y1, x1, x2, +1) 与上边 (y2, x1, x2, -1) 两条扫描事件并按 y 升序排序。
// 对所有 x 坐标离散化并建立线段树，每个节点维护区间被覆盖次数 cnt 与有效覆盖长度 length；无需懒标记，pushup 时若 cnt > 0 则 length 为整段实际长度，否则由左右子节点合并。
// 第一遍扫描累加相邻事件间面积 (y - y0) * tree.query() 得到总并面积 area；第二遍扫描在累计面积首次达到 target = area / 2 时，按当前覆盖长度线性插值返回 y0 + (target - area) / curLen。
//
// 【图示推演】
// 示例: squares = [[0, 0, 2], [1, 1, 1]]
// 离散化 x = [0, 1, 2], 事件按 y 排序: y=0(+[0,2]), y=1(+[1,2]), y=2(-[0,2], -[1,2])
//   [0, 1]: 覆盖长度 2, 面积增量 2
//   [1, 2]: 覆盖长度 2, 面积增量 2 -> 总并面积 4, target = 2
// 第二遍扫描在 y=1 处累计面积刚好达 2 -> 返回 1.00000。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序事件点及 2n 次线段树区间更新均为 O(n log n)。
// 空间复杂度：O(n)，用于存储离散化坐标、事件列表与线段树节点。
// ============================================================================
// clang-format on

struct Node {
    int l = 0, r = 0, cnt = 0;
    int length = 0;
};

class SegmentTree {
private:
    vector<Node> tr;
    vector<int> nums;

    void build(int u, int l, int r) {
        tr[u].l = l;
        tr[u].r = r;
        if (l != r) {
            int mid = (l + r) >> 1;
            build(u << 1, l, mid);
            build(u << 1 | 1, mid + 1, r);
        }
    }

    void pushup(int u) {
        // 若当前区间被完全覆盖至少一次，直接取离散化后的实际长度；否则合并子区间
        if (tr[u].cnt > 0) {
            tr[u].length = nums[tr[u].r + 1] - nums[tr[u].l];
        } else if (tr[u].l == tr[u].r) {
            tr[u].length = 0;
        } else {
            tr[u].length = tr[u << 1].length + tr[u << 1 | 1].length;
        }
    }

public:
    SegmentTree(const vector<int>& nums)
        : nums(nums) {
        int n = (int) nums.size() - 1;
        tr.assign(n << 2, Node());
        build(1, 0, n - 1);
    }

    void modify(int u, int l, int r, int k) {
        if (tr[u].l >= l && tr[u].r <= r) {
            tr[u].cnt += k;
        } else {
            int mid = (tr[u].l + tr[u].r) >> 1;
            if (l <= mid) modify(u << 1, l, r, k);
            if (r > mid) modify(u << 1 | 1, l, r, k);
        }
        pushup(u);
    }

    int query() const {
        return tr[1].length;
    }
};

class Solution {
public:
    double separateSquares(vector<vector<int>>& squares) {
        set<int> xs;
        vector<array<int, 4>> segs;

        for (auto& sq : squares) {
            int x1 = sq[0], y1 = sq[1], l = sq[2];
            int x2 = x1 + l, y2 = y1 + l;
            xs.insert(x1);
            xs.insert(x2);
            segs.push_back({y1, x1, x2, 1});
            segs.push_back({y2, x1, x2, -1});
        }

        sort(segs.begin(), segs.end(), [](const auto& a, const auto& b) {
            return a[0] < b[0];
        });

        vector<int> st;
        st.reserve(xs.size());
        for (int x : xs) st.push_back(x);

        SegmentTree tree(st);

        unordered_map<int, int> d;
        d.reserve(st.size() * 2);
        for (int i = 0; i < (int) st.size(); i++) d[st[i]] = i;

        double area = 0.0;
        int y0 = 0;
        // 第一遍扫描线：累加各水平条带的面积求总并面积
        for (auto& s : segs) {
            int y = s[0], x1 = s[1], x2 = s[2], k = s[3];
            area += (double) (y - y0) * tree.query();
            tree.modify(1, d[x1], d[x2] - 1, k);
            y0 = y;
        }

        double target = area / 2.0;
        area = 0.0;
        y0 = 0;
        for (auto& s : segs) {
            int y = s[0], x1 = s[1], x2 = s[2], k = s[3];
            double t = (double) (y - y0) * tree.query();
            // 第二遍扫描线：定位跨越 target = area / 2 的条带并线性插值求精确 y 坐标
            if (area + t >= target) {
                return y0 + (target - area) / tree.query();
            }
            area += t;
            tree.modify(1, d[x1], d[x2] - 1, k);
            y0 = y;
        }

        return 0.0;
    }
};
