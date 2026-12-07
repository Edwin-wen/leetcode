// clang-format off
// ============================================================================
// 1787. 使所有区间的异或结果为零 - 方法一：动态规划
//
// 【题目描述】
// 给你一个整数数组 nums 和一个整数 k 。区间 [left, right]（left ）的 异或结果 是对下标位于 left 和 right（包括 left 和 right ）之间所有元素进行 XOR 运算的结果：nums[left] XOR nums[left+1] XOR ... XOR nums[right] 。
//
// 返回数组中 要更改的最小元素数 ，以使所有长度为 k 的区间异或结果等于零。
//
// 示例 1：
//
// 输入：nums = [1,2,0,3,0], k = 1
// 输出：3
// 解释：将数组 [1,2,0,3,0] 修改为 [0,0,0,0,0]
//
// 示例 2：
//
// 输入：nums = [3,4,5,2,1,7,3,4,7], k = 3
// 输出：3
// 解释：将数组 [3,4,5,2,1,7,3,4,7] 修改为 [3,4,7,3,4,7,3,4,7]
//
// 示例 3：
//
// 输入：nums = [1,2,4,1,2,5,1,2,6], k = 3
// 输出：3
// 解释：将数组[1,2,4,1,2,5,1,2,6] 修改为 [1,2,3,1,2,3,1,2,3]
//
// 提示：
//
// - 1
//
// - 0
//
// 【算法思路】
// 任意长度为 k 的连续区间异或和为 0，由相邻窗口异或相等可推出 nums[i] == nums[i + k]，即修改后的数组必以 k 为周期，且一个周期内 k 个数异或和为 0。
// 将下标按模 k 分成 k 组，统计每组大小 size[i] 及各数值出现次数 cnt[i][v]。
// 滚动数组 f[j] 表示处理到当前组时异或和为 j 的最小修改次数。转移分两类：整组改成一个未在组内出现的新值（代价 min(f) + size[i]），或改成组内已有值 v（代价 f[j ^ v] + size[i] - cnt[i][v]）。最终返回 f[0]。
//
// 【图示推演】
// 以 nums = [1, 2, 0, 3, 0], k = 1 为例：
//   仅 1 组 (size=5)，cnt[0] = {0:2, 1:1, 2:1, 3:1}
//   初始 f[0]=0，其余为 inf -> min(f)=0
//   目标异或和 j=0：取组内已有值 v=0 -> f[0^0] + 5 - 2 = 3
//   最终 f[0] = 3
//
// 【复杂度分析】
// 时间复杂度：O(k * U + n * U)，其中 U = 2^10 = 1024 为值域上限，n 为数组长度。
// 空间复杂度：O(U + n)，用于存储滚动 DP 数组与各组频次哈希表。
// ============================================================================
// clang-format on

class Solution {
    public int minChanges(int[] nums, int k) {
        int n = 1 << 10;
        Map<Integer, Integer>[] cnt = new Map[k];
        Arrays.setAll(cnt, i -> new HashMap<>());
        int[] size = new int[k];
        for (int i = 0; i < nums.length; ++i) {
            int j = i % k;
            // 按模 k 分组统计频次与各组元素总数
            cnt[j].merge(nums[i], 1, Integer::sum);
            size[j]++;
        }
        int[] f = new int[n];
        final int inf = 1 << 30;
        Arrays.fill(f, inf);
        f[0] = 0;
        for (int i = 0; i < k; ++i) {
            int[] g = new int[n];
            // 先按「整组全改」初始化新状态数组 g
            Arrays.fill(g, min(f) + size[i]);
            for (int j = 0; j < n; ++j) {
                for (var e : cnt[i].entrySet()) {
                    int v = e.getKey(), c = e.getValue();
                    // 再枚举组内已有值 v，利用 f[j ^ v] + size[i] - c 尝试更优转移
                    g[j] = Math.min(g[j], f[j ^ v] + size[i] - c);
                }
            }
            f = g;
        }
        return f[0];
    }

    private int min(int[] arr) {
        int mi = arr[0];
        for (int v : arr) {
            mi = Math.min(mi, v);
        }
        return mi;
    }
}