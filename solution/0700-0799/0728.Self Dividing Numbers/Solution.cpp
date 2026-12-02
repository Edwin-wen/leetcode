// clang-format off
// ============================================================================
// 728. 自除数 - 方法一：模拟逐位拆解校验
//
// 【算法思路】
// 编写辅助函数 check(x) 判断整数 x 是否为自除数：使用副本 y 反复取模 10 获取每一位数字并整除 10。
// 只要某一位为 0，或 x 不能被该位数字整除（x % (y % 10) != 0），立即返回 false；若所有位均满足则返回 true。
// 枚举闭区间 [left, right] 内的每个整数 x，将通过 check(x) 校验的数依次加入答案列表。
//
// 【图示推演】
// x = 128:
//   y = 128 -> 末位 8 != 0 且 128 % 8 == 0 -> y = 12
//   y = 12  -> 末位 2 != 0 且 128 % 2 == 0 -> y = 1
//   y = 1   -> 末位 1 != 0 且 128 % 1 == 0 -> y = 0 -> 返回 true
// x = 102 -> 末位 2 整除，下步末位 0 -> 含零直接返回 false
//
// 【复杂度分析】
// 时间复杂度 O(n log10 M)，空间复杂度 O(1)（不计返回结果数组），其中 n 为区间长度，M = right。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> selfDividingNumbers(int left, int right) {
        auto check = [&](int x) -> bool {
            // 用副本 y 不断除以 10，逐位提取 x 的十进制数字
            for (int y = x; y; y /= 10) {
                // 含数字 0 或 x 无法被当前位整除时均不满足自除数定义
                if (y % 10 == 0 || x % (y % 10)) {
                    return false;
                }
            }
            return true;
        };
        vector<int> ans;
        for (int x = left; x <= right; ++x) {
            // 枚举 [left, right] 并将所有通过检验的数收集进答案
            if (check(x)) {
                ans.push_back(x);
            }
        }
        return ans;
    }
};
