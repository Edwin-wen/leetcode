// clang-format off
// ============================================================================
// 2614. 对角线上的质数 - 方法一：数学 + 模拟
// 【算法思路】
// 遍历矩阵的每一行 i，只需考察主对角线元素 nums[i][i] 和副对角线元素 nums[i][n - i - 1]。
// 编写试除法质数判定函数 isPrime(x)：小于 2 直接返回 false，否则枚举 2 到 sqrt(x) 检查是否存在整除因子。
// 对所有位于对角线上的质数取最大值，若不存在质数则初始值 0 即为答案。
// 【图示推演】
// nums = [[1,2,3], [5,6,7], [9,10,11]] (n = 3)：
//   i=0: 主 nums[0][0]=1(非质数), 副 nums[0][2]=3(质数) -> ans=3
//   i=1: 主 nums[1][1]=6(非质数), 副 nums[1][1]=6(非质数) -> ans=3
//   i=2: 主 nums[2][2]=11(质数),  副 nums[2][0]=9(非质数) -> ans=11
// 【复杂度分析】
// 时间复杂度：O(n * sqrt(M))，其中 n 为矩阵阶数，M 为对角线元素最大值。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int diagonalPrime(vector<vector<int>>& nums) {
        int n = nums.size();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            // 检查主对角线元素是否为质数并更新最大值
            if (isPrime(nums[i][i])) {
                ans = max(ans, nums[i][i]);
            }
            // 检查副对角线元素是否为质数并更新最大值
            if (isPrime(nums[i][n - i - 1])) {
                ans = max(ans, nums[i][n - i - 1]);
            }
        }
        return ans;
    }

    bool isPrime(int x) {
        if (x < 2) {
            return false;
        }
        // 试除到 sqrt(x)，用 i <= x / i 避免乘法溢出
        for (int i = 2; i <= x / i; ++i) {
            if (x % i == 0) {
                return false;
            }
        }
        return true;
    }
};