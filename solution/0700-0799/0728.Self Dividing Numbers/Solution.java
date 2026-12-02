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
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> ans = new ArrayList<>();
        // 遍历闭区间 [left, right] 内的每个候选整数
        for (int x = left; x <= right; ++x) {
            if (check(x)) {
                ans.add(x);
            }
        }
        return ans;
    }

    private boolean check(int x) {
        // 通过临时变量 y 逐位取余检查 x 的每一位
        for (int y = x; y > 0; y /= 10) {
            // 若某位为 0（避免除零）或无法整除 x，则判定为非自除数
            if (y % 10 == 0 || x % (y % 10) != 0) {
                return false;
            }
        }
        return true;
    }
}
