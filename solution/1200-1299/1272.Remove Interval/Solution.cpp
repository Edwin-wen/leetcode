// clang-format off
// ============================================================================
// 1272. 删除区间 - 方法一：分类讨论
// 【算法思路】
// 由于输入 intervals 已经有序且互不相交，只需线性遍历每个区间 [a, b)，分析其与待删除区间 [x, y) 的相对位置。
// 若 a >= y 或 b <= x，说明两区间无交集，直接将 [a, b) 原样加入结果。
// 否则两区间相交：若左侧有剩余（a < x），加入 [a, x)；若右侧有剩余（b > y），加入 [y, b)；若被完全覆盖则均不加入。
// 【图示推演】
// 示例：intervals = [[0,2],[3,4],[5,7]], toBeRemoved = [1,6]
//   删除区间：      [1-------------6)
//   [0,2)  -> 左侧剩余 [0,1)，右侧无剩余 -> 加入 [0,1)
//   [3,4)  -> 被 [1,6) 完全覆盖 -> 全部删除
//   [5,7)  -> 左侧无剩余，右侧剩余 [6,7) -> 加入 [6,7)
//   最终结果：[[0,1], [6,7]]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为区间个数，仅需一次线性扫描；空间复杂度：O(1)（不计返回结果）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> removeInterval(vector<vector<int>>& intervals, vector<int>& toBeRemoved) {
        int x = toBeRemoved[0], y = toBeRemoved[1];
        vector<vector<int>> ans;
        for (auto& e : intervals) {
            int a = e[0], b = e[1];
            // 与待删除区间 [x, y) 无交集，直接保留原区间
            if (a >= y || b <= x) {
                ans.push_back(e);
            } else {
                // 存在相交部分时，若左端超出 x 则保留左残段 [a, x)
                if (a < x) {
                    ans.push_back({a, x});
                }
                // 若右端超出 y 则保留右残段 [y, b)
                if (b > y) {
                    ans.push_back({y, b});
                }
            }
        }
        return ans;
    }
};