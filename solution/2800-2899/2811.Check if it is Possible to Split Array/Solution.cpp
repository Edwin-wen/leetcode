// clang-format off
// ============================================================================
// 2811. 判断是否能拆分数组 - 方法一：记忆化搜索
//
// 【算法思路】
// 预处理前缀和数组 s，以便 O(1) 查询任意子数组的元素和。
// 定义 dfs(i, j) 表示子数组 nums[i..j] 能否合法拆分为单个元素，并用二维数组 f 记忆化。
// 当 i == j 时直接返回 true；否则枚举切分点 k in [i, j - 1]，若左右两段均满足「长度为 1 或元素和 >= m」且两段都能递归拆分，则返回 true。
//
// 【图示推演】
// nums = [2, 2, 1], m = 4, 前缀和 s = [0, 2, 4, 5]
// dfs(0, 2):
//   k=0: 左 [2](len=1合法), 右 [2,1](sum=3 < 4不合法)
//   k=1: 左 [2,2](sum=4 >= 4合法), 右 [1](len=1合法)
//        递归 dfs(0,1)->true 且 dfs(2,2)->true -> 返回 true
//
// 【复杂度分析】
// 时间复杂度 O(n^3)，空间复杂度 O(n^2)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
public:
    bool canSplitArray(vector<int>& nums, int m) {
        int n = nums.size();
        vector<int> s(n + 1);
        for (int i = 1; i <= n; ++i) {
            // 预处理前缀和数组，支持 O(1) 查询区间和
            s[i] = s[i - 1] + nums[i - 1];
        }
        int f[n][n];
        memset(f, -1, sizeof f);
        function<bool(int, int)> dfs = [&](int i, int j) {
            if (i == j) {
                return true;
            }
            if (f[i][j] != -1) {
                return f[i][j] == 1;
            }
            for (int k = i; k < j; ++k) {
                // 检查左半段 [i..k] 是否长度为 1 或元素和 >= m
                bool a = k == i || s[k + 1] - s[i] >= m;
                bool b = k == j - 1 || s[j + 1] - s[k + 1] >= m;
                // 左右两段均合法且能继续拆分时，记忆化返回 true
                if (a && b && dfs(i, k) && dfs(k + 1, j)) {
                    f[i][j] = 1;
                    return true;
                }
            }
            f[i][j] = 0;
            return false;
        };
        return dfs(0, n - 1);
    }
};