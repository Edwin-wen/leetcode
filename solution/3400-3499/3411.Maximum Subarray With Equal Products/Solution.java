// clang-format off
// ============================================================================
// 3411. 最长乘积等价子数组 - 方法一：枚举 + 剪枝
//
// 【题目描述】
// 给你一个由 正整数 组成的数组 nums。
//
// 如果一个数组 arr 满足 prod(arr) == lcm(arr) * gcd(arr)，则称其为 乘积等价数组 ，其中：
//
// - prod(arr) 表示 arr 中所有元素的乘积。
//
// - gcd(arr) 表示 arr 中所有元素的最大公因数 (GCD)。
//
// - lcm(arr) 表示 arr 中所有元素的最小公倍数 (LCM)。
//
// 返回数组 nums 的 最长 乘积等价 子数组 的长度。
//
// 示例 1：
//
// 输入： nums = [1,2,1,2,1,1,1]
//
// 输出： 5
//
// 解释：
//
// 最长的乘积等价子数组是 [1, 2, 1, 1, 1]，其中 prod([1, 2, 1, 1, 1]) = 2， gcd([1, 2, 1, 1, 1]) = 1，以及 lcm([1, 2, 1, 1, 1]) = 2。
//
// 示例 2：
//
// 输入： nums = [2,3,4,5,6]
//
// 输出： 3
//
// 解释：
//
// 最长的乘积等价子数组是 [3, 4, 5]。
//
// 示例 3：
//
// 输入： nums = [1,2,3,1,4,5,1]
//
// 输出： 5
//
// 提示：
//
// - 2 <= nums.length <= 100
//
// - 1 <= nums[i] <= 10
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
