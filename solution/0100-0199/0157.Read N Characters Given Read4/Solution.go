// ============================================================================
// 157. 用 Read4 读取 N 个字符 - 方法一：模拟
//
// 【算法思路】
// read 方法仅被调用一次，因此无需在调用间保留未消费的残留缓冲区。
// 准备长度为 4 的临时数组 buf4 与已写入计数 i：
// 每次调用 read4(buf4) 读取最多 4 个字符，返回值 v 为实际读到的字符数；
// 依次将 buf4[0..v-1] 拷贝到目标 buf[i]，一旦 i 达到 n 立即返回 n；
// 若某次 read4 返回 v < 4，说明已抵达文件末尾（EOF），循环终止并返回实际读取的字符数 i。
//
// 【图示推演】
// 以 file = 「abcde」, n = 4 为例：
// 初始: i=0, v=5 (>=4)
// 第1轮: v = read4(buf4) = 4, buf4 = 「abcd」
//        逐个拷入 buf[0..3] -> i 增至 4 == n -> 直接返回 4
// 若 n = 7：第1轮后 i=4；第2轮 v = read4(buf4) = 1 (<4) -> 拷入 'e' 后 i=5, 退出循环返回 5
//
// 【复杂度分析】
// 时间复杂度：O(n)，最多执行 ceil(n / 4) 次 read4 调用与 n 次字符拷贝。
// 空间复杂度：O(1)，仅使用固定长度为 4 的临时缓冲区 buf4。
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
	// implement read below.
	return func(buf []byte, n int) int {
		buf4 := make([]byte, 4)
		// v 初值设为 5 以驱动首轮读取，当某次返回 v < 4 说明已到文件尾
		i, v := 0, 5
		for v >= 4 {
			// 通过 read4 读入最多 4 个字节
			v = read4(buf4)
			for j := 0; j < v; j++ {
				buf[i] = buf4[j]
				i++
				// 达到请求的 n 个字符后立刻提前返回
				if i >= n {
					return n
				}
			}
		}
		return i
	}
}