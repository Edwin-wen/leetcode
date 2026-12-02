// clang-format off
// ============================================================================
// 158. 用 Read4 读取 N 个字符 II - 多次调用 - 方法一：模拟（持久化内部缓冲）
//
// 【算法思路】
// 与 157 题不同，read 可能被连续调用多次；上一次 read4 读进 buf4 但未消费完的字符不能丢弃。
// 因此将 buf4（4 字符缓冲）、i（当前待读指针）和 size（buf4 中有效字符数）作为持久化状态：
// 1. 每次写入目标是凑满 j == n 个字符；
// 2. 当内部缓冲耗尽（i == size）时，再调用 read4(buf4) 补充数据并重置 i = 0；若 size == 0 则文件已结束，跳出；
// 3. 优先消费 buf4[i..size) 中剩余字符写入 buf[j]，直至达到 n 或当前缓冲用尽。
//
// 【图示推演】
// 以 file = 「abcde」, 依次调用 read(buf, 1), read(buf, 2) 为例：
// 第1次 read(1): i==size(0) -> read4 得 「abcd」, size=4, i=0 -> 写入 'a', i=1, 返回 1
// 第2次 read(2): i(1) < size(4)，不调用 read4 -> 直接消费 buf4[1..2] = 「bc」, i=3, 返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次调用拷贝至多 n 个字符，文件指针全程只前进一次。
// 空间复杂度：O(1)，持久化缓冲区 buf4 大小固定为 4。
// ============================================================================
// clang-format on

/**
 * The read4 API is defined in the parent class Reader4.
 *     int read4(char *buf4);
 */

class Solution {
public:
    /**
     * @param buf Destination buffer
     * @param n   Number of characters to read
     * @return    The number of actual characters read
     */
    int read(char* buf, int n) {
        int j = 0;
        while (j < n) {
            // 只有当上次缓存的字符全部消费完毕（i == size）时，才再次调用 read4 补充
            if (i == size) {
                size = read4(buf4);
                i = 0;
                // read4 返回 0 表示文件已经读到尽头，无法继续读取
                if (size == 0) break;
            }
            // 优先把当前 buf4 残留字符逐个写入目标 buf，直到写满 n 或缓冲清空
            while (j < n && i < size) buf[j++] = buf4[i++];
        }
        return j;
    }

private:
    char* buf4 = new char[4];
    int i = 0;
    int size = 0;
};