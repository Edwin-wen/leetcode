// clang-format off
// ============================================================================
// 3290. 最高乘法得分 - 方法一：记忆化搜索
// 【算法思路】
// 数组 a 固定长度为 4，要求在数组 b 中按严格递增下标选出 4 个元素与 a 对应相乘求和并最大化得分。
// 定义 dfs(i, j) 表示从 a[i..] 和 b[j..] 开始匹配所能获得的最大得分，在每个位置 j 有跳过 b[j] 或选中 b[j] 两种决策，配合记忆化数组避免重复子问题。
// 【图示推演】
// a = [3, 2, 5, 6], b = [2, -6, 4, -5, -3, 2, -7]
// dfs(i, j) = max(dfs(i, j+1), a[i]*b[j] + dfs(i+1, j+1))
// 选 b[0]=2 -> +6, 选 b[1]=-6 -> -12, 选 b[2]=4 -> +20, 跳过 b[3..4], 选 b[5]=2 -> +12
// 总得分: 6 + (-12) + 20 + 12 = 26
// 【复杂度分析】
// 时间复杂度：O(m * n)，其中 m = len(a) = 4，n = len(b)，状态总数 m * n，单次转移 O(1)。
// 空间复杂度：O(m * n)，用于记忆化表和递归调用栈。
// ============================================================================
// clang-format on

class Solution {
    private Long[][] f;
    private int[] a;
    private int[] b;

    public long maxScore(int[] a, int[] b) {
        // 使用包装类 Long[][] 作为记忆化表，null 表示未计算
        f = new Long[a.length][b.length];
        this.a = a;
        this.b = b;
        return dfs(0, 0);
    }

    private long dfs(int i, int j) {
        // b 遍历结束：a 已匹配完返回 0，否则返回极小值防溢出
        if (j >= b.length) {
            return i >= a.length ? 0 : Long.MIN_VALUE / 2;
        }
        // a 全部匹配完毕，直接返回 0
        if (i >= a.length) {
            return 0;
        }
        if (f[i][j] != null) {
            return f[i][j];
        }
        // 比较跳过 b[j] 与选用 b[j] 的得分并缓存结果
        return f[i][j] = Math.max(dfs(i, j + 1), 1L * a[i] * b[j] + dfs(i + 1, j + 1));
    }
}
