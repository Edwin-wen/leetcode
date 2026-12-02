// clang-format off
// ============================================================================
// 368. 最大整除子集 - 方法一：排序 + 动态规划（LIS 模型）
//
// 【算法思路】
// 整除关系具有传递性：若序列单调递增且满足 a < b < c，只要 b % a == 0 且 c % b == 0，必有 c % a == 0。
// 因此先将 nums 升序排列，问题等价于寻找最长的链，使得链中每个后继元素都能整除前驱元素。
// 定义 f[i] 表示以 nums[i] 为最大元素的最大整除子集大小，初始 f[i] = 1。
// 枚举 j < i，若 nums[i] % nums[j] == 0，则可状态转移 f[i] = max(f[i], f[j] + 1)，同时记录最大 f 值对应下标 k。
// 最后令 m = f[k]，从 k 开始倒序扫描：只要 nums[k] % nums[i] == 0 且 f[i] == m，便将 nums[i] 收入答案并更新 k = i, m = m - 1。
//
// 【图示推演】
// 示例 nums = [1, 2, 4, 6, 8]：
//   DP 求长度：f = [1, 2, 3, 3, 4]，最大值位置 k = 4（nums[4]=8, m=4）
//   倒序还原：
//     i=4: 8%8==0 且 f[4]==4 -> ans=[8], k=4, m=3
//     i=3: 8%6!=0 跳过
//     i=2: 8%4==0 且 f[2]==3 -> ans=[8,4], k=2, m=2
//     i=1: 4%2==0 且 f[1]==2 -> ans=[8,4,2], k=1, m=1
//     i=0: 2%1==0 且 f[0]==1 -> ans=[8,4,2,1], m=0 结束
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，排序 O(n log n) 加上双重循环 DP O(n^2)；空间复杂度：O(n)，用于 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> largestDivisibleSubset(vector<int>& nums) {
        // 升序排序后，整除链只需验证相邻两项的倍数关系
        ranges::sort(nums);
        int n = nums.size();
        int f[n];
        int k = 0;
        for (int i = 0; i < n; ++i) {
            f[i] = 1;
            for (int j = 0; j < i; ++j) {
                // nums[i] 可整除 nums[j]，则可将 nums[i] 接在以 nums[j] 结尾的子集之后
                if (nums[i] % nums[j] == 0) {
                    f[i] = max(f[i], f[j] + 1);
                }
            }
            // 持续追踪最长整除子集的末尾元素下标 k
            if (f[k] < f[i]) {
                k = i;
            }
        }
        int m = f[k];
        vector<int> ans;
        for (int i = k; m > 0; --i) {
            // 从最大长度 m 倒序回溯，同时满足整除链与长度递减即属于最优子集
            if (nums[k] % nums[i] == 0 && f[i] == m) {
                ans.push_back(nums[i]);
                k = i;
                --m;
            }
        }
        return ans;
    }
};