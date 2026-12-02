// clang-format off
// ============================================================================
// 311. 稀疏矩阵的乘法 - 方法二：稀疏非零元素预处理
//
// 【算法思路】
// 稀疏矩阵中大部分元素为 0，直接三重循环会浪费大量时间在乘以 0 的无效运算上。
// 先编写辅助函数 f(mat) 将二维矩阵压缩为每行的非零三元组列表（记录非零元素的「列下标」和「数值」）：g1[i] 存 mat1 第 i 行的非零项 (k, x)，g2[k] 存 mat2 第 k 行的非零项 (j, y)。
// 随后仅遍历 g1[i] 中的每个非零项 (k, x)，匹配 g2[k] 中的每个非零项 (j, y)，将乘积 x * y 直接累加到 ans[i][j] 中，从而完全跳过零元素。
//
// 【图示推演】
// 示例：mat1=[[1,0,0],[-1,0,3]], mat2=[[7,0,0],[0,0,0],[0,0,1]]
// 压缩非零表：g1[0]=[(0,1)], g1[1]=[(0,-1),(2,3)];  g2[0]=[(0,7)], g2[1]=[], g2[2]=[(2,1)]
// i=0: g1[0] 取 (0,1) x g2[0] (0,7) -> ans[0][0] += 7
// i=1: g1[1] 取 (0,-1) x g2[0] (0,7) -> ans[1][0] += -7; 取 (2,3) x g2[2] (2,1) -> ans[1][2] += 3
//
// 【复杂度分析】
// - 时间复杂度：最坏 O(mnk)（稠密时），实际正比于有效非零乘法次数与预处理 O(mk + kn) 之和。
// - 空间复杂度：O(mk + kn + mn)，存储两个矩阵的非零元素压缩列表及输出矩阵。
// ============================================================================
// clang-format on

class Solution {
    public int[][] multiply(int[][] mat1, int[][] mat2) {
        int m = mat1.length, n = mat2[0].length;
        int[][] ans = new int[m][n];
        var g1 = f(mat1);
        var g2 = f(mat2);
        for (int i = 0; i < m; ++i) {
            // 只遍历 mat1 第 i 行的非零项与 mat2 对应第 k 行的非零项
            for (int[] p : g1[i]) {
                int k = p[0], x = p[1];
                for (int[] q : g2[k]) {
                    int j = q[0], y = q[1];
                    // 将非零乘积直接累加到目标位置 ans[i][j]
                    ans[i][j] += x * y;
                }
            }
        }
        return ans;
    }

    private List<int[]>[] f(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        List<int[]>[] g = new List[m];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 将矩阵逐行压缩为非零元素 (col, val) 列表
                if (mat[i][j] != 0) {
                    g[i].add(new int[] {j, mat[i][j]});
                }
            }
        }
        return g;
    }
}