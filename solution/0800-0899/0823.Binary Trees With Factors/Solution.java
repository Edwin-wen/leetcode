// clang-format off
// ============================================================================
// 823. 带因子的二叉树 - 方法一：动态规划
// 【算法思路】
// 非叶节点的值等于左右子节点之积，而数组中所有数均大于 1，因此父节点必定严格大于其左右子节点。先将 arr 升序排序并用哈希表 idx 记录每个值对应的下标，保证计算父节点时所有可能作为因子的子节点都已完成计算。
// 定义 f[i] 表示以 arr[i] 为根节点的带因子二叉树方案数，每个数自身单独构成一棵单节点树，故初始 f[i] = 1。
// 对于每个根 a = arr[i]，枚举所有更小元素 b = arr[j] (j < i) 作为左孩子；若 a % b == 0 且 c = a / b 也在数组中（下标为 k），则可将左右子树组合得到 f[j] * f[k] 种新方案，累加到 f[i] 并对 10^9 + 7 取模。最后对 f 数组求和取模即可。
// 【图示推演】
// 示例：arr = [2, 4, 5, 10]（已排序）
//   i=0 (2):  f[0] = 1 -> [2]
//   i=1 (4):  b=2, c=4/2=2 -> f[1] = 1 + f[0]*f[0] = 2 -> [4], [4,2,2]
//   i=2 (5):  无因子 -> f[2] = 1 -> [5]
//   i=3 (10): b=2,c=5 -> +1*1=1; b=5,c=2 -> +1*1=1 -> f[3] = 1+1+1 = 3
//   总方案数 = 1 + 2 + 1 + 3 = 7
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为数组长度，排序 O(n log n)，双层循环状态转移 O(n^2)。
// 空间复杂度：O(n)，哈希表与动态规划数组 f 的空间开销。
// ============================================================================
// clang-format on

class Solution {
    public int numFactoredBinaryTrees(int[] arr) {
        // 升序排列 arr，并把每个元素的初始树方案数设为 1
        final int mod = (int) 1e9 + 7;
        Arrays.sort(arr);
        int n = arr.length;
        long[] f = new long[n];
        Arrays.fill(f, 1);
        // 哈希映射 idx 存储数值对应位置，便于快速查找另一因子
        Map<Integer, Integer> idx = new HashMap<>(n);
        for (int i = 0; i < n; ++i) {
            idx.put(arr[i], i);
        }
        for (int i = 0; i < n; ++i) {
            int a = arr[i];
            for (int j = 0; j < i; ++j) {
                // 检查 b 是否为 a 的因子且 c = a / b 是否存在，转移更新 f[i]
                int b = arr[j];
                if (a % b == 0) {
                    int c = a / b;
                    if (idx.containsKey(c)) {
                        int k = idx.get(c);
                        f[i] = (f[i] + f[j] * f[k]) % mod;
                    }
                }
            }
        }
        long ans = 0;
        for (long v : f) {
            ans = (ans + v) % mod;
        }
        return (int) ans;
    }
}