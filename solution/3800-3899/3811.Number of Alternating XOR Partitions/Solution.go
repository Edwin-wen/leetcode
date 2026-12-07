// ============================================================================
// 3811. 交替按位异或分割的数目 - 方法一：递推
// 【算法思路】
// 利用前缀异或 pre，任意子数组 [l, r] 的异或等于 pre[r] ^ pre[l - 1]，因此要求当前块异或为 target 等价于查找历史前缀异或为 pre ^ target 的合法分割数。
// 维护两个哈希表 cnt1[x] 与 cnt2[x]，分别表示前缀异或为 x 且最后一块异或为 target1 或 target2 的方案数；初始设 cnt2[0] = 1 表示空前缀之后第一块必须为 target1。
// 遍历每个元素更新 pre 后，由 cnt2[pre ^ target1] 得到本块为 target1 的方案数 a，由 cnt1[pre ^ target2] 得到本块为 target2 的方案数 b，并同步更新 ans 与两个哈希表。
// 【图示推演】
// 示例：nums = [2, 3, 1, 4], target1 = 1, target2 = 5，初始 cnt2[0] = 1
//   x=2: pre=2 -> a=cnt2[2^1=3]=0, b=cnt1[2^5=7]=0 -> ans=0
//   x=3: pre=1 -> a=cnt2[1^1=0]=1, b=cnt1[1^5=4]=0 -> ans=1, cnt1[1]+=1
//   x=1: pre=0 -> a=cnt2[0^1=1]=0, b=cnt1[0^5=5]=0 -> ans=0
//   x=4: pre=4 -> a=cnt2[4^1=5]=0, b=cnt1[4^5=1]=1 -> ans=1, cnt2[4]+=1
// 遍历结束，以末尾元素收尾的有效交替分割方案数 ans = 1
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================

func alternatingXOR(nums []int, target1 int, target2 int) int {
	mod := 1_000_000_007
	cnt1 := make(map[int]int)
	cnt2 := make(map[int]int)
	// 置空前缀计数 cnt2[0] = 1，保证第一块以 target1 起始
	cnt2[0] = 1

	pre := 0
	ans := 0

	for _, x := range nums {
		// 递推更新前缀异或 pre
		pre ^= x
		// 由对侧哈希表 cnt2 推出本块为 target1 的合法方案数 a
		a := cnt2[pre^target1]
		// 由对侧哈希表 cnt1 推出本块为 target2 的合法方案数 b
		b := cnt1[pre^target2]
		// 记录以当前元素结尾的有效分割总数
		ans = (a + b) % mod
		cnt1[pre] = (cnt1[pre] + a) % mod
		cnt2[pre] = (cnt2[pre] + b) % mod
	}

	return ans
}
