// ============================================================================
// 1865. 找出和为指定值的下标对 - 方法一：哈希表维护 nums2 频次
//
// 【算法思路】
// 1. 注意到 nums1 长度 <= 1000 而 nums2 长度 <= 10^5，因此用哈希表 cnt 维护较长数组 nums2 中各元素的出现频次。
// 2. add(index, val)：先将原值 nums2[index] 在 cnt 中的频次减 1，再更新 nums2[index] += val，最后将新值的频次加 1。
// 3. count(tot)：遍历较短的 nums1，累加 cnt[tot - x] 即为所有满足 nums1[i] + nums2[j] == tot 的下标对数目。
//
// 【图示推演】
// 以 nums1 = [1, 1, 2, 2, 2, 3], nums2 = [1, 4, 5, 2, 5, 4] 为例：
//   初始化：cnt = {1:1, 2:1, 4:2, 5:2}
//   count(7): 枚举 nums1 -> 1(cnt[6]=0)*2 + 2(cnt[5]=2)*3 + 3(cnt[4]=2)*1 = 8
//   add(3, 2): nums2[3] 从 2 变为 4 -> cnt[2]--, cnt[4]++ -> cnt={1:1, 2:0, 4:3, 5:2}
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(m)，add O(1)，count O(n)，其中 n = |nums1| <= 1000，m = |nums2|。
// - 空间复杂度：O(m)，哈希表存储 nums2 的元素频次。
// ============================================================================

type FindSumPairs struct {
	nums1 []int
	nums2 []int
	cnt   map[int]int
}

func Constructor(nums1 []int, nums2 []int) FindSumPairs {
	cnt := map[int]int{}
	for _, x := range nums2 {
		// 初始化统计 nums2 频次
		cnt[x]++
	}
	return FindSumPairs{nums1, nums2, cnt}
}

func (this *FindSumPairs) Add(index int, val int) {
	// 先减旧值频次，更新后加新值频次
	this.cnt[this.nums2[index]]--
	this.nums2[index] += val
	this.cnt[this.nums2[index]]++
}

func (this *FindSumPairs) Count(tot int) (ans int) {
	for _, x := range this.nums1 {
		// 枚举 nums1 累加补数频次
		ans += this.cnt[tot-x]
	}
	return
}

/**
 * Your FindSumPairs object will be instantiated and called as such:
 * obj := Constructor(nums1, nums2);
 * obj.Add(index,val);
 * param_2 := obj.Count(tot);
 */
