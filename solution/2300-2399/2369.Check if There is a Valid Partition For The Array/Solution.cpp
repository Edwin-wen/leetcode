// clang-format off
// ============================================================================
// 2369. 检查数组是否存在有效划分 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i) 表示后缀 nums[i..] 是否存在有效划分，边界条件为 i >= n 时返回 true。
// 在位置 i 处尝试三种合法子数组：两相等（跳至 i+2）、三相等（跳至 i+3）、三连续递增（跳至 i+3），任一分支成功即可；使用记忆化数组 f[i] 缓存结果避免重复计算。
//
// 【图示推演】
// 示例：nums = [4, 4, 4, 5, 6]
//   dfs(0): 尝试 [4,4] -> dfs(2)
//   dfs(2): [4,5,6] 满足三连续递增 -> dfs(5) = true
//   回溯得 dfs(2)=true -> dfs(0)=true
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个状态 i 至多计算一次。
// 空间复杂度：O(n)，用于记忆化数组及递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    bool validPartition(vector<int>& nums) {
        n = nums.size();
        this->nums = nums;
        f.assign(n, -1);
        return dfs(0);
    }

private:
    int n;
    vector<int> f;
    vector<int> nums;

    bool dfs(int i) {
        if (i >= n) {
            return true;
        }
        // 命中记忆化缓存直接返回，避免重复搜索
        if (f[i] != -1) {
            return f[i] == 1;
        }
        // 分别判定从 i 开始的两相等、三相等与三连续递增条件
        bool a = i + 1 < n && nums[i] == nums[i + 1];
        bool b = i + 2 < n && nums[i] == nums[i + 1] && nums[i + 1] == nums[i + 2];
        bool c = i + 2 < n && nums[i + 1] - nums[i] == 1 && nums[i + 2] - nums[i + 1] == 1;
        // 任一合法划分及其后续后缀可行即标记 f[i] = 1
        f[i] = ((a && dfs(i + 2)) || ((b || c) && dfs(i + 3))) ? 1 : 0;
        return f[i] == 1;
    }
};
