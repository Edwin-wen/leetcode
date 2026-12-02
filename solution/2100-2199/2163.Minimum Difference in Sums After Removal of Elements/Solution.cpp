// clang-format off
// ============================================================================
// 2163. 删除元素后和的最小差值 - 方法一：优先队列（大小根堆）+ 前后缀和 + 枚举分割点
//
// 【算法思路】
// 从 3n 个元素中删除 n 个后，前 n 个与后 n 个必然被某个分割点 i（n <= i <= 2n）隔开：前一部分全部来自前 i 个元素，后一部分全部来自后 3n - i 个元素。
// 为使 sumfirst - sumsecond 最小，前一部分应尽量小（用大根堆维护前 i 个元素中最小的 n 个之和 pre[i]），后一部分应尽量大（用小根堆维护后段中最大的 n 个之和 suf[i]）；最后枚举所有分割点 i in [n, 2n]，取 pre[i] - suf[i+1] 的最小值。
//
// 【图示推演】
// 以 nums = [7, 9, 5, 8, 1, 3] (n = 2) 为例：
//   前缀最小 2 个元素和 pre (大根堆)：
//     i=2([7,9]): pre[2]=16 | i=3([7,9,5]): 弹出9 -> pre[3]=12 | i=4([7,9,5,8]): 弹出8 -> pre[4]=12
//   后缀最大 2 个元素和 suf (小根堆)：
//     i=5([1,3]): suf[5]=4  | i=4([8,1,3]): 弹出1 -> suf[4]=11 | i=3([5,8,1,3]): 弹出3 -> suf[3]=13
//   枚举分割点 i in [2, 4]：
//     i=2: 16-13=3 | i=3: 12-11=1 | i=4: 12-4=8 -> 最小差值为 1
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，其中 3n 为数组长度，每个元素至多入堆出堆一次。
// - 空间复杂度：O(n)，用于存储前后缀数组 pre、suf 以及大小为 n 的堆。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minimumDifference(vector<int>& nums) {
        int m = nums.size();
        int n = m / 3;

        using ll = long long;
        ll s = 0;
        ll pre[m + 1];
        priority_queue<int> q1;
        for (int i = 1; i <= n * 2; ++i) {
            int x = nums[i - 1];
            s += x;
            q1.push(x);
            // 大根堆超过 n 个元素时弹出最大值，保证堆中始终是前 i 个里最小的 n 个数
            if (q1.size() > n) {
                s -= q1.top();
                q1.pop();
            }
            pre[i] = s;
        }
        s = 0;
        ll suf[m + 1];
        priority_queue<int, vector<int>, greater<int>> q2;
        for (int i = m; i > n; --i) {
            int x = nums[i - 1];
            s += x;
            q2.push(x);
            // 小根堆超过 n 个元素时弹出最小值，保证堆中始终是后缀里最大的 n 个数
            if (q2.size() > n) {
                s -= q2.top();
                q2.pop();
            }
            suf[i] = s;
        }
        ll ans = 1e18;
        for (int i = n; i <= n * 2; ++i) {
            // 枚举分割点 i in [n, 2n]，更新最小差值 pre[i] - suf[i+1]
            ans = min(ans, pre[i] - suf[i + 1]);
        }
        return ans;
    }
};