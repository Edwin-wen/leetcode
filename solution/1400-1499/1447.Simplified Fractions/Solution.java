// clang-format off
// ============================================================================
// 1447. 最简分数 - 方法一：枚举分子分母 + 最大公约数
// 【算法思路】
// 由于 n <= 100，直接双重循环枚举所有满足 1 <= i < j <= n 的真分数 i/j。
// 通过欧几里得算法计算 gcd(i, j)，当且仅当 gcd(i, j) == 1 时该分数为最简分数，将其格式化为字符串加入答案。
// 【图示推演】
// n = 4:
// i=1: j=2(gcd=1 -> 1/2), j=3(gcd=1 -> 1/3), j=4(gcd=1 -> 1/4)
// i=2: j=3(gcd=1 -> 2/3), j=4(gcd=2 -> 跳过)
// i=3: j=4(gcd=1 -> 3/4) -> 共 5 个最简分数
// 【复杂度分析】
// 时间复杂度 O(n^2 log n)，空间复杂度 O(log n)（递归栈，不计返回值）。
// ============================================================================
// clang-format on

class Solution {
    public List<String> simplifiedFractions(int n) {
        List<String> ans = new ArrayList<>();
        for (int i = 1; i < n; ++i) {
            for (int j = i + 1; j < n + 1; ++j) {
                // 判断分子分母是否互质
                if (gcd(i, j) == 1) {
                    // 将最简分数字符串加入结果列表
                    ans.add(i + "/" + j);
                }
            }
        }
        return ans;
    }

    private int gcd(int a, int b) {
        // 欧几里得算法求最大公约数
        return b > 0 ? gcd(b, a % b) : a;
    }
}