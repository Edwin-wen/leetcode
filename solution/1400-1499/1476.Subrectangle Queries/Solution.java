// clang-format off
// ============================================================================
// 1476. 子矩形查询 - 方法一：逆序遍历历史更新
//
// 【题目描述】
// 请你实现一个类 SubrectangleQueries ，它的构造函数的参数是一个 rows x cols 的矩形（这里用整数矩阵表示），并支持以下两种操作：
//
// 1. updateSubrectangle(int row1, int col1, int row2, int col2, int newValue)
//
// - 用 newValue 更新以 (row1,col1) 为左上角且以 (row2,col2) 为右下角的子矩形。
//
// 2. getValue(int row, int col)
//
// - 返回矩形中坐标 (row,col) 的当前值。
//
// 示例 1：
//
// 输入：
// ["SubrectangleQueries","getValue","updateSubrectangle","getValue","getValue","updateSubrectangle","getValue","getValue"]
// [[[[1,2,1],[4,3,4],[3,2,1],[1,1,1]]],[0,2],[0,0,3,2,5],[0,2],[3,1],[3,0,3,2,10],[3,1],[0,2]]
// 输出：
// [null,1,null,5,5,null,10,5]
// 解释：
// SubrectangleQueries subrectangleQueries = new SubrectangleQueries([[1,2,1],[4,3,4],[3,2,1],[1,1,1]]);
//  // 初始的 (4x3) 矩形如下：
//  // 1 2 1
//  // 4 3 4
//  // 3 2 1
//  // 1 1 1
// subrectangleQueries.getValue(0, 2); // 返回 1
// subrectangleQueries.updateSubrectangle(0, 0, 3, 2, 5);
//  // 此次更新后矩形变为：
//  // 5 5 5
//  // 5 5 5
//  // 5 5 5
//  // 5 5 5
// subrectangleQueries.getValue(0, 2); // 返回 5
// subrectangleQueries.getValue(3, 1); // 返回 5
// subrectangleQueries.updateSubrectangle(3, 0, 3, 2, 10);
//  // 此次更新后矩形变为：
//  // 5 5 5
//  // 5 5 5
//  // 5 5 5
//  // 10 10 10
// subrectangleQueries.getValue(3, 1); // 返回 10
// subrectangleQueries.getValue(0, 2); // 返回 5
//
// 示例 2：
//
// 输入：
// ["SubrectangleQueries","getValue","updateSubrectangle","getValue","getValue","updateSubrectangle","getValue"]
// [[[[1,1,1],[2,2,2],[3,3,3]]],[0,0],[0,0,2,2,100],[0,0],[2,2],[1,1,2,2,20],[2,2]]
// 输出：
// [null,1,null,100,100,null,20]
// 解释：
// SubrectangleQueries subrectangleQueries = new SubrectangleQueries([[1,1,1],[2,2,2],[3,3,3]]);
// subrectangleQueries.getValue(0, 0); // 返回 1
// subrectangleQueries.updateSubrectangle(0, 0, 2, 2, 100);
// subrectangleQueries.getValue(0, 0); // 返回 100
// subrectangleQueries.getValue(2, 2); // 返回 100
// subrectangleQueries.updateSubrectangle(1, 1, 2, 2, 20);
// subrectangleQueries.getValue(2, 2); // 返回 20
//
// 提示：
//
// - 最多有 500 次updateSubrectangle 和 getValue 操作。
//
// - 1 <= rows, cols <= 100
//
// - rows == rectangle.length
//
// - cols == rectangle[i].length
//
// - 0 <= row1 <= row2 < rows
//
// - 0 <= col1 <= col2 < cols
//
// - 1 <= newValue, rectangle[i][j] <= 10^9
//
// - 0 <= row < rows
//
// - 0 <= col < cols
//
// 【算法思路】
// 1. 由于更新和查询操作总次数至多为 500，若每次更新都直接改写子矩形内所有格子，写入开销较大。
// 2. 采用惰性记录策略：updateSubrectangle 仅将更新五元组 (row1, col1, row2, col2, newValue) 追加到操作历史列表 ops 中。
// 3. getValue(row, col) 时，从最近一次更新开始逆序检查 ops，一旦发现某个更新矩形覆盖了 (row, col)，立即返回对应的 newValue。
// 4. 若没有任何历史更新覆盖该坐标，则返回原始矩阵 g[row][col] 的值。
//
// 【图示推演】
// 初始矩阵 g[0][2] = 1
//   op0: update(0, 0, 3, 2, 5)  -> ops = [op0]
//   op1: update(3, 0, 3, 2, 10) -> ops = [op0, op1]
//   getValue(3, 1)：先查 op1（覆盖 3,1）-> 直接返回 10
//   getValue(0, 2)：查 op1（未覆盖）-> 查 op0（覆盖 0,2）-> 返回 5
//
// 【复杂度分析】
// - 时间复杂度：构造函数 O(1)（或拷贝 O(mn)），updateSubrectangle 为 O(1)，getValue 为 O(q)，q 为历史更新次数。
// - 空间复杂度：O(q)，用于存储历史更新记录（不含输入矩阵本身）。
//
// 【语言实现说明】
// Java 实现使用 LinkedList.addFirst 头插保存最新更新，因此查询时正序遍历即可按时间从新到旧匹配。
// ============================================================================
// clang-format on

class SubrectangleQueries {
    private int[][] g;
    private LinkedList<int[]> ops = new LinkedList<>();

    public SubrectangleQueries(int[][] rectangle) {
        g = rectangle;
    }

    public void updateSubrectangle(int row1, int col1, int row2, int col2, int newValue) {
        // 头插记录最新更新，保证遍历顺序从新到旧
        ops.addFirst(new int[] {row1, col1, row2, col2, newValue});
    }

    public int getValue(int row, int col) {
        // 按时间从新到旧遍历历史更新记录
        for (var op : ops) {
            // 命中首个覆盖 (row, col) 的更新即返回新值
            if (op[0] <= row && row <= op[2] && op[1] <= col && col <= op[3]) {
                return op[4];
            }
        }
        return g[row][col];
    }
}

/**
 * Your SubrectangleQueries object will be instantiated and called as such:
 * SubrectangleQueries obj = new SubrectangleQueries(rectangle);
 * obj.updateSubrectangle(row1,col1,row2,col2,newValue);
 * int param_2 = obj.getValue(row,col);
 */