// clang-format off
// ============================================================================
// 2584. 分割数组使乘积互质 - 方法一：质因数分解
//
// 【算法思路】
// 1. 前缀乘积与后缀乘积互质，等价于左右两部分没有任何公共质因子，即每个质因子首次出现与末次出现必须位于分割点同侧。
// 2. 对每个 nums[i] 做试除质因数分解，用哈希表 first 记录每个质因子首次出现的下标，同时用数组 last[first[p]] 记录该起始位置必须延伸覆盖的最右下标。
// 3. 从左向右扫描 last 并维护当前区间覆盖的最右边界 mx；一旦出现 mx < i，说明 [0..mx] 内的所有质因子均未在右侧再出现，mx 即为最小有效分割下标。
//
// 【图示推演】
// 示例: nums = [4, 7, 8, 15, 3, 5]
// 质因子首末位置: 2->[0,2], 7->[1,1], 3->[3,4], 5->[3,5]
// last = [2, 1, 2, 5, 4, 5]
// i=0: mx=2 -> i=1: mx=2 -> i=2: mx=2 -> i=3: mx=2 < 3，返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n * sqrt(M))，空间复杂度：O(n + M / log M)，其中 M = max(nums)。
// ============================================================================
// clang-format on

class Solution {
    public int findValidSplit(int[] nums) {
        // 记录每个质因子首次出现的下标
        Map<Integer, Integer> first = new HashMap<>();
        int n = nums.length;
        int[] last = new int[n];
        for (int i = 0; i < n; ++i) {
            // 初始化每个位置至少覆盖到自身
            last[i] = i;
        }
        for (int i = 0; i < n; ++i) {
            int x = nums[i];
            for (int j = 2; j <= x / j; ++j) {
                if (x % j == 0) {
                    if (first.containsKey(j)) {
                        // 更新该质因子首次出现位置对应的最右覆盖边界
                        last[first.get(j)] = i;
                    } else {
                        first.put(j, i);
                    }
                    while (x % j == 0) {
                        x /= j;
                    }
                }
            }
            if (x > 1) {
                if (first.containsKey(x)) {
                    last[first.get(x)] = i;
                } else {
                    first.put(x, i);
                }
            }
        }
        int mx = last[0];
        for (int i = 0; i < n; ++i) {
            // 当前覆盖最右边界小于 i，说明可在 mx 处切分
            if (mx < i) {
                return mx;
            }
            mx = Math.max(mx, last[i]);
        }
        return -1;
    }
}