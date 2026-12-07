// ============================================================================
// 43. 字符串相乘 - 方法一：数学乘法模拟
//
// 【题目描述】
// 给定两个以字符串形式表示的非负整数 num1 和 num2，返回 num1 和 num2 的乘积，它们的乘积也表示为字符串形式。
//
// 注意：不能使用任何内置的 BigInteger 库或直接将输入转换为整数。
//
// 示例 1:
//
// 输入: num1 = "2", num2 = "3"
// 输出: "6"
//
// 示例 2:
//
// 输入: num1 = "123", num2 = "456"
// 输出: "56088"
//
// 提示：
//
// - 1 <= num1.length, num2.length <= 200
//
// - num1 和 num2 只能由数字组成。
//
// - num1 和 num2 都不包含任何前导零，除了数字0本身。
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
//
// 【语言实现说明】
// Kotlin 实现先反转两串使低位在下标 0，再在乘法过程中动态扩容列表并实时向上进位。
// ============================================================================

class Solution {
    fun multiply(num1: String, num2: String): String {
        // 特判乘数为「0」直接返回，避免动态列表出现全零前导问题
        if (num1 == "0" || num2 == "0") return "0"

        // 反转两字符串使下标 0 对应个位，方便从低到高按需追加高位
        val chars_1 = num1.toCharArray().reversedArray()
        val chars_2 = num2.toCharArray().reversedArray()

        val result = mutableListOf<Int>()

        chars_1.forEachIndexed { i, c1 ->
            val multiplier_1 = c1 - '0'
            var over = 0
            var index = 0

            fun sum(product: Int = 0): Unit {
                while (index >= result.size) {
                    result.add(0)
                }
                // 将本位已有值、局部乘积与当前进位求和，实时保留余数并更新进位
                val value = product + over + result[index]
                result[index] = value % 10
                over = value / 10
                return
            }

            chars_2.forEachIndexed { j, c2 ->
                index = i + j
                val multiplier_2 = c2 - '0'
                sum(multiplier_1 * multiplier_2)
            }

            // 内层循环结束后若仍有未消化完的进位，继续向更高位推进
            while (over > 0) {
                index++
                sum()
            }
        }

        return result.reversed().joinToString("")
    }
}
