// clang-format off
// ============================================================================
// 308. 二维区域和检索 - 矩阵可修改 - 方法一：按行构建树状数组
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
// 矩阵支持单点修改和子矩形求和。为矩阵的每一行各自建立一棵一维树状数组（共 m 棵，每棵管理长度为 n 的列区间）。
// - update(row, col, val)：定位到第 row 行的树状数组 trees[row]，先通过 query(col + 1) - query(col) 查出原值 prev，再调用 update(col + 1, val - prev) 更新差值；
// - sumRegion(row1, col1, row2, col2)：遍历 row1 到 row2 的每一行，累加各自树状数组在列区间 [col1, col2] 上的前缀和差 query(col2 + 1) - query(col1)。
//
// 【图示推演】
// m 行各自维护一棵树状数组：trees[0], trees[1], ..., trees[m-1]
// update(3, 2, 2): 只修改 trees[3] 在第 3 列(1-based)的增量
// sumRegion(2, 1, 4, 3): 对 row = 2, 3, 4 分别求
//   trees[row].query(4) - trees[row].query(1) 并求和
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(mn log n)，单次 update 为 O(log n)，单次 sumRegion 为 O(m log n)。
// - 空间复杂度：O(mn)，m 棵树状数组共占用 O(mn) 空间。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        c = new int[n + 1];
    }

    public void update(int x, int delta) {
        // 树状数组沿 lowbit 向上累加增量
        while (x <= n) {
            c[x] += delta;
            x += lowbit(x);
        }
    }

    public int query(int x) {
        int s = 0;
        while (x > 0) {
            s += c[x];
            x -= lowbit(x);
        }
        return s;
    }

    public static int lowbit(int x) {
        return x & -x;
    }
}

class NumMatrix {
    private BinaryIndexedTree[] trees;

    public NumMatrix(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        trees = new BinaryIndexedTree[m];
        for (int i = 0; i < m; ++i) {
            BinaryIndexedTree tree = new BinaryIndexedTree(n);
            for (int j = 0; j < n; ++j) {
                // 为每行构建树状数组并填充初始元素
                tree.update(j + 1, matrix[i][j]);
            }
            trees[i] = tree;
        }
    }

    public void update(int row, int col, int val) {
        BinaryIndexedTree tree = trees[row];
        // 查出原值 prev 并向对应行树状数组施加增量 val - prev
        int prev = tree.query(col + 1) - tree.query(col);
        tree.update(col + 1, val - prev);
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        int s = 0;
        // 累加每一行在指定列区间上的求和结果
        for (int i = row1; i <= row2; ++i) {
            BinaryIndexedTree tree = trees[i];
            s += tree.query(col2 + 1) - tree.query(col1);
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