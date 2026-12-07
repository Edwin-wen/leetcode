// clang-format off
// ============================================================================
// 4037. 最多有效分割位置 II - 方法一：前后缀 GCD + 枚举候选删除位置
// 【题目描述】
// 给你一个整数数组 nums。
//
// 你可以从 nums 中移除 至多一个 元素。记 arr 为按原始顺序保留其余元素后得到的数组，m 为其长度。
//
// 如果 arr 的 分割位置 i 满足以下条件，则称其为 有效的 ：
//
// - 0 <= i < m - 1，且
//
// - gcd(arr[0..i]) == gcd(arr[i + 1..m - 1])。
//
// 长度为 1 的数组没有有效的分割位置。
//
// arr 的 得分 是有效分割位置的数量。
//
// 返回 arr 的 最大可能得分 。
//
// gcd(a) 表示数组 a 中所有元素的最大公约数。
//
// 示例 1：
//
// 输入： nums = [10,30,15,10]
//
// 输出： 2
//
// 解释：
//
// 一种最优解是移除 nums[2] = 15。此时 arr = [10, 30, 10]。
//
// 分割位置如下：
//
// | 分割位置 i |
// | gcd(arr[0..i]) |
// | gcd(arr[i + 1..m - 1]) |
//
// | 0 |
// | 10 |
// | 10 |
//
// | 1 |
// | 10 |
// | 10 |
//
// 所有分割位置都是有效的。因此，答案为 2。
//
// 示例 2：
//
// 输入： nums = [2,10,14]
//
// 输出： 1
//
// 解释：
//
// 一种最优解是不移除任何元素。此时 arr = [2, 10, 14]。
//
// 分割位置如下：
//
// | 分割位置 i |
// | gcd(arr[0..i]) |
// | gcd(arr[i + 1..m - 1]) |
//
// | 0 |
// | 2 |
// | 2 |
//
// | 1 |
// | 2 |
// | 14 |
//
// 只有下标 0 处的分割位置是有效的。因此，答案为 1。
//
// 示例 3：
//
// 输入： nums = [2,4]
//
// 输出： 0
//
// 解释：
//
// 唯一拥有分割位置的剩余数组是 arr = [2, 4]。
//
// 分割位置如下：
//
// | 分割位置 i |
// | gcd(arr[0..i]) |
// | gcd(arr[i + 1..m - 1]) |
//
// | 0 |
// | 2 |
// | 4 |
//
// 没有有效的分割位置。因此，答案为 0。
//
// 提示：
//
// - 2 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// 【算法思路】
// 前缀 GCD 序列单调递减且每次变化至少减半，因此前缀与后缀 GCD 各自至多变化 O(log M) 次。
// 若下标 i 处前缀 GCD 与后缀 GCD 均未发生变化，则删除 nums[i] 不改变其余前后缀 GCD，反而使分割点减少，得分不会增加。
// 因此仅需正向、反向各扫描一次标记 GCD 发生变化的候选下标（至多 O(log M) 个），对这些候选下标分别删除后 O(n) 计分并与不删除取最大值。
// 【图示推演】
// 示例 nums = [10, 30, 15, 10]：
//   正向 GCD: [10, 10, 5, 5] -> 变化下标 pos1 = {0, 2}
//   反向 GCD: [10, 5, 5, 5]  -> 对应原下标 pos2 = {3, 2}
//   候选删除下标仅 {0, 2, 3}；删除下标 2 (15) 得 [10, 30, 10]，有效分割 2 个
//   与不删除得分 1 比较，返回最大值 2
// 【复杂度分析】
// 时间复杂度：O(n log^2 M)，至多 O(log M) 个候选位置，每次计分 O(n log M)。
// 空间复杂度：O(n)，用于存储标记数组与前后缀 GCD 数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxValidSplits(vector<int>& nums) {
        int n = nums.size();

        // 正向与反向各标记一次 GCD 发生变化的下标，候选总数 O(log M)
        vector<bool> pos1 = mark(nums);

        vector<int> rev = nums;
        reverse(rev.begin(), rev.end());
        vector<bool> pos2 = mark(rev);

        int ans = calc(nums);

        for (int i = 0; i < n; ++i) {
            // 仅枚举前缀或后缀 GCD 发生变化的下标作为删除候选
            if (pos1[i] || pos2[n - 1 - i]) {
                vector<int> arr;
                arr.reserve(n - 1);

                for (int j = 0; j < n; ++j) {
                    if (i != j) {
                        arr.push_back(nums[j]);
                    }
                }

                ans = max(ans, calc(arr));
            }
        }

        return ans;
    }

private:
    vector<bool> mark(const vector<int>& nums) {
        int n = nums.size();
        vector<bool> pos(n);

        pos[0] = true;
        int g = nums[0];

        for (int i = 1; i < n; ++i) {
            // 若新前缀 GCD 严格变小，说明当前位置可能影响全局分割得分
            int ng = gcd(g, nums[i]);
            pos[i] = ng != g;
            g = ng;
        }

        return pos;
    }

    int calc(const vector<int>& arr) {
        int n = arr.size();
        vector<int> pre(n), suf(n);

        pre[0] = arr[0];
        for (int i = 1; i < n; ++i) {
            pre[i] = gcd(pre[i - 1], arr[i]);
        }

        suf[n - 1] = arr[n - 1];
        for (int i = n - 2; i >= 0; --i) {
            suf[i] = gcd(suf[i + 1], arr[i]);
        }

        int ans = 0;
        for (int i = 0; i + 1 < n; ++i) {
            if (pre[i] == suf[i + 1]) {
                ++ans;
            }
        }

        return ans;
    }
};
