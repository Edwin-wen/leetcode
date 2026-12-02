// clang-format off
// ============================================================================
// 398. 随机数索引 - 方法一：水塘抽样（Reservoir Sampling）
//
// 【算法思路】
// 当调用 pick(target) 时，在 nums 中从左到右顺序扫描所有元素，
// 用计数器 n 统计到目前为止遇到过的等于 target 的元素个数：
// 每遇到第 n 个满足 nums[i] == target 的位置 i，就在 [1, n] 中等概率随机生成整数 x，
// 若 x == n（概率为 1 / n），则将候选索引 ans 更新为 i。
// 假设数组中共有 k 个位置等于 target，则每个有效索引最终留作答案的概率严格为 1 / k，且无需额外哈希表存储索引列表。
//
// 【图示推演】
// 示例 nums = [1, 2, 3, 3, 3]，调用 pick(3)：
//   i=2 (第1个3)：n=1，[1,1] 随机必中 1 -> ans = 2（留存概率 1）
//   i=3 (第2个3)：n=2，以 1/2 概率替换为 ans = 3（2、3 各占 1/2）
//   i=4 (第3个3)：n=3，以 1/3 概率替换为 ans = 4（2、3、4 最终各占 1/3）。
//
// 【复杂度分析】
// 时间复杂度：初始化 O(1)（若拷贝数组为 O(n)），每次 pick 为 O(N)（N 为 nums 长度）；空间复杂度：O(1) 额外辅助空间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> nums;

    Solution(vector<int>& nums) {
        this->nums = nums;
    }

    int pick(int target) {
        int n = 0, ans = 0;
        for (int i = 0; i < nums.size(); ++i) {
            // 仅对值等于 target 的下标参与水塘抽样
            if (nums[i] == target) {
                ++n;
                // 生成 [1, n] 随机数，以 1/n 的概率保留当前匹配下标
                int x = 1 + rand() % n;
                // 抽中时将返回索引更新为当前下标 i
                if (n == x) ans = i;
            }
        }
        return ans;
    }
};

/**
 * Your Solution object will be instantiated and called as such:
 * Solution* obj = new Solution(nums);
 * int param_1 = obj->pick(target);
 */