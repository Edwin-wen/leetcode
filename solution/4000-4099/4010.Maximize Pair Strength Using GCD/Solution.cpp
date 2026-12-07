// clang-format off
// ============================================================================
// 4010. 数对的最大强度 - 方法一：枚举
// 【算法思路】
// 数组长度 n <= 2000，无序数对总数不超过 2*10^6，可以直接双重循环枚举所有满足 i < j 的数对。
// 对每对 (nums[i], nums[j]) 用辗转相除法求最大公约数 g，计算强度 (nums[i] * nums[j]) / (g * g) 并维护全局最大值。
// 【图示推演】
// nums = [4, 6, 8]
// (4, 6): gcd=2 -> 4*6 / 4 = 6
// (4, 8): gcd=4 -> 4*8 / 16 = 2
// (6, 8): gcd=2 -> 6*8 / 4 = 12 (最大)
// 最终返回 12
// 【复杂度分析】
// 时间复杂度 O(n^2 log M)，空间复杂度 O(1)，M 为数组元素最大值。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maxPairStrength(vector<int>& nums) {
        int n = nums.size();
        long long ans = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                // 计算当前数对的最大公约数
                long long g = gcd(nums[i], nums[j]);
                // 按定义计算数对强度，用 64 位整数防乘法溢出
                long long x = 1LL * nums[i] * nums[j] / (g * g);
                // 更新最大数对强度
                ans = max(ans, x);
            }
        }

        return ans;
    }
};