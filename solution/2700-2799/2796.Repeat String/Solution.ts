// ============================================================================
// 2796. 重复字符串 - 方法一：数组填充拼接
//
// 【题目描述】
// 编写代码实现字符串方法 string.replicate(x) ，它将返回重复的字符串 x 次。
//
// 请尝试在不使用内置方法 string.repeat 的情况下实现它。
//
// 示例 1：
//
// 输入：str = "hello", times = 2
// 输出："hellohello"
// 解释："hello" 被重复了 2 次
//
// 示例 2：
//
// 输入：str = "code", times = 3
// 输出：codecodecode"
// 解释： "code" 被重复了 3 次
//
// 示例 3：
//
// 输入：str = "js", times = 1
// 输出："js"
// 解释："js" 被重复了 1 次
//
// 提示：
//
// - 1 <= times <= 10^5
//
// - 1 <= str.length <= 1000
//
// 进阶：为了简化分析，让我们假设连接字符串是一个常数时间操作 O(1)。考虑到这个假设，您能编写时间复杂度为 O(log n) 的算法吗？
//
// 【算法思路】
// 在 String.prototype 上扩展 replicate(times) 方法。
// 创建一个长度为 times 的数组，用当前字符串 this 填充所有元素，再调用 join('') 一次性拼接成最终字符串。
// 相比循环累加拼接，数组填充后 join 避免了多次创建中间字符串。
//
// 【图示推演】
// str = 「code」, times = 3
// Array(3)              -> [empty x 3]
// .fill(「code」)       -> [「code」, 「code」, 「code」]
// .join('')             -> 「codecodecode」
//
// 【复杂度分析】
// 时间复杂度 O(times * m)，空间复杂度 O(times * m)，其中 m 为原字符串长度。
// ============================================================================

declare global {
    interface String {
        // 在全局 String 接口上声明 replicate 方法签名
        replicate(times: number): string;
    }
}

String.prototype.replicate = function (times: number) {
    // 构造长度为 times 且全为当前字符串的数组并一次性拼接
    return new Array(times).fill(this).join('');
};
