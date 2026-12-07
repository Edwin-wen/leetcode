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

    // 线段树区间修改：命中目标区间则更新覆盖次数 cnt 并向上汇总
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

    // 根据 cnt 是否大于 0 决定直接取离散化跨度还是累加左右子区间长度
    private void pushup(int u) {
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
    private static final int MOD = (int) 1e9 + 7;

    public int rectangleArea(int[][] rectangles) {
        int n = rectangles.length;
        int[][] segs = new int[n << 1][4];
        int i = 0;
        TreeSet<Integer> ts = new TreeSet<>();
        for (var e : rectangles) {
            // 构造扫描线左右边界事件，同时用 TreeSet 对 y 坐标去重排序
            int x1 = e[0], y1 = e[1], x2 = e[2], y2 = e[3];
            segs[i++] = new int[] {x1, y1, y2, 1};
            segs[i++] = new int[] {x2, y1, y2, -1};
            ts.add(y1);
            ts.add(y2);
        }
        Arrays.sort(segs, (a, b) -> a[0] - b[0]);
        Map<Integer, Integer> m = new HashMap<>(ts.size());
        i = 0;
        int[] nums = new int[ts.size()];
        for (int v : ts) {
            m.put(v, i);
            nums[i++] = v;
        }

        SegmentTree tree = new SegmentTree(nums);
        long ans = 0;
        for (i = 0; i < segs.length; ++i) {
            var e = segs[i];
            int x = e[0], y1 = e[1], y2 = e[2], k = e[3];
            // 先按 Δx 累加前一竖条的有效面积，再处理当前事件的边界增删
            if (i > 0) {
                ans += (long) tree.query() * (x - segs[i - 1][0]);
            }
            tree.modify(1, m.get(y1), m.get(y2) - 1, k);
        }
        ans %= MOD;
        return (int) ans;
    }
}