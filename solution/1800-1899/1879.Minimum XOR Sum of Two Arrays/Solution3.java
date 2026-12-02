// clang-format off
// ============================================================================
// 1879. 两个数组最小的异或值之和 - 方法三：状态压缩动态规划（按掩码 popcount 枚举优化）
//
// 【算法思路】
// 掩码 i 中二进制 1 的个数 popcount(i) 即表示已配对的元素个数，因此当前正在配对 nums1 的下标为 k = popcount(i) - 1。
// 直接按升序枚举掩码 i，再枚举 i 中为 1 的位 j 与 nums1[k] 配对，每个状态只访问一次，时间复杂度降至 O(n * 2^n)。
//
// 【图示推演】
// 示例: nums1 = [1, 2], nums2 = [2, 3], 初始 f[00] = 0
// i=01 (k=0): f[01] = f[00] + (nums1[0]^nums2[0]) = 0 + 3 = 3
// i=10 (k=0): f[10] = f[00] + (nums1[0]^nums2[1]) = 0 + 2 = 2
// i=11 (k=1): f[11] = min(f[10]+(2^2), f[01]+(2^3)) = min(2, 4) = 2
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，空间复杂度：O(2^n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public int minimumXORSum(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int[] f = new int[1 << n];
        Arrays.fill(f, 1 << 30);
        f[0] = 0;
        for (int i = 0; i < 1 << n; ++i) {
            // 根据 i 中 1 的个数确定当前配对的 nums1 下标 k
            int k = Integer.bitCount(i) - 1;
            for (int j = 0; j < n; ++j) {
                // 枚举 i 中已选的位 j 与 nums1[k] 配对
                if ((i >> j & 1) == 1) {
                    // 从子状态 i ^ (1 << j) 转移
                    f[i] = Math.min(f[i], f[i ^ (1 << j)] + (nums1[k] ^ nums2[j]));
                }
            }
        }
        return f[(1 << n) - 1];
    }
}