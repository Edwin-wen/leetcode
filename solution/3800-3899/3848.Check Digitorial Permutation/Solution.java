// clang-format off
// ============================================================================
// 3848. 阶数数字排列 - 方法一：模拟
// 【算法思路】
// 无论 n 的数位如何重排，其各位数字的阶乘之和 x 是固定不变的。
// 因此先预处理 0~9 的阶乘并求出 n 的各位阶乘和 x，再将 x 与 n 的十进制字符串分别排序比较；若多重集相同，则 x 本身即为合法（无前导零）的阶数数字排列。
// 【图示推演】
// 示例 1：n = 145
//   各位阶乘和 x = 1! + 4! + 5! = 1 + 24 + 120 = 145
//   sorted(「145」) == sorted(「145」) ==> true
// 示例 2：n = 10
//   各位阶乘和 x = 1! + 0! = 2，sorted(「2」) != sorted(「10」) ==> false
// 【复杂度分析】
// 时间复杂度：O(log n)，数字位数为 O(log n)；空间复杂度：O(d)，d = 10 为阶乘表大小。
// ============================================================================
// clang-format on

class Solution {
    private static final int[] f = new int[10];

    static {
        f[0] = 1;
        // 静态块预处理 0~9 的阶乘
        for (int i = 1; i < 10; i++) {
            f[i] = f[i - 1] * i;
        }
    }

    public boolean isDigitorialPermutation(int n) {
        int x = 0;
        int y = n;

        while (y > 0) {
            // 累加 n 各位数字的阶乘和
            x += f[y % 10];
            y /= 10;
        }

        char[] a = String.valueOf(x).toCharArray();
        char[] b = String.valueOf(n).toCharArray();

        // 排序字符数组以比较数位多重集
        Arrays.sort(a);
        Arrays.sort(b);

        // 若数位多重集相同则返回 true
        return Arrays.equals(a, b);
    }
}
