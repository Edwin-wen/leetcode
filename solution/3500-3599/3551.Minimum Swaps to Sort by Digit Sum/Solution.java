// clang-format off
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
// clang-format on

class Solution {
    public int minSwaps(int[] nums) {
        int n = nums.length;
        int[][] arr = new int[n][2];
        for (int i = 0; i < n; i++) {
            arr[i][0] = f(nums[i]);
            arr[i][1] = nums[i];
        }
        // 按 (数位和, 原值) 升序排序得到目标序列
        Arrays.sort(arr, (a, b) -> {
            if (a[0] != b[0]) return Integer.compare(a[0], b[0]);
            return Integer.compare(a[1], b[1]);
        });
        Map<Integer, Integer> d = new HashMap<>();
        for (int i = 0; i < n; i++) {
            d.put(arr[i][1], i);
        // 哈希表记录每个元素值对应的目标下标
        }
        boolean[] vis = new boolean[n];
        int ans = n;
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                // 每发现一个置换环，最少交换次数减 1
                ans--;
                int j = i;
                while (!vis[j]) {
                    vis[j] = true;
                    // 沿置换关系遍历并标记整个环
                    j = d.get(nums[j]);
                }
            }
        }
        return ans;
    }

    private int f(int x) {
        int s = 0;
        while (x != 0) {
            s += x % 10;
            x /= 10;
        }
        return s;
    }
}
