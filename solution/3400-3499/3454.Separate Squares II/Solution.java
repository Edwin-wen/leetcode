// clang-format off
// ============================================================================
// 3454. 分割正方形 II - 方法一：扫描线 + 线段树
//
// 【题目描述】
// 给你一个二维整数数组 squares ，其中 squares[i] = [x_i, y_i, l_i] 表示一个与 x 轴平行的正方形的左下角坐标和正方形的边长。
//
// 找到一个最小的 y 坐标，它对应一条水平线，该线需要满足它以上正方形的总面积 等于 该线以下正方形的总面积。
//
// 答案如果与实际答案的误差在 10^-5 以内，将视为正确答案。
//
// 注意：正方形 可能会 重叠。重叠区域只 统计一次 。
//
// 示例 1：
//
// 输入： squares = [[0,0,1],[2,2,1]]
//
// 输出： 1.00000
//
// 解释：
//
// [图示见题面]
//
// 任何在 y = 1 和 y = 2 之间的水平线都会有 1 平方单位的面积在其上方，1 平方单位的面积在其下方。最小的 y 坐标是 1。
//
// 示例 2：
//
// 输入： squares = [[0,0,2],[1,1,1]]
//
// 输出： 1.00000
//
// 解释：
//
// [图示见题面]
//
// 由于蓝色正方形和红色正方形有重叠区域且重叠区域只统计一次。所以直线 y = 1 将正方形分割成两部分且面积相等。
//
// 提示：
//
// - 1 <= squares.length <= 5 * 10^4
//
// - squares[i] = [x_i, y_i, l_i]
//
// - squares[i].length == 3
//
// - 0 <= x_i, y_i <= 10^9
//
// - 1 <= l_i <= 10^9
//
// - 所有正方形的总面积不超过 10^15。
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

class Node {
    int l, r, cnt, length;
}

class SegmentTree {
    private Node[] tr;
    private int[] nums;

    public SegmentTree(int[] nums) {
        this.nums = nums;
        int n = nums.length - 1;
        tr = new Node[n << 2];
        for (int i = 0; i < tr.length; ++i) {
            tr[i] = new Node();
        }
        build(1, 0, n - 1);
    }

    private void build(int u, int l, int r) {
        tr[u].l = l;
        tr[u].r = r;
        if (l != r) {
            int mid = (l + r) >> 1;
            build(u << 1, l, mid);
            build(u << 1 | 1, mid + 1, r);
        }
    }

    public void modify(int u, int l, int r, int k) {
        if (tr[u].l >= l && tr[u].r <= r) {
            tr[u].cnt += k;
        } else {
            int mid = (tr[u].l + tr[u].r) >> 1;
            if (l <= mid) {
                modify(u << 1, l, r, k);
            }
            if (r > mid) {
                modify(u << 1 | 1, l, r, k);
            }
        }
        pushup(u);
    }

    private void pushup(int u) {
        // 若当前区间被完全覆盖至少一次，取实际长度；否则由左右子节点合并
        if (tr[u].cnt > 0) {
            tr[u].length = nums[tr[u].r + 1] - nums[tr[u].l];
        } else if (tr[u].l == tr[u].r) {
            tr[u].length = 0;
        } else {
            tr[u].length = tr[u << 1].length + tr[u << 1 | 1].length;
        }
    }

    public int query() {
        return tr[1].length;
    }
}

class Solution {
    public double separateSquares(int[][] squares) {
        Set<Integer> xs = new HashSet<>();
        List<int[]> segs = new ArrayList<>();
        for (int[] sq : squares) {
            int x1 = sq[0], y1 = sq[1], l = sq[2];
            int x2 = x1 + l, y2 = y1 + l;
            xs.add(x1);
            xs.add(x2);
            segs.add(new int[] {y1, x1, x2, 1});
            segs.add(new int[] {y2, x1, x2, -1});
        }
        segs.sort(Comparator.comparingInt(a -> a[0]));
        int[] st = new int[xs.size()];
        int i = 0;
        for (int x : xs) {
            st[i++] = x;
        }
        Arrays.sort(st);
        SegmentTree tree = new SegmentTree(st);
        Map<Integer, Integer> d = new HashMap<>(st.length);
        for (i = 0; i < st.length; i++) {
            d.put(st[i], i);
        }
        double area = 0.0;
        int y0 = 0;
        // 第一遍扫描线：累加各水平条带面积求总并面积
        for (int[] s : segs) {
            int y = s[0], x1 = s[1], x2 = s[2], k = s[3];
            area += (double) (y - y0) * tree.query();
            tree.modify(1, d.get(x1), d.get(x2) - 1, k);
            y0 = y;
        }
        double target = area / 2.0;
        area = 0.0;
        y0 = 0;
        for (int[] s : segs) {
            int y = s[0], x1 = s[1], x2 = s[2], k = s[3];
            double t = (double) (y - y0) * tree.query();
            // 第二遍扫描线：定位跨越 target 的条带并线性插值返回精确 y
            if (area + t >= target) {
                return y0 + (target - area) / tree.query();
            }
            area += t;
            tree.modify(1, d.get(x1), d.get(x2) - 1, k);
            y0 = y;
        }
        return 0.0;
    }
}
