// clang-format off
// ============================================================================
// 4037. 最多有效分割位置 II - 方法一：前后缀 GCD + 枚举候选删除位置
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
