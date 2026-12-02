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

/**
 * The read4 API is already defined for you.
 *
 *     read4 := func(buf4 []byte) int
 *
 * // Below is an example of how the read4 API can be called.
 * file := File("abcdefghijk") // File is "abcdefghijk", initially file pointer (fp) points to 'a'
 * buf4 := make([]byte, 4) // Create buffer with enough space to store characters
 * read4(buf4) // read4 returns 4. Now buf = ['a','b','c','d'], fp points to 'e'
 * read4(buf4) // read4 returns 4. Now buf = ['e','f','g','h'], fp points to 'i'
 * read4(buf4) // read4 returns 3. Now buf = ['i','j','k',...], fp points to end of file
 */

var solution = func(read4 func([]byte) int) func([]byte, int) int {
	// 通过闭包捕获 buf4、i、size，使缓冲区状态在多次调用间持久化保留
	buf4 := make([]byte, 4)
	i, size := 0, 0
	// implement read below.
	return func(buf []byte, n int) int {
		j := 0
		for j < n {
			// 内部缓冲耗尽时拉取下一批最多 4 字节，遇 EOF（size==0）则退出
			if i == size {
				size = read4(buf4)
				i = 0
				if size == 0 {
					break
				}
			}
			// 先消费上次残留或刚拉取的缓冲字符，避免丢失多余预读字符
			for j < n && i < size {
				buf[j] = buf4[i]
				i, j = i+1, j+1
			}
		}
		return j
	}
}