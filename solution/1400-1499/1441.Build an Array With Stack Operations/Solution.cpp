// clang-format off
// ============================================================================
// 1441. 用栈操作构建数组 - 方法一：模拟
// 【算法思路】
// 整数流严格按 1, 2, ..., n 递增，且 target 也严格递增。用 cur 表示下一个从流中读入的整数（初始为 1）。
// 遍历 target 中的每个目标值 x：对所有满足 cur < x 的缺失数字，必须先 Push 再 Pop；遇到 cur == x 时只需 Push 保留，然后 cur 加 1。
// 【图示推演】
// target = [1, 3], n = 3, 初始 cur = 1
// x = 1: cur == 1 -> Push 1, cur = 2
// x = 3: cur = 2 < 3 -> Push 2, Pop 2, cur = 3
//        cur == 3 -> Push 3, cur = 4 -> 结束，返回 [「Push」,「Push」,「Pop」,「Push」]
// 【复杂度分析】
// 时间复杂度 O(target[-1]) <= O(n)，空间复杂度 O(1)（不计返回值空间）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> buildArray(vector<int>& target, int n) {
        vector<string> ans;
        int cur = 1;
        for (int x : target) {
            // 对小于当前目标值 x 的缺失数字，依次执行 Push 和 Pop
            while (cur < x) {
                ans.push_back("Push");
                ans.push_back("Pop");
                ++cur;
            }
            // 当前数字等于目标值 x，仅执行 Push 保留
            ans.push_back("Push");
            // 流指针 cur 前进到下一个整数
            ++cur;
        }
        return ans;
    }
};
