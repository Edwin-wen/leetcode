# ============================================================================
# 157. 用 Read4 读取 N 个字符 - 方法一：模拟
#
# 【题目描述】
# 给你一个文件，并且该文件只能通过给定的 read4 方法来读取，请实现一个方法使其能够读取 n 个字符。
#
# read4 方法：
#
# API read4 可以从文件中读取 4 个连续的字符，并且将它们写入缓存数组 buf 中。
#
# 返回值为实际读取的字符个数。
#
# 注意 read4() 自身拥有文件指针，很类似于 C 语言中的 FILE *fp 。
#
# read4 的定义：
#
# 参数类型: char[] buf4
# 返回类型: int
#
# 注意: buf4[] 是目标缓存区不是源缓存区，read4 的返回结果将会复制到 buf4[] 当中。
#
# 下列是一些使用 read4 的例子：
#
# [图示见题面]
#
# File file("abcde"); // 文件名为 "abcde"， 初始文件指针 (fp) 指向 'a'
# char[] buf4 = new char[4]; // 创建一个缓存区使其能容纳足够的字符
# read4(buf4); // read4 返回 4。现在 buf4 = "abcd"，fp 指向 'e'
# read4(buf4); // read4 返回 1。现在 buf4 = "e"，fp 指向文件末尾
# read4(buf4); // read4 返回 0。现在 buf = ""，fp 指向文件末尾
#
# read 方法：
#
# 通过使用 read4 方法，实现 read 方法。该方法可以从文件中读取 n 个字符并将其存储到缓存数组 buf 中。您 不能 直接操作文件。
#
# 返回值为实际读取的字符。
#
# read 的定义：
#
# 参数类型: char[] buf, int n
# 返回类型: int
#
# 注意: buf[] 是目标缓存区不是源缓存区，你需要将结果写入 buf[] 中。
#
# 示例 1：
#
# 输入： file = "abc", n = 4
# 输出： 3
# 解释： 当执行你的 read 方法后，buf 需要包含 "abc"。 文件一共 3 个字符，因此返回 3。 注意 "abc" 是文件的内容，不是 buf 的内容，buf 是你需要写入结果的目标缓存区。
#
# 示例 2：
#
# 输入： file = "abcde", n = 5
# 输出： 5
# 解释： 当执行你的 read 方法后，buf 需要包含 "abcde"。文件共 5 个字符，因此返回 5。
#
# 示例 3:
#
# 输入： file = "abcdABCD1234", n = 12
# 输出： 12
# 解释： 当执行你的 read 方法后，buf 需要包含 "abcdABCD1234"。文件一共 12 个字符，因此返回 12。
#
# 示例 4:
#
# 输入： file = "leetcode", n = 5
# 输出： 5
# 解释： 当执行你的 read 方法后，buf 需要包含 "leetc"。文件中一共 5 个字符，因此返回 5。
#
# 提示：
#
# - 你 不能 直接操作该文件，文件只能通过 read4 获取而 不能 通过 read。
#
# - read 函数只在每个测试用例调用一次。
#
# - 你可以假定目标缓存数组 buf 保证有足够的空间存下 n 个字符。
#
# 【算法思路】
# read 方法仅被调用一次，因此无需在调用间保留未消费的残留缓冲区。
# 准备长度为 4 的临时数组 buf4 与已写入计数 i：
# 每次调用 read4(buf4) 读取最多 4 个字符，返回值 v 为实际读到的字符数；
# 依次将 buf4[0..v-1] 拷贝到目标 buf[i]，一旦 i 达到 n 立即返回 n；
# 若某次 read4 返回 v < 4，说明已抵达文件末尾（EOF），循环终止并返回实际读取的字符数 i。
#
# 【图示推演】
# 以 file = 「abcde」, n = 4 为例：
# 初始: i=0, v=5 (>=4)
# 第1轮: v = read4(buf4) = 4, buf4 = 「abcd」
#        逐个拷入 buf[0..3] -> i 增至 4 == n -> 直接返回 4
# 若 n = 7：第1轮后 i=4；第2轮 v = read4(buf4) = 1 (<4) -> 拷入 'e' 后 i=5, 退出循环返回 5
#
# 【复杂度分析】
# 时间复杂度：O(n)，最多执行 ceil(n / 4) 次 read4 调用与 n 次字符拷贝。
# 空间复杂度：O(1)，仅使用固定长度为 4 的临时缓冲区 buf4。
# ============================================================================

"""
The read4 API is already defined for you.

    @param buf4, a list of characters
    @return an integer
    def read4(buf4):

# Below is an example of how the read4 API can be called.
file = File("abcdefghijk") # File is "abcdefghijk", initially file pointer (fp) points to 'a'
buf4 = [' '] * 4 # Create buffer with enough space to store characters
read4(buf4) # read4 returns 4. Now buf = ['a','b','c','d'], fp points to 'e'
read4(buf4) # read4 returns 4. Now buf = ['e','f','g','h'], fp points to 'i'
read4(buf4) # read4 returns 3. Now buf = ['i','j','k',...], fp points to end of file
"""


class Solution:
    def read(self, buf, n):
        """
        :type buf: Destination buffer (list[str])
        :type n: Number of characters to read (int)
        :rtype: The number of actual characters read (int)
        """
        i = 0
        buf4 = [0] * 4
        # 用 v = 5 启动循环；一旦 read4 返回不足 4 个字符即表示读至文件末尾
        v = 5
        while v >= 4:
            # 批量读取最多 4 个字符到缓冲 buf4
            v = read4(buf4)
            for j in range(v):
                buf[i] = buf4[j]
                i += 1
                # 一旦累计写入达到 n 个字符立即返回
                if i >= n:
                    return n
        return i
