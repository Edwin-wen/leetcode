# ============================================================================
# 157. 用 Read4 读取 N 个字符 - 方法一：模拟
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
