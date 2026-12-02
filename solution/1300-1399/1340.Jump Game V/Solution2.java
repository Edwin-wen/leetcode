// clang-format off
// ============================================================================
// 1340. 跳跃游戏 V - 方法二：排序 + 动态规划
// 【算法思路】
// 由于每次跳跃只能从高柱跳向严格更矮的柱子，状态转移天然满足按柱高从小到大的拓扑序。
// 将所有下标按 arr[i] 升序排列后依次计算 f[i]（初值 1），向左、向右各扫描至多 d 步并在遇到 >= arr[i] 时停止，用 f[i] = max(f[i], 1 + f[j]) 更新。
// 【图示推演】
// 示例: arr = [6, 4, 14, 6, 8], d = 2
// 按高度升序处理下标: 1(4) -> 0(6) -> 3(6) -> 4(8) -> 2(14)
// f[1]=1; f[0]=1+f[1]=2; f[3]=1; f[4]=1+f[3]=2
// f[2]=max(1+f[0], 1+f[1], 1+f[3], 1+f[4]) = 3 -> 返回 max(f) = 3
// 【复杂度分析】
// 时间复杂度：O(n log n + n * d)，排序耗时 O(n log n)，DP 转移耗时 O(n * d)。
// 空间复杂度：O(n)，存储排序下标数组与 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
    public int maxJumps(int[] arr, int d) {
        int n = arr.length;
        Integer[] idx = new Integer[n];
        Arrays.setAll(idx, i -> i);
        // 按柱高升序排序下标索引
        Arrays.sort(idx, (i, j) -> arr[i] - arr[j]);
        int[] f = new int[n];
        Arrays.fill(f, 1);
        int ans = 0;
        for (int i : idx) {
            for (int j = i - 1; j >= 0; --j) {
                // 向左扫描更新 f[i]，遇超距或阻挡则中断
                if (i - j > d || arr[j] >= arr[i]) {
                    break;
                }
                f[i] = Math.max(f[i], 1 + f[j]);
            }
            for (int j = i + 1; j < n; ++j) {
                // 向右扫描更新 f[i]，遇超距或阻挡则中断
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