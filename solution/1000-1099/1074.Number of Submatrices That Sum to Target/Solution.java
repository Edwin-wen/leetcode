// clang-format off
// ============================================================================
// 1074. 元素和为目标值的子矩阵数量 - 方法一：固定上下边界 + 一维前缀和哈希
//
// 【题目描述】
// 给出矩阵 matrix 和目标值 target，返回元素总和等于目标值的非空子矩阵的数量。
//
// 子矩阵 x1, y1, x2, y2 是满足 x1 <= x <= x2 且 y1 <= y <= y2 的所有单元 matrix[x][y] 的集合。
//
// 如果 (x1, y1, x2, y2) 和 (x1', y1', x2', y2') 两个子矩阵中部分坐标不同（如：x1 != x1'），那么这两个子矩阵也不同。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：matrix = [[0,1,0],[1,1,1],[0,1,0]], target = 0
// 输出：4
// 解释：四个只含 0 的 1x1 子矩阵。
//
// 示例 2：
//
// 输入：matrix = [[1,-1],[-1,1]], target = 0
// 输出：5
// 解释：两个 1x2 子矩阵，加上两个 2x1 子矩阵，再加上一个 2x2 子矩阵。
//
// 示例 3：
//
// 输入：matrix = [[904]], target = 0
// 输出：0
//
// 提示：
//
// - 1 <= matrix.length <= 100
//
// - 1 <= matrix[0].length <= 100
//
// - -1000 <= matrix[i][j] <= 1000
//
// - -10^8 <= target <= 10^8
//
// 【算法思路】
// 枚举子矩阵的上边界行 i 与下边界行 j（0 <= i <= j < m），维护长度为 n 的列和数组 col，其中 col[k] 表示第 k 列在行区间 [i..j] 内的元素之和。
// 此时「上下界为 [i..j]、和为 target 的子矩阵个数」就降维转化为「一维数组 col 中和为 target 的连续子数组个数」。
// 借助辅助函数 f(col, target)：用哈希表 d 记录前缀和出现次数（初值 d[0] = 1），遍历时累计 d[s - target] 并更新 d[s] 即可。
//
// 【图示推演】
// matrix = [[1, -1], [-1, 1]], target = 0
// i=0, j=0: col=[1, -1] -> 前缀和 0(初始), 1, 0 -> 命中 s=0 时 d[0]=1 -> 计 1 个 ([1,-1])
// i=0, j=1: col=[0, 0]  -> 前缀和 0(初始), 0(命中1), 0(命中2) -> 计 3 个 ([0], [0], [0,0])
// i=1, j=1: col=[-1, 1] -> 前缀和 0(初始), -1, 0 -> 命中 s=0 时 d[0]=1 -> 计 1 个 ([-1,1])
// 总计 1 + 3 + 1 = 5
//
// 【复杂度分析】
// 时间复杂度：O(m^2 * n)，枚举上下边界对 O(m^2)，每次压缩列和与一维哈希均为 O(n)；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int ans = 0;
        for (int i = 0; i < m; ++i) {
            int[] col = new int[n];
            for (int j = i; j < m; ++j) {
                for (int k = 0; k < n; ++k) {
                    // 下边界向下扩展一行时将第 j 行的值并入列和数组 col
                    col[k] += matrix[j][k];
                }
                ans += f(col, target);
            }
        }
        return ans;
    }

    private int f(int[] nums, int target) {
        // 借助前缀和哈希表在 O(n) 内求出和为 target 的一维子数组数
        Map<Integer, Integer> d = new HashMap<>();
        d.put(0, 1);
        int s = 0, cnt = 0;
        for (int x : nums) {
            s += x;
            // 累加前缀和为 s - target 的出现次数
            cnt += d.getOrDefault(s - target, 0);
            d.merge(s, 1, Integer::sum);
        }
        return cnt;
    }
}