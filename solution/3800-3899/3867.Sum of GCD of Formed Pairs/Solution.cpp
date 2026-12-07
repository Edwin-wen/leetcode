// clang-format off
// ============================================================================
// 3867. 数对的最大公约数之和 - 方法一：前缀最大值 + 排序配对
//
// 【算法思路】
// 按题意分两步模拟：首先从左到右扫描 nums，动态维护前缀最大值 mx，并计算 prefixGcd[i] = gcd(nums[i], mx)。
// 然后将 prefixGcd 按升序排序，依次将第 i 小的元素 prefixGcd[i] 与第 i 大的元素 prefixGcd[n - 1 - i] 配对（共 n / 2 对，若 n 为奇数则忽略正中间元素），累加每对的 gcd 即为答案。
//
// 【图示推演】
// 示例: nums = [3, 6, 2, 8]
//   构造 prefixGcd:
//     i=0: x=3, mx=3 -> gcd(3,3)=3
//     i=1: x=6, mx=6 -> gcd(6,6)=6
//     i=2: x=2, mx=6 -> gcd(2,6)=2
//     i=3: x=8, mx=8 -> gcd(8,8)=8
//   排序后: prefixGcd = [2, 3, 6, 8]
//   首尾配对求和: gcd(2, 8) + gcd(3, 6) = 2 + 3 = 5
//
// 【复杂度分析】
// 时间复杂度：O(n log n + n log M)，排序耗时 O(n log n)，最多计算 1.5n 次最大公约数，每次 O(log M)。
// 空间复杂度：O(n)，用于存储 prefixGcd 数组。
// ============================================================================
// clang-format on

class Solution {
public:
    long long gcdSum(vector<int>& nums) {
        int n = nums.size();
        vector<int> prefix_gcd(n);
        int mx = 0;

        for (int i = 0; i < n; i++) {
            int x = nums[i];
            // 维护前缀最大值并计算当前位置的 prefix_gcd
            mx = max(mx, x);
            prefix_gcd[i] = gcd(x, mx);
        }

        // 将 prefix_gcd 升序排列以便首尾配对
        sort(prefix_gcd.begin(), prefix_gcd.end());

        long long ans = 0;
        for (int i = 0; i < n / 2; i++) {
            // 将最小与最大未配对元素组成数对并累加其最大公约数
            ans += gcd(prefix_gcd[i], prefix_gcd[n - i - 1]);
        }

        return ans;
    }
};
