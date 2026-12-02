// clang-format off
// ============================================================================
// 1819. 序列中不同最大公约数的数目 - 方法一：枚举倍数 + 数学
//
// 【算法思路】
// 任意非空子序列的最大公约数不会超过数组最大值 mx。先用布尔数组或集合 vis 记录数组中出现过的数。
// 枚举候选最大公约数 x in [1, mx]：x 能作为某子序列的 GCD，当且仅当数组中所有 x 的倍数的 GCD 恰好等于 x。
// 因此枚举 x 的倍数 y = x, 2x, 3x, ... <= mx，若 y 存在则不断与当前 g 求 gcd；
// 一旦 g == x 即说明 x 合法，答案加 1 并提前结束内层循环。
//
// 【图示推演】
// 示例: nums = [6, 10, 3], mx = 10, vis = {3, 6, 10}
//   x=1: 倍数 3, 6, 10 -> gcd(3, 10) = 1 -> 合法
//   x=2: 倍数 6, 10 -> gcd(6, 10) = 2 -> 合法
//   x=3: 倍数 3 -> gcd = 3 -> 合法; 同理 x=6, x=10 合法
// 共 5 个不同 GCD。
//
// 【复杂度分析】
// 时间复杂度：O(n + M log M)，其中 M = max(nums)，调和级数枚举倍数总次数为 O(M log M)。
// 空间复杂度：O(M)，记录元素是否出现。
// ============================================================================
// clang-format on

class Solution {
    public int countDifferentSubsequenceGCDs(int[] nums) {
        int mx = Arrays.stream(nums).max().getAsInt();
        boolean[] vis = new boolean[mx + 1];
        for (int x : nums) {
            vis[x] = true;
        }
        int ans = 0;
        for (int x = 1; x <= mx; ++x) {
            int g = 0;
            for (int y = x; y <= mx; y += x) {
                if (vis[y]) {
                    // 对数组中存在的 x 的倍数累加计算最大公约数
                    g = gcd(g, y);
                    // 一旦最大公约数恰好等于 x 即计数并提前退出
                    if (x == g) {
                        ++ans;
                        break;
                    }
                }
            }
        }
        return ans;
    }

    // 辗转相除法求两数最大公约数
    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}