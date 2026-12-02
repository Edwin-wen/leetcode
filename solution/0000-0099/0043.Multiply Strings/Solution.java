// clang-format off
// ============================================================================
// 43. 字符串相乘 - 方法一：数学乘法模拟
//
// 【算法思路】
// 长度为 m 与 n 的两个非负整数相乘，乘积位数至多为 m + n（最小值 10^(m-1)*10^(n-1) 占 m+n-1 位，最大值小于 10^(m+n)）。
// 模拟竖式乘法：num1[i] 与 num2[j] 的乘积贡献到结果数组 arr[i + j + 1]（进位则向 arr[i + j] 传递）。先按位累加后再从低位到高位统一进位，最后跳过可能存在的首位前导零。
//
// 【图示推演】
// 以 num1 = 「123」, num2 = 「456」 为例（m = 3, n = 3，开辟长度 6 的数组 arr）：
// 按下标 i + j + 1 累加局部积：arr = [0, 4, 13, 28, 27, 18]
// 从右向左统一进位：18 -> 8(进1), 28 -> 8(进2), 30 -> 0(进3), 16 -> 6(进1), 5 -> 5
// 进位后 arr = [0, 5, 6, 0, 8, 8]，去掉首位前导 0，拼接得 「56088」
//
// 【复杂度分析】
// 时间复杂度 O(mn)：双层循环遍历两字符串各位并完成进位整理与拼接。
// 空间复杂度 O(m + n)：使用长度为 m + n 的数组暂存中间各位数字。
// ============================================================================
// clang-format on

class Solution {
    public String multiply(String num1, String num2) {
        // 若任一数字为「0」，直接返回「0」
        if ("0".equals(num1) || "0".equals(num2)) {
            return "0";
        }
        int m = num1.length(), n = num2.length();
        int[] arr = new int[m + n];
        for (int i = m - 1; i >= 0; --i) {
            int a = num1.charAt(i) - '0';
            for (int j = n - 1; j >= 0; --j) {
                int b = num2.charAt(j) - '0';
                // 按数位位置关系将 a * b 先累加至 arr[i + j + 1]，统一延后处理进位
                arr[i + j + 1] += a * b;
            }
        }
        for (int i = arr.length - 1; i > 0; --i) {
            // 自低位向高位把十位以上进位加到前一位并取模保留个位
            arr[i - 1] += arr[i] / 10;
            arr[i] %= 10;
        }
        // 若最高位 arr[0] 为 0 则从下标 1 开始拼接，去掉前导零
        int i = arr[0] == 0 ? 1 : 0;
        StringBuilder ans = new StringBuilder();
        for (; i < arr.length; ++i) {
            ans.append(arr[i]);
        }
        return ans.toString();
    }
}