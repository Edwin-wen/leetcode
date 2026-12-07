// clang-format off
// ============================================================================
// 3411. 最长乘积等价子数组 - 方法一：枚举 + 剪枝
//
// 【算法思路】
// 数组长度不超过 100 且元素值不超过 10，可以固定左端点 i 向右枚举右端点 j，动态维护子数组的乘积 p、最大公因数 g 与最小公倍数 l。
// 由于任意子数组的 lcm(arr) <= lcm(nums) 且 gcd(arr) <= max(nums)，当累乘结果 p 超过 lcm(nums) * max(nums) 时，继续向右扩展不可能再满足 p == g * l，可直接剪枝跳出。
//
// 【图示推演】
// 示例: nums = [1, 2, 1, 2, 1, 1, 1]
// 全数组 lcm = 2, max = 2 -> 剪枝上界 maxP = 4
// 从 i = 2 开始向右枚举:
//   j=2: [1]           p=1, g=1, l=1 -> p==g*l, ans=1
//   j=3: [1,2]         p=2, g=1, l=2 -> p==g*l, ans=2
//   j=6: [1,2,1,1,1]   p=2, g=1, l=2 -> p==g*l, ans=5
//
// 【复杂度分析】
// 时间复杂度：O(n^2 log M)（带剪枝后实际很快），其中 n 为数组长度，M 为元素最大值。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int maxLength(int[] nums) {
        int mx = 0, ml = 1;
        for (int x : nums) {
            mx = Math.max(mx, x);
            ml = lcm(ml, x);
        }
        // 计算乘积剪枝上界：全数组最小公倍数乘以最大值
        int maxP = ml * mx;
        int n = nums.length;
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int p = 1, g = 0, l = 1;
            for (int j = i; j < n; ++j) {
                p *= nums[j];
                g = gcd(g, nums[j]);
                l = lcm(l, nums[j]);
                // 判断当前子数组是否满足 prod == gcd * lcm 并更新最大长度
                if (p == g * l) {
                    ans = Math.max(ans, j - i + 1);
                }
                // 累乘超过上界后不再可能相等，提前剪枝
                if (p > maxP) {
                    break;
                }
            }
        }
        return ans;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private int lcm(int a, int b) {
        return a / gcd(a, b) * b;
    }
}
