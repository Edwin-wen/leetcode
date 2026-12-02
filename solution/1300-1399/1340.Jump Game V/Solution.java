// clang-format off
// ============================================================================
// 1340. 跳跃游戏 V - 方法一：记忆化搜索
// 【算法思路】
// 从下标 i 只能跳往距离不超过 d、高度严格低于 arr[i] 且路径中间没有高度 >= arr[i] 的位置 j，跳跃关系构成有向无环图（DAG）。
// 定义记忆化搜索 dfs(i) 表示从 i 出发最多能访问的下标数：分别向左、向右扫描至多 d 步，遇到 arr[j] >= arr[i] 立即终止，取 1 + dfs(j) 的最大值并缓存到 f[i]。
// 【图示推演】
// 示例: arr = [6, 4, 14, 6, 8], d = 2
// dfs(1)=1 (左右均>=4); dfs(0): 可跳到 1 -> 1+dfs(1)=2
// dfs(3)=1 (左14>=6, 右8>=6); dfs(4): 可跳到 3 -> 1+dfs(3)=2
// dfs(2): 左跳 0(2),1(1); 右跳 3(1),4(2) -> 1+2=3 -> 全局最大为 3
// 【复杂度分析】
// 时间复杂度：O(n * d)，共 n 个状态，每个状态左右各扫描至多 d 步。
// 空间复杂度：O(n)，记忆化数组与递归栈空间。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private int d;
    private int[] arr;
    private Integer[] f;

    public int maxJumps(int[] arr, int d) {
        n = arr.length;
        this.d = d;
        this.arr = arr;
        f = new Integer[n];
        int ans = 1;
        for (int i = 0; i < n; ++i) {
            ans = Math.max(ans, dfs(i));
        }
        return ans;
    }

    private int dfs(int i) {
        // 记忆化命中直接返回
        if (f[i] != null) {
            return f[i];
        }
        int ans = 1;
        for (int j = i - 1; j >= 0; --j) {
            // 向左扫描，超距或遇阻挡立即中断
            if (i - j > d || arr[j] >= arr[i]) {
                break;
            }
            ans = Math.max(ans, 1 + dfs(j));
        }
        for (int j = i + 1; j < n; ++j) {
            // 向右扫描，超距或遇阻挡立即中断
            if (j - i > d || arr[j] >= arr[i]) {
                break;
            }
            ans = Math.max(ans, 1 + dfs(j));
        }
        return f[i] = ans;
    }
}
