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

public class Solution {
    public string Multiply(string num1, string num2) {
        // 任一乘数为「0」时直接返回「0」，简化前导零去除逻辑
        if (num1 == "0" || num2 == "0") {
            return "0";
        }

        int m = num1.Length;
        int n = num2.Length;
        int[] arr = new int[m + n];

        for (int i = m - 1; i >= 0; i--) {
            int a = num1[i] - '0';
            for (int j = n - 1; j >= 0; j--) {
                int b = num2[j] - '0';
                // 按竖式对齐规则把当前乘积累加到下标 i + j + 1
                arr[i + j + 1] += a * b;
            }
        }

        for (int i = arr.Length - 1; i > 0; i--) {
            // 从数组尾部（最低位）向头部统一向前传递进位
            arr[i - 1] += arr[i] / 10;
            arr[i] %= 10;
        }

        int index = 0;
        // 跳过高位的 0 后将剩余数位依次拼成字符串
        while (index < arr.Length && arr[index] == 0) {
            index++;
        }

        StringBuilder ans = new StringBuilder();
        for (; index < arr.Length; index++) {
            ans.Append(arr[index]);
        }

        return ans.ToString();
    }
}
