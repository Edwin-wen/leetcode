// clang-format off
// ============================================================================
// 3032. 统计各位数字都不同的数字个数 II - 方法二：枚举
//
// 【算法思路】
// 由于题目数据范围较小（1 <= a <= b <= 1000），可以直接枚举闭区间 [a, b] 内的每个整数。
// 对每个整数拆解其各位数字（或转为字符串），使用布尔数组或集合检测是否存在重复数字，
// 若各位数字均互不相同则将结果加一。
//
// 【图示推演】
// 以 a = 9, b = 12 为例：
//   9  -> {9}    无重复 -> 计数 +1
//   10 -> {1, 0} 无重复 -> 计数 +1
//   11 -> 1 重复        -> 跳过
//   12 -> {1, 2} 无重复 -> 计数 +1
// 最终返回 3。
//
// 【复杂度分析】
// 时间复杂度：O((b - a + 1) * log b)，每个数字最多检查 O(log b) 个数位。
// 空间复杂度：O(1)，仅使用固定大小（最多 10）的标记数组或集合。
// ============================================================================
// clang-format on

class Solution {
    public int numberCount(int a, int b) {
        int res = 0;
        // 枚举区间 [a, b] 内所有整数并统计合法个数
        for (int i = a; i <= b; ++i) {
            if (isValid(i)) {
                ++res;
            }
        }
        return res;
    }
    private boolean isValid(int n) {
        // 记录 0~9 各数字是否已出现
        boolean[] present = new boolean[10];
        Arrays.fill(present, false);
        while (n > 0) {
            int dig = n % 10;
            // 若当前数位重复出现则非法
            if (present[dig]) {
                return false;
            }
            present[dig] = true;
            n /= 10;
        }
        return true;
    }
}
