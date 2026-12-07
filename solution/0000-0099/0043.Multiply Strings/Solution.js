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
// JS 实现从低位到高位逆序存储到 result[i + j]，再用 reduce 统一处理进位，最后截去末尾多余的 0 并翻转拼接。
// ============================================================================

/**
 * @param {string} num1
 * @param {string} num2
 * @return {string}
 */
var multiply = function (num1, num2) {
    // 任一乘数为「0」直接返回「0」，防止后续裁剪前导零得到空串
    if (num1 === '0' || num2 === '0') return '0';

    const result = Array(num1.length + num2.length).fill(0);
    const code_0 = '0'.charCodeAt(0);

    const num1_len = num1.length;
    const num2_len = num2.length;

    for (let i = 0; i < num1_len; ++i) {
        const multiplier_1 = num1.charCodeAt(num1_len - i - 1) - code_0;
        for (let j = 0; j < num2_len; ++j) {
            const multiplier_2 = num2.charCodeAt(num2_len - j - 1) - code_0;
            // 按低位在前的逆序下标 i + j 累加各位局部乘积
            result[i + j] += multiplier_1 * multiplier_2;
        }
    }

    result.reduce((carry, value, index) => {
        // 利用 reduce 从低位到高位逐位加上进位 carry 并模 10 归一
        const sum = carry + value;
        result[index] = sum % 10;
        return (sum / 10) | 0;
    }, 0);

    return result
        // 截去高位的无效 0 后反转数组并拼接为最终字符串
        .slice(0, result.findLastIndex(d => d !== 0) + 1)
        .reverse()
        .join('');
};
