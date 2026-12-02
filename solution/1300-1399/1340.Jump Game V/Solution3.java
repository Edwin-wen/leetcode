// clang-format off
// ============================================================================
// 1340. 跳跃游戏 V - 方法三：排序 + 动态规划
// 【算法思路】
// 定义 f[i] 表示从下标 i 出发最多可访问的下标数，初始全为 1；因为只能跳到严格更矮的柱子，f[i] 仅依赖更矮下标的状态。
// 将下标按 arr[i] 升序排序后自底向上递推：处理 i 时左右窗口内所有更矮柱子的 f[j] 均已确定，左右扫描至多 d 步（遇 >= arr[i] 即停）更新 f[i] = max(f[i], 1 + f[j])。
// 【图示推演】
// 示例: arr = [6, 4, 14, 6, 8], d = 2
// 高度升序索引: [1, 0, 3, 4, 2]
// 依次更新: f[1]=1 -> f[0]=2 -> f[3]=1 -> f[4]=2 -> f[2]=3
// 最终答案为 max(f) = 3
// 【复杂度分析】
// 时间复杂度：O(n log n + n * d)，排序 O(n log n) 与左右扫描转移 O(n * d)。
// 空间复杂度：O(n)，用于存储索引数组与 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
    public int maxJumps(int[] arr, int d) {
        int n = arr.length;
        Integer[] idx = new Integer[n];
        Arrays.setAll(idx, i -> i);
        // 按柱高升序排列下标
        Arrays.sort(idx, (i, j) -> arr[i] - arr[j]);
        int[] f = new int[n];
        Arrays.fill(f, 1);
        int ans = 0;
        for (int i : idx) {
            for (int j = i - 1; j >= 0; --j) {
                // 向左扫描合法落点，超距或遇阻挡即停
                if (i - j > d || arr[j] >= arr[i]) {
                    break;
                }
                f[i] = Math.max(f[i], 1 + f[j]);
            }
            for (int j = i + 1; j < n; ++j) {
                // 向右扫描合法落点，超距或遇阻挡即停
                if (j - i > d || arr[j] >= arr[i]) {
                    break;
                }
                f[i] = Math.max(f[i], 1 + f[j]);
            }
            ans = Math.max(ans, f[i]);
        }
        return ans;
    }
}
