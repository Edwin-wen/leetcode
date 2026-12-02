// ============================================================================
// 2424. 最长上传前缀 - 方法一：模拟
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