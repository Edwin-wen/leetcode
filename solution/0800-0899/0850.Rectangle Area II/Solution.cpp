// clang-format off
// ============================================================================
// 850. 矩形面积 II - 方法一：离散化 + 线段树 + 扫描线
// 【题目描述】
// 给你一个轴对齐的二维数组 rectangles 。 对于 rectangle[i] = [x1, y1, x2, y2]，其中 (x_i1, y_i1) 是该矩形 左下角 的坐标， (x_i2, y_i2) 是该矩形 右上角 的坐标。
//
// 计算平面中所有 rectangles 所覆盖的 总面积 。任何被两个或多个矩形覆盖的区域应只计算 一次 。
//
// 返回 总面积 。因为答案可能太大，返回 10^9 + 7 的 模 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：rectangles = [[0,0,2,2],[1,0,2,3],[1,0,3,1]]
// 输出：6
// 解释：如图所示，三个矩形覆盖了总面积为 6 的区域。
// 从(1,1)到(2,2)，绿色矩形和红色矩形重叠。
// 从(1,0)到(2,3)，三个矩形都重叠。
//
// 示例 2：
//
// 输入：rectangles = [[0,0,1000000000,1000000000]]
// 输出：49
// 解释：答案是 10^18 对 (10^9 + 7) 取模的结果， 即 49 。
//
// 提示：
//
// - 1 <= rectangles.length <= 200
//
// - rectanges[i].length = 4
//
// - 0 <= x_i1, y_i1, x_i2, y_i2 <= 10^9
//
// - x_i1 <= x_i2
//
// - y_i1 <= y_i2
//
// - 所有矩阵面积不为 0。
//
// 【算法思路】
// 将每个矩形拆分为左边界入边事件 (x1, y1, y2, +1) 和右边界出边事件 (x2, y1, y2, -1)，按 x 坐标升序扫描。
// 对所有纵坐标 y 去重排序完成离散化，将相邻 y 值构成的基本区间映射为线段树叶子节点，节点维护覆盖次数 cnt 与有效覆盖长度 length。
// 由于同一矩形的 +1 与 -1 事件成对匹配同一区间，修改时无需懒标记下传；每次扫描到新 x 时，用前一竖条内被覆盖的 y 总长度乘以 Δx 累加面积。
//
// 【图示推演】
// rectangles = [[0,0,2,2], [1,0,2,3], [1,0,3,1]]
// 离散 y 坐标: [0, 1, 2, 3] ─> 3 段基本区间 [0,1], [1,2], [2,3]
// x=0 (入 [0,2]): len = 2
// x=1 (入 [0,3],[0,1]): 加上 Δx=1 ─> 面积 += 2*1=2; len 更新为 3
// x=2 (出 [0,2],[0,3]): 加上 Δx=1 ─> 面积 += 3*1=3; len 更新为 1
// x=3 (出 [0,1]): 加上 Δx=1 ─> 面积 += 1*1=1; 总面积 = 6
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，共 2n 条扫描线事件，每次线段树区间更新耗时 O(log n)。
// 空间复杂度：O(n)，用于存储事件、离散化数组及线段树节点。
// ============================================================================
// clang-format on

class Node {
public:
    int l, r, cnt, length;
};

class SegmentTree {
public:
    vector<Node*> tr;
    vector<int> nums;

    SegmentTree(vector<int>& nums) {
        this->nums = nums;
        int n = nums.size() - 1;
        tr.resize(n << 2);
        for (int i = 0; i < tr.size(); ++i) tr[i] = new Node();
        build(1, 0, n - 1);
    }

    void build(int u, int l, int r) {
        tr[u]->l = l;
        tr[u]->r = r;
        if (l != r) {
            int mid = (l + r) >> 1;
            build(u << 1, l, mid);
            build(u << 1 | 1, mid + 1, r);
        }
    }

    // 完全覆盖目标区间时直接增减覆盖计数 cnt，无需下传懒标记
    void modify(int u, int l, int r, int k) {
        if (tr[u]->l >= l && tr[u]->r <= r)
            tr[u]->cnt += k;
        else {
            int mid = (tr[u]->l + tr[u]->r) >> 1;
            if (l <= mid) modify(u << 1, l, r, k);
            if (r > mid) modify(u << 1 | 1, l, r, k);
        }
        pushup(u);
    }

    int query() {
        return tr[1]->length;
    }

    // cnt > 0 时区间整体有效，否则若非叶子则由左右儿子汇总长度
    void pushup(int u) {
        if (tr[u]->cnt)
            tr[u]->length = nums[tr[u]->r + 1] - nums[tr[u]->l];
        else if (tr[u]->l == tr[u]->r)
            tr[u]->length = 0;
        else
            tr[u]->length = tr[u << 1]->length + tr[u << 1 | 1]->length;
    }
};

class Solution {
public:
    const int mod = 1e9 + 7;

    int rectangleArea(vector<vector<int>>& rectangles) {
        int n = rectangles.size();
        vector<vector<int>> segs(n << 1);
        set<int> ts;
        int i = 0;
        for (auto& e : rectangles) {
            int x1 = e[0], y1 = e[1], x2 = e[2], y2 = e[3];
            segs[i++] = {x1, y1, y2, 1};
            segs[i++] = {x2, y1, y2, -1};
            ts.insert(y1);
            ts.insert(y2);
        // 拆分为入边(+1)与出边(-1)事件，并收集纵坐标进行离散化
        }
        sort(segs.begin(), segs.end());
        unordered_map<int, int> m;
        i = 0;
        for (int v : ts) m[v] = i++;
        vector<int> nums(ts.begin(), ts.end());
        SegmentTree* tree = new SegmentTree(nums);
        long long ans = 0;
        for (int i = 0; i < segs.size(); ++i) {
            auto e = segs[i];
            int x = e[0], y1 = e[1], y2 = e[2], k = e[3];
            // 当前竖条面积 = 上一时刻总覆盖纵长 * 本段横坐标差
            if (i > 0) ans += (long long) tree->query() * (x - segs[i - 1][0]);
            // 离散化区间左闭右开，对应线段树下标范围为 [m[y1], m[y2] - 1]
            tree->modify(1, m[y1], m[y2] - 1, k);
        }
        ans %= mod;
        return (int) ans;
    }
};