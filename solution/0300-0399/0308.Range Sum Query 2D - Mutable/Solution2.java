// clang-format off
// ============================================================================
// 308. 二维区域和检索 - 矩阵可修改 - 方法二：按行构建线段树
//
// 【题目描述】
// 给你一个二维矩阵 matrix ，处理以下类型的多个查询:
//
// - 更新 matrix 中单元格的值。
//
// - 计算由 左上角 (row1, col1) 和 右下角 (row2, col2) 定义的 matrix 内矩阵元素的 和。
//
// 实现 NumMatrix 类：
//
// - NumMatrix(int[][] matrix) 用整数矩阵 matrix 初始化对象。
//
// - void update(int row, int col, int val) 更新 matrix[row][col] 的值到 val 。
//
// - int sumRegion(int row1, int col1, int row2, int col2) 返回矩阵 matrix 中指定矩形区域元素的 和 ，该区域由 左上角 (row1, col1) 和 右下角 (row2, col2) 界定。
//
// 示例 1：
//
// [图示见题面]
//
// 输入
// ["NumMatrix", "sumRegion", "update", "sumRegion"]
// [[[[3, 0, 1, 4, 2], [5, 6, 3, 2, 1], [1, 2, 0, 1, 5], [4, 1, 0, 1, 7], [1, 0, 3, 0, 5]]], [2, 1, 4, 3], [3, 2, 2], [2, 1, 4, 3]]
// 输出
// [null, 8, null, 10]
//
// 解释
// NumMatrix numMatrix = new NumMatrix([[3, 0, 1, 4, 2], [5, 6, 3, 2, 1], [1, 2, 0, 1, 5], [4, 1, 0, 1, 7], [1, 0, 3, 0, 5]]);
// numMatrix.sumRegion(2, 1, 4, 3); // 返回 8 (即, 左侧红色矩形的和)
// numMatrix.update(3, 2, 2); // 矩阵从左图变为右图
// numMatrix.sumRegion(2, 1, 4, 3); // 返回 10 (即，右侧红色矩形的和)
//
// 提示：
//
// - m == matrix.length
//
// - n == matrix[i].length
//
// - 1 <= m, n <= 200
//
// - -1000 <= matrix[i][j] <= 1000
//
// - 0 <= row < m
//
// - 0 <= col < n
//
// - -1000 <= val <= 1000
//
// - 0 <= row1 <= row2 < m
//
// - 0 <= col1 <= col2 < n
//
// - 最多调用5000 次 sumRegion 和 update 方法
//
// 【算法思路】
// 与方法一思想对应，改为为矩阵的每一行各自维护一棵显式的线段树 trees[row]（节点采用 4n 堆式存储，下标 1-based）。
// - 初始化：对每一行 matrix[i] 递归建树，叶子保存元素值，非叶子节点保存左右子节点区间和；
// - update(row, col, val)：直接调用第 row 行线段树的 modify(1, col + 1, val) 完成单点替换并向上 pushup；
// - sumRegion(row1, col1, row2, col2)：逐行累计 row1 到 row2 在列区间 [col1 + 1, col2 + 1] 上的线段树查询结果。
//
// 【图示推演】
// 每行维护一棵 1-based 线段树 trees[row]：
// update(3, 2, 2) -> trees[3].modify(1, 3, 2) 沿根到叶更新并 pushup
// sumRegion(2, 1, 4, 3) -> 累加 row=2..4 的 trees[row].query(1, 2, 4)
//
// 【复杂度分析】
// - 时间复杂度：建树 O(mn)，单次 update 为 O(log n)，单次 sumRegion 为 O(m log n)。
// - 空间复杂度：O(mn)，每行线段树占用 4n 节点空间。
// ============================================================================
// clang-format on

class Node {
    int l;
    int r;
    int v;
}

class SegmentTree {
    private Node[] tr;
    private int[] nums;

    public SegmentTree(int[] nums) {
        int n = nums.length;
        tr = new Node[n << 2];
        this.nums = nums;
        for (int i = 0; i < tr.length; ++i) {
            tr[i] = new Node();
        }
        build(1, 1, n);
    }

    public void build(int u, int l, int r) {
        tr[u].l = l;
        tr[u].r = r;
        if (l == r) {
            tr[u].v = nums[l - 1];
            return;
        }
        int mid = (l + r) >> 1;
        build(u << 1, l, mid);
        build(u << 1 | 1, mid + 1, r);
        pushup(u);
    }

    // 在线段树中定位第 x 个叶子直接赋值为 v，再向上更新祖先
    public void modify(int u, int x, int v) {
        if (tr[u].l == x && tr[u].r == x) {
            tr[u].v = v;
            return;
        }
        int mid = (tr[u].l + tr[u].r) >> 1;
        if (x <= mid) {
            modify(u << 1, x, v);
        } else {
            modify(u << 1 | 1, x, v);
        }
        pushup(u);
    }

    public void pushup(int u) {
        tr[u].v = tr[u << 1].v + tr[u << 1 | 1].v;
    }

    public int query(int u, int l, int r) {
        // 区间完全覆盖时直接返回节点和，否则二分向左右子树查询
        if (tr[u].l >= l && tr[u].r <= r) {
            return tr[u].v;
        }
        int mid = (tr[u].l + tr[u].r) >> 1;
        int v = 0;
        if (l <= mid) {
            v += query(u << 1, l, r);
        }
        if (r > mid) {
            v += query(u << 1 | 1, l, r);
        }
        return v;
    }
}

class NumMatrix {
    private SegmentTree[] trees;

    public NumMatrix(int[][] matrix) {
        int m = matrix.length;
        trees = new SegmentTree[m];
        // 按行创建 m 棵线段树
        for (int i = 0; i < m; ++i) {
            trees[i] = new SegmentTree(matrix[i]);
        }
    }

    public void update(int row, int col, int val) {
        SegmentTree tree = trees[row];
        tree.modify(1, col + 1, val);
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        int s = 0;
        // 对查询涉及的每一行调用线段树 query 并汇总
        for (int row = row1; row <= row2; ++row) {
            SegmentTree tree = trees[row];
            s += tree.query(1, col1 + 1, col2 + 1);
        }
        return s;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * obj.update(row,col,val);
 * int param_2 = obj.sumRegion(row1,col1,row2,col2);
 */