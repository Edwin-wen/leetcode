// clang-format off
// ============================================================================
// 1893. 检查是否区域内所有整数都被覆盖 - 方法一：差分数组
//
// 【算法思路】
// 由于区间端点值域仅为 [1, 50]，开一个长度为 52 的差分数组 diff。对每个覆盖区间 [l, r]，执行 diff[l] += 1 与 diff[r + 1] -= 1。
// 从左到右扫描 diff 并维护前缀和 s（即当前整数 i 被覆盖的次数）：若在 [left, right] 范围内出现任意 s <= 0 的点，说明该整数未被覆盖，返回 false；否则全部覆盖返回 true。
//
// 【图示推演】
// 示例: ranges = [[1,2], [3,4], [5,6]], left = 2, right = 5
// diff: diff[1]+=1, diff[3]-=1; diff[3]+=1, diff[5]-=1; diff[5]+=1, diff[7]-=1
// 前缀和 s: i=1..6 均有 s = 1 > 0 -> 区间 [2, 5] 全部被覆盖 -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n + M)，其中 n 为 ranges 长度，M = 52 为值域大小。
// - 空间复杂度：O(M)，差分数组占用固定长度空间。
// ============================================================================
// clang-format on

class Solution {
public:
    bool isCovered(vector<vector<int>>& ranges, int left, int right) {
        vector<int> diff(52);
        for (auto& range : ranges) {
            int l = range[0], r = range[1];
            // 差分标记：区间 [l, r] 覆盖次数整体加 1
            ++diff[l];
            --diff[r + 1];
        }
        int s = 0;
        for (int i = 0; i < diff.size(); ++i) {
            // 还原当前位置 i 的实际被覆盖次数
            s += diff[i];
            // 若目标区间 [left, right] 内存在未被覆盖的整数，返回 false
            if (s <= 0 && left <= i && i <= right) {
                return false;
            }
        }
        return true;
    }
};