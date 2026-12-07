// ============================================================================
// 158. 用 Read4 读取 N 个字符 II - 多次调用 - 方法一：模拟（持久化内部缓冲）
//
// 【题目描述】
// 给你一个文件 file ，并且该文件只能通过给定的 read4 方法来读取，请实现一个方法使其能够使 read 读取 n 个字符。注意：你的 read 方法可能会被调用多次。
//
// read4 的定义：
//
// read4 API 从文件中读取 4 个连续的字符，然后将这些字符写入缓冲区数组 buf4 。
//
// 返回值是读取的实际字符数。
//
// 请注意，read4() 有其自己的文件指针，类似于 C 中的 FILE * fp 。
//
// 参数类型: char[] buf4
// 返回类型: int
//
// 注意: buf4[] 是目标缓存区不是源缓存区，read4 的返回结果将会复制到 buf4[] 当中。
//
// 下列是一些使用 read4 的例子：
//
// [图示见题面]
//
// File file("abcde"); // 文件名为 "abcde"， 初始文件指针 (fp) 指向 'a'
// char[] buf4 = new char[4]; // 创建一个缓存区使其能容纳足够的字符
// read4(buf4); // read4 返回 4。现在 buf4 = "abcd"，fp 指向 'e'
// read4(buf4); // read4 返回 1。现在 buf4 = "e"，fp 指向文件末尾
// read4(buf4); // read4 返回 0。现在 buf4 = ""，fp 指向文件末尾
//
// read 方法：
//
// 通过使用 read4 方法，实现 read 方法。该方法可以从文件中读取 n 个字符并将其存储到缓存数组 buf 中。您 不能 直接操作 file 。
//
// 返回值为实际读取的字符。
//
// read 的定义：
//
// 参数类型: char[] buf, int n
// 返回类型: int
//
// 注意: buf[] 是目标缓存区不是源缓存区，你需要将结果写入 buf[] 中。
//
// 注意：
//
// - 你 不能 直接操作该文件，文件只能通过 read4 获取而 不能 通过 read。
//
// - read 函数可以被调用 多次。
//
// - 请记得 重置 在 Solution 中声明的类变量（静态变量），因为类变量会 在多个测试用例中保持不变，影响判题准确。请 查阅 这里。
//
// - 你可以假定目标缓存数组 buf 保证有足够的空间存下 n 个字符。
//
// - 保证在一个给定测试用例中，read 函数使用的是同一个 buf。
//
// 示例 1：
//
// 输入： file = "abc"， queries = [1,2,1]
// 输出：[1,2,0]
// 解释：测试用例表示以下场景:
// File file("abc");
// Solution sol;
// sol.read (buf, 1); // 调用 read 方法后，buf 应该包含 “a”。我们从文件中总共读取了 1 个字符，所以返回 1。
// sol.read (buf, 2); // 现在 buf 应该包含 "bc"。我们从文件中总共读取了 2 个字符，所以返回 2。
// sol.read (buf, 1); // 我们已经到达文件的末尾，不能读取更多的字符。所以返回 0。
// 假设已经分配了 buf ，并保证有足够的空间存储文件中的所有字符。
//
// 示例 2：
//
// 输入：file = "abc"， queries = [4,1]
// 输出：[3,0]
// 解释：测试用例表示以下场景:
// File file("abc");
// Solution sol;
// sol.read (buf, 4); // 调用 read 方法后，buf 应该包含 “abc”。我们从文件中总共读取了 3 个字符，所以返回 3。
// sol.read (buf, 1); // 我们已经到达文件的末尾，不能读取更多的字符。所以返回 0。
//
// 提示：
//
// - 1 <= file.length <= 500
//
// - file 由英语字母和数字组成
//
// - 1 <= queries.length <= 10
//
// - 1 <= queries[i] <= 500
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