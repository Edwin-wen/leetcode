// clang-format off
// ============================================================================
// 1521. 找到最接近目标值的函数值 - 方法一：哈希表 + 枚举
// 【算法思路】
// func(arr, l, r) 等价于子数组 arr[l..r] 的按位与。固定右端点 r 时，左端点向左延伸会使按位与结果单调不增，且每次变化至少消去一个 1 比特，因此不同值至多 O(log M) 个。
// 用集合 pre 维护以上一个位置结尾的所有按位与结果；遍历到 x 时，将 pre 中每个值与 x 按位与并加入 x 本身得到 cur，同时用 cur 中各值更新与 target 的最小绝对差。
// 【图示推演】
// 以 arr = [9, 12, 3, 7], target = 5 为例：
//   x=9:  cur={9},          min|y-5|=4
//   x=12: cur={12, 8},      min|y-5|=3
//   x=3:  cur={3, 0},       min|y-5|=2  (|3-5|=2)
//   x=7:  cur={7, 3, 0},    min|y-5|=2 -> 返回 2。
// 【复杂度分析】
// 时间复杂度：O(n log M)，n 为数组长度，M 为数组最大值（集合大小不超过 20）。
// 空间复杂度：O(log M)，用于存储当前右端点对应的按位与结果集合。
// ============================================================================
// clang-format on

class Solution {
public:
    int closestToTarget(vector<int>& arr, int target) {
        int ans = abs(arr[0] - target);
        unordered_set<int> pre;
        pre.insert(arr[0]);
        for (int x : arr) {
            unordered_set<int> cur;
            cur.insert(x);
            for (int y : pre) {
                // 将上一位置的所有按位与结果与当前元素 x 继续按位与
                cur.insert(x & y);
            }
            for (int y : cur) {
                // 用所有以当前位置结尾的子数组按位与值更新最小差值
                ans = min(ans, abs(y - target));
            }
            // 滚动更新集合供下一位置使用
            pre = move(cur);
        }
        return ans;
    }
};