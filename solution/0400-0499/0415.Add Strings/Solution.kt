// ============================================================================
// 415. 字符串相加 - 方法一：双指针模拟竖式加法
//
// 【算法思路】
// 使用双指针 i、j 分别指向 num1 和 num2 的最末位（最低位），并用变量 c 记录进位。
// 每轮取对应位数字（指针越界则视作 0）与进位 c 相加，将和的个位 (c % 10) 追加到结果尾部，十位 (c / 10) 作为新的进位，直到两串均走完且进位归零。
// 由于结果是按从低位到高位的顺序收集的，最后整体反转即得答案（部分语言文件额外附带了大数减法 subStrings）。
//
// 【图示推演】
// 以 num1 = 「456」, num2 = 「77」为例：
//   i=2(6), j=1(7), c=0 -> sum=13 -> 写「3」, c=1
//   i=1(5), j=0(7), c=1 -> sum=13 -> 写「3」, c=1
//   i=0(4), j=-1(0), c=1 -> sum=5 -> 写「5」, c=0
//   倒序缓冲 [3, 3, 5] 反转后得到「533」
//
// 【复杂度分析】
// 时间复杂度：O(max(m, n))，m 和 n 分别为两字符串长度。
// 空间复杂度：O(1) 辅助空间（或 O(max(m, n)) 用于存放返回字符串缓冲）。
//
// 【语言实现说明】
// Kotlin 版本仅实现 addStrings，指针 i、j 初始化为字符串长度并在取值时前置递减（--i、--j）。
// ============================================================================

class Solution {
    fun addStrings(num1: String, num2: String): String {
        val result = mutableListOf<Int>()

        val chars_1 = num1.toCharArray()
        val chars_2 = num2.toCharArray()
        var over = 0
        var i = num1.length
        var j = num2.length

        // 循环条件覆盖两串剩余长度及进位 over
        while (i > 0 || j > 0 || over > 0) {
            // 利用前置递减取出当前最低未处理位，越界补 0
            val a = if (i > 0) chars_1[--i] - '0' else 0
            val b = if (j > 0) chars_2[--j] - '0' else 0
            val sum = a + b + over
            over = sum / 10
            result.add(sum % 10)
        }

        // 将低位优先收集的结果反转拼接为字符串
        return result.reversed().joinToString("")
    }
}
