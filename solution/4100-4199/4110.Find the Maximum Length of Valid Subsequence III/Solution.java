// clang-format off
// ============================================================================
// 4110. 找出有效子序列的最大长度 III - 方法一：动态规划
//
// 【算法思路】
// 相邻两数之和能被 k 整除，等价于它们的余数 x 与 y 满足 y = (k - x) % k。因此当前元素的前驱余数是唯一确定的，有效子序列的余数只能在 x 与 y 之间交替（x == y 时全相同）。
// 对于同一余数，靠后的位置总能接在更优的前驱链上，因此只需用哈希表 last 记录每个余数最后一次出现的下标。定义 f[i] 为以 nums[i] 结尾的最长有效子序列长度，扫描到 i 时用 f[last[y]] + 1 更新 f[i] 并更新 last[x] = i。
//
// 【图示推演】
// 以 nums = [1, 2, 3, 4, 5], k = 3 为例：
//   i=0, v=1 -> x=1, 需 y=2 (无) -> f[0]=1, last={1:0}
//   i=1, v=2 -> x=2, 需 y=1 (j=0) -> f[1]=f[0]+1=2, last={1:0, 2:1}
//   i=2, v=3 -> x=0, 需 y=0 (无) -> f[2]=1, last={1:0, 2:1, 0:2}
//   i=3, v=4 -> x=1, 需 y=2 (j=1) -> f[3]=f[1]+1=3, last={1:3, 2:1, 0:2}
//   i=4, v=5 -> x=2, 需 y=1 (j=3) -> f[4]=f[3]+1=4, ans=4
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历数组，哈希表查询与更新均为 O(1)。
// 空间复杂度：O(n)，用于存储状态数组 f 与哈希表 last。
// ============================================================================
// clang-format on

class Solution {
    public int maximumLength(int[] nums, int k) {
        int n = nums.length;
        // f[i] 表示以 nums[i] 结尾的最长有效子序列长度
        int[] f = new int[n];
        Arrays.fill(f, 1);
        Map<Integer, Integer> last = new HashMap<>();
        int ans = 1;
        for (int i = 0; i < n; i++) {
            int x = nums[i] % k;
            // 计算与当前余数 x 互补的前驱余数 y
            int y = (k - x) % k;
            if (last.containsKey(y)) {
                int j = last.get(y);
                // 若互补余数 y 已出现，从其最近位置 j 转移并更新答案
                f[i] = Math.max(f[i], f[j] + 1);
                ans = Math.max(ans, f[i]);
            }
            // 记录余数 x 最新出现的下标
            last.put(x, i);
        }
        return ans;
    }
}