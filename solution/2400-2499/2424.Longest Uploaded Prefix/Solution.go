// ============================================================================
// 2424. 最长上传前缀 - 方法一：模拟
//
// 【题目描述】
// 给你一个 n 个视频的上传序列，每个视频编号为 1 到 n 之间的 不同 数字，你需要依次将这些视频上传到服务器。请你实现一个数据结构，在上传的过程中计算 最长上传前缀 。
//
// 如果 闭区间 1 到 i 之间的视频全部都已经被上传到服务器，那么我们称 i 是上传前缀。最长上传前缀指的是符合定义的 i 中的 最大值 。
//
// 请你实现 LUPrefix 类：
//
// - LUPrefix(int n) 初始化一个 n 个视频的流对象。
//
// - void upload(int video) 上传 video 到服务器。
//
// - int longest() 返回上述定义的 最长上传前缀 的长度。
//
// 示例 1：
//
// 输入：
// ["LUPrefix", "upload", "longest", "upload", "longest", "upload", "longest"]
// [[4], [3], [], [1], [], [2], []]
// 输出：
// [null, null, 0, null, 1, null, 3]
//
// 解释：
// LUPrefix server = new LUPrefix(4); // 初始化 4个视频的上传流
// server.upload(3); // 上传视频 3 。
// server.longest(); // 由于视频 1 还没有被上传，最长上传前缀是 0 。
// server.upload(1); // 上传视频 1 。
// server.longest(); // 前缀 [1] 是最长上传前缀，所以我们返回 1 。
// server.upload(2); // 上传视频 2 。
// server.longest(); // 前缀 [1,2,3] 是最长上传前缀，所以我们返回 3 。
//
// 提示：
//
// - 1 <= n <= 10^5
//
// - 1 <= video <= 10^5
//
// - video 中所有值 互不相同 。
//
// - upload 和 longest 总调用 次数至多不超过 2 * 10^5 次。
//
// - 至少会调用 longest 一次。
//
// 【算法思路】
// 维护当前最长上传前缀长度 r（初始为 0）以及已上传视频的集合 s。
// 每次调用 upload(video) 时将 video 加入集合 s，并检查 r+1 是否已在集合中；若存在则不断将 r 加 1，直到 r+1 尚未上传为止。
// 由于 r 单调递增且最多递增 n 次，均摊每次操作的时间复杂度为 O(1)，longest() 直接返回 r 即可。
//
// 【图示推演】
// 示例: n = 4, 依次执行 upload(3), upload(1), upload(2)
// 初始:      s = {}        r = 0
// upload(3): s = {3}       r+1=1 不在 s 中 -> r = 0
// upload(1): s = {1,3}     r+1=1 在 s 中 -> r = 1; r+1=2 不在 -> 停
// upload(2): s = {1,2,3}   r+1=2,3 均在 s 中 -> r = 3
//
// 【复杂度分析】
// - 时间复杂度：总体 O(n)，单次 upload 均摊 O(1)，longest 为 O(1)。其中 n 为视频总数。
// - 空间复杂度：O(n)，用于记录已上传的视频编号。
//
// 【语言实现说明】
// 本实现使用长度为 n+1 的布尔切片替代哈希集合记录已上传状态，并增加边界检查。
// ============================================================================

type LUPrefix struct {
	r int
	s []bool
}

func Constructor(n int) LUPrefix {
	// 初始化前缀长度 r 为 0 及长度为 n+1 的已上传标记数组
	return LUPrefix{0, make([]bool, n+1)}
}

func (this *LUPrefix) Upload(video int) {
	// 标记视频 video 已上传
	this.s[video] = true
	// 在合法范围内持续推进连续已上传的前缀右端点 r
	for this.r+1 < len(this.s) && this.s[this.r+1] {
		this.r++
	}
}

func (this *LUPrefix) Longest() int {
	return this.r
}

/**
 * Your LUPrefix object will be instantiated and called as such:
 * obj := Constructor(n);
 * obj.Upload(video);
 * param_2 := obj.Longest();
 */