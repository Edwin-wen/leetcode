// clang-format off
// ============================================================================
// 3780. 能被 3 整除的三元组最大和 - 方法一：排序 + 分组 + 枚举
// 【算法思路】
// 将数组 nums 升序排序后，按元素对 3 取模的余数分为三组 g[0]、g[1]、g[2]，每组末尾均为该余数下的最大可用元素。
// 枚举前两个元素所属余数组 a、b（0 <= a, b < 3），则第三个元素必须来自余数组 c = (3 - (a + b) % 3) % 3。
// 每次从对应组末尾临时弹出最大元素（防止同一元素被重复选取），若三组均有可用元素则更新三元组最大和，最后回溯恢复。
// 【图示推演】
// 以 nums = [4, 2, 3, 1] 为例：
// 排序后 [1, 2, 3, 4] -> 分组: g[0]=[3], g[1]=[1,4], g[2]=[2]
// 枚举 (a=0, b=1) -> c=2: 选 x=3, y=4, z=2 -> 和为 9
// 其余合法组合均不超过 9 -> 返回 9
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，分组枚举仅 9 种组合为 O(1)。
// 空间复杂度：O(n)，用于按模 3 分组存储所有元素。
// ============================================================================
// clang-format on

class Solution {
    public int maximumSum(int[] nums) {
        // 排序后分组，各组末尾即为最大元素
        Arrays.sort(nums);
        List<Integer>[] g = new ArrayList[3];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int x : nums) {
            // 按 x % 3 将元素加入对应分组
            g[x % 3].add(x);
        }
        int ans = 0;
        for (int a = 0; a < 3; a++) {
            if (!g[a].isEmpty()) {
                int x = g[a].remove(g[a].size() - 1);
                for (int b = 0; b < 3; b++) {
                    if (!g[b].isEmpty()) {
                        int y = g[b].remove(g[b].size() - 1);
                        // 确定第三个元素所需的余数组 c
                        int c = (3 - (a + b) % 3) % 3;
                        if (!g[c].isEmpty()) {
                            int z = g[c].get(g[c].size() - 1);
                            // 累加三个最大可用元素并更新最大和
                            ans = Math.max(ans, x + y + z);
                        }
                        g[b].add(y);
                    }
                }
                g[a].add(x);
            }
        }
        return ans;
    }
}
