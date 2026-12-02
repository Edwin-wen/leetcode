// ============================================================================
// 1850. 邻位交换的最小次数 - 方法一：求 k 次下一个排列 + 逆序对计数
//
// 【算法思路】
// 1. 对原字符串 num 连续执行 k 次「下一个字典序排列（next_permutation）」，得到第 k 个最小妙数 s。
// 2. 记录原串 num 中每个数字 0~9 出现的下标列表 d；随后遍历目标串 s，对相同数字按出现顺序贪心分配原串中对应的下标，得到目标位置映射数组 arr。
// 3. 将原串通过相邻交换变为目标串 s 的最少交换次数，等价于映射数组 arr 的逆序对总数（双重循环统计 arr[j] > arr[i] 且 j < i 的对数）。
//
// 【图示推演】
// 以 num = 「11112」, k = 4 为例：
//   4 次 next_permutation 后 s = 「21111」
//   原串下标：d[1] = [0, 1, 2, 3], d[2] = [4]
//   贪心映射 s -> arr = [4, 0, 1, 2, 3]
//   逆序对：(4,0), (4,1), (4,2), (4,3) 共 4 对 -> 返回 4
//
// 【复杂度分析】
// - 时间复杂度：O(n * (k + n))，求 k 次下一个排列需 O(nk)，双重循环统计逆序对需 O(n^2)。
// - 空间复杂度：O(n)，存储目标串 s、下标列表 d 与映射数组 arr。
// ============================================================================

func getMinSwaps(num string, k int) (ans int) {
	s := []byte(num)
	for ; k > 0; k-- {
		// 执行 k 次下一个排列得到目标串 s
		nextPermutation(s)
	}
	d := [10][]int{}
	for i, c := range num {
		j := int(c - '0')
		// 按数字 0~9 分桶记录原串下标
		d[j] = append(d[j], i)
	}
	idx := [10]int{}
	n := len(s)
	arr := make([]int, n)
	for i, c := range s {
		j := int(c - '0')
		// 贪心映射目标串每个字符对应的原串下标
		arr[i] = d[j][idx[j]]
		idx[j]++
	}
	for i := 0; i < n; i++ {
		for j := 0; j < i; j++ {
			// 统计逆序对数量即最少邻位交换次数
			if arr[j] > arr[i] {
				ans++
			}
		}
	}
	return
}

func nextPermutation(nums []byte) bool {
	n := len(nums)
	i := n - 2
	for i >= 0 && nums[i] >= nums[i+1] {
		i--
	}
	if i < 0 {
		return false
	}
	j := n - 1
	for j >= 0 && nums[j] <= nums[i] {
		j--
	}
	nums[i], nums[j] = nums[j], nums[i]
	for i, j = i+1, n-1; i < j; i, j = i+1, j-1 {
		nums[i], nums[j] = nums[j], nums[i]
	}
	return true
}