// clang-format off
// ============================================================================
// 3534. 针对图的路径存在性查询 II - 方法一：排序 + 二分倍增
// 【算法思路】
// 将节点按值 nums[i] 升序排序后，从值较小的节点出发，每一步贪心跳到差值不超过 maxDiff 且值最大的节点即可得到最短路径。
// 使用双指针从右向左扫描，求出每个节点 i 一步最远能跳到的节点 f[i][0] = j，再通过倍增递推 f[i][k] = f[f[i][k-1]][k-1] 预处理跳 2^k 步到达的节点。
// 查询 (i, j) 时先保证 nums[i] <= nums[j]：若 i == j 返回 0，若 nums[i] == nums[j] 返回 1；否则从高位到低位倍增跳跃，保持 nums[f[i][k]] < nums[j]，最后再跳一步检查是否到达 nums[j]。
// 【图示推演】
// 以 nums = [5, 3, 1, 9, 10], maxDiff = 2 为例，排序后值序列为 (1,2), (3,1), (5,0), (9,3), (10,4)：
// 1. 一步最远跳：f[2][0]=1 (1->3), f[1][0]=0 (3->5), f[0][0]=0 (5->5), f[3][0]=4 (9->10)
// 2. 查询 (0, 2) 交换为 (2, 0)：nums[2]=1 < nums[0]=5
//    倍增跳 2^0=1 步：i=2 -> f[2][0]=1 (nums[1]=3 < 5), d=1
//    再跳 1 步 f[1][0]=0 (nums[0]=5 >= 5) -> 答案为 d + 1 = 2
// 【复杂度分析】
// 时间复杂度：O((n + q) log n)，排序与倍增预处理 O(n log n)，单次查询 O(log n)。
// 空间复杂度：O(n log n)，用于存储倍增表 f。
// ============================================================================
// clang-format on

class Solution {
    public int[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; i++) {
            pairs[i][0] = nums[i];
            pairs[i][1] = i;
        }
        Arrays.sort(pairs, (a, b) -> a[0] - b[0]);

        int m = 20;
        int[][] f = new int[n][m];
        int r = n - 1;
        for (int l = n - 1; l >= 0; l--) {
            // 双指针找到一步能跳到的值最大的节点 r
            while (pairs[r][0] - pairs[l][0] > maxDiff) {
                r--;
            }
            int i = pairs[l][1], j = pairs[r][1];
            f[i][0] = j;
            for (int k = 1; k < m; k++) {
                // 构建倍增转移表 f[i][k]
                f[i][k] = f[f[i][k - 1]][k - 1];
            }
        }

        int[] ans = new int[queries.length];
        for (int t = 0; t < queries.length; t++) {
            int i = queries[t][0], j = queries[t][1];
            if (nums[i] > nums[j]) {
                int tmp = i;
                i = j;
                j = tmp;
            }
            if (i == j) {
                ans[t] = 0;
                continue;
            }
            if (nums[i] == nums[j]) {
                ans[t] = 1;
                continue;
            }
            int d = 0;
            for (int k = m - 1; k >= 0; k--) {
                // 倍增跳跃，保持当前节点值严格小于目标值 nums[j]
                if (nums[f[i][k]] < nums[j]) {
                    d |= 1 << k;
                    i = f[i][k];
                }
            }
            // 检查再跳一步是否能覆盖 nums[j]，否则无路径
            if (nums[f[i][0]] < nums[j]) {
                ans[t] = -1;
            } else {
                ans[t] = d + 1;
            }
        }
        return ans;
    }
}