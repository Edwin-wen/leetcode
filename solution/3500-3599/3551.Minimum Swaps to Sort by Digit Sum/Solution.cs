// ============================================================================
// 3551. 数位和排序需要的最小交换次数 - 方法一：排序 + 置换环
// 【算法思路】
// 先计算每个元素的数位和 f(x)，将 (f(x), x) 按数位和升序、数值升序排序，得到目标有序序列，并用哈希表 d 记录每个元素在目标序列中的下标。
// 将原数组到目标序列的对应关系视为一个长度为 n 的置换：每个长度为 L 的置换环需要 L - 1 次交换即可全部归位。
// 因此最少交换次数等于 n - c（c 为置换环个数）。初始 ans = n，用 vis 数组遍历每个未访问位置，沿 j = d[nums[j]] 走完整个环并将 ans 减 1。
// 【图示推演】
// 以 nums = [18, 43, 34, 16] 为例：
// 1. 数位和分别为 [9, 7, 7, 7]，排序后目标序列为 [16, 34, 43, 18]
// 2. 目标下标映射 d = {16:0, 34:1, 43:2, 18:3}
// 3. 置换环分解：环1 (0->3->0，元素 18 与 16)，环2 (1->2->1，元素 43 与 34)，共 c = 2 个环
// 4. 最少交换次数 ans = 4 - 2 = 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，置换环遍历耗时 O(n)。
// 空间复杂度：O(n)，需要存储排序数组、目标下标哈希表与访问标记数组。
// ============================================================================

public class Solution {
    public int MinSwaps(int[] nums) {
        int n = nums.Length;
        int[][] arr = new int[n][];
        for (int i = 0; i < n; i++) {
            arr[i] = new int[] { F(nums[i]), nums[i] };
        }
        // 按数位和与数值双关键字升序排序
        Array.Sort(arr, (a, b) => {
            if (a[0] != b[0]) {
                return a[0].CompareTo(b[0]);
            }
            return a[1].CompareTo(b[1]);
        });
        Dictionary<int, int> d = new Dictionary<int, int>();
        for (int i = 0; i < n; i++) {
            // 记录每个元素在目标序列中的最终下标
            d[arr[i][1]] = i;
        }
        bool[] vis = new bool[n];
        int ans = n;
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                // 每遍历完一个置换环，将 ans 减 1（最终为 n - 环数）
                ans--;
                int j = i;
                while (!vis[j]) {
                    vis[j] = true;
                    // 沿映射 j = d[nums[j]] 遍历当前置换环
                    j = d[nums[j]];
                }
            }
        }
        return ans;
    }

    private int F(int x) {
        int s = 0;
        while (x != 0) {
            s += x % 10;
            x /= 10;
        }
        return s;
    }
}
