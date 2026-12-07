// clang-format off
// ============================================================================
// 3872. 替换最多一个元素后的最长等差子数组 - 方法一：前后缀分解 + 枚举修改点
//
// 【算法思路】
// 先计算相邻差分数组 d[i] = nums[i] - nums[i - 1]，再通过前后缀 DP 预处理：f[i] 表示以 i 结尾的最长等差子数组长度，g[i] 表示以 i 开头的最长等差子数组长度。
// 随后枚举被修改的位置 i，分四种情况更新答案：
// 1. 不修改，直接取 f[i] 或 g[i]；
// 2. 修改 nums[i] 以延长左侧等差段，长度为 f[i - 1] + 1；
// 3. 修改 nums[i] 以延长右侧等差段，长度为 g[i + 1] + 1；
// 4. 若 0 < i < n - 1 且 nums[i + 1] - nums[i - 1] 为偶数，可把 nums[i] 改为两端中点，公差 diff = (nums[i + 1] - nums[i - 1]) / 2，基础长度为 3，若左侧公差 d[i - 1] == diff 则加上 f[i - 1] - 1，若右侧公差 d[i + 2] == diff 则加上 g[i + 1] - 1。
//
// 【图示推演】
// 示例: nums = [9, 7, 5, 10, 1]
//   差分 d = [0, -2, -2, 5, -9]
//   前缀等差长 f = [1, 2, 3, 2, 2]
//   后缀等差长 g = [3, 2, 2, 2, 1]
//   枚举修改 i=3 (nums[3]=10): nums[4] - nums[2] = 1 - 5 = -4 (偶) -> diff = -2
//     左侧 d[2] == -2 -> 合并左侧 f[2] - 1 = 2
//     合并总长 k = 3 + 2 = 5 (对应 [9, 7, 5, 3, 1]) -> ans = 5
//
// 【复杂度分析】
// 时间复杂度：O(n)，预处理差分与前后缀数组及枚举修改点均为线性遍历。
// 空间复杂度：O(n)，需要 d、f、g 三个长度为 n 的数组。
// ============================================================================
// clang-format on

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] d = new int[n];
        // 计算相邻差分数组 d
        for (int i = 1; i < n; i++) {
            d[i] = nums[i] - nums[i - 1];
        }

        int[] f = new int[n];
        int[] g = new int[n];
        Arrays.fill(f, 2);
        Arrays.fill(g, 2);
        f[0] = 1;
        g[n - 1] = 1;

        // 预处理以 i 结尾的最长等差子数组长度 f[i]
        for (int i = 2; i < n; i++) {
            if (d[i] == d[i - 1]) {
                f[i] = f[i - 1] + 1;
            }
        }

        // 预处理以 i 开头的最长等差子数组长度 g[i]
        for (int i = n - 3; i >= 0; i--) {
            if (d[i + 1] == d[i + 2]) {
                g[i] = g[i + 1] + 1;
            }
        }

        int ans = 3;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, Math.max(f[i], g[i]));
            if (i > 0) {
                ans = Math.max(ans, f[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = Math.max(ans, g[i + 1] + 1);
            }
            if (i > 0 && i < n - 1) {
                // 尝试将 nums[i] 改为左右中点并桥接两侧同公差等差段
                int diff = nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    diff /= 2;
                    int k = 3;
                    if (i > 1 && diff == d[i - 1]) {
                        k += f[i - 1] - 1;
                    }
                    if (i < n - 2 && diff == d[i + 2]) {
                        k += g[i + 1] - 1;
                    }
                    ans = Math.max(ans, k);
                }
            }
        }
        return ans;
    }
}
