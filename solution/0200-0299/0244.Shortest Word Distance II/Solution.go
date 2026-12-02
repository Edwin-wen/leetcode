// ============================================================================
// 244. 最短单词距离 II - 方法一：哈希表 + 双指针归并
//
// 【算法思路】
// 构造函数中按序扫描 wordsDict，用哈希表 d 记录每个单词出现的所有下标列表；由于按索引递增顺序插入，每个单词对应的下标列表天然严格递增。
// 调用 shortest(word1, word2) 时，取出两个有序下标列表 a 和 b，使用双指针 i、j 类似归并排序的方式推进：每次计算 |a[i] - b[j]| 更新最小值，并将指向较小下标的指针右移一位以尝试缩小差值。
//
// 【图示推演】
// 以 wordsDict = [「practice」, 「makes」, 「perfect」, 「coding」, 「makes」] 为例：
//   构造哈希表：d[「makes」]=[1, 4], d[「coding」]=[3]
//   查询 shortest(「makes」, 「coding」)：
//     i=0 (a[0]=1), j=0 (b[0]=3): |1-3|=2 -> ans=2; a[0]<=b[0] => i++ (i=1)
//     i=1 (a[1]=4), j=0 (b[0]=3): |4-3|=1 -> ans=1; a[1]>b[0]  => j++ (结束)
//   返回 1
//
// 【复杂度分析】
// 时间复杂度：初始化 O(n * L)，单次查询 O(k1 + k2)，其中 k1、k2 为两词在字典中的出现次数。
// 空间复杂度：O(n * L)，哈希表存储全部单词及其下标列表。
// ============================================================================

type WordDistance struct {
	d map[string][]int
}

func Constructor(wordsDict []string) WordDistance {
	d := map[string][]int{}
	// 预处理每个单词出现的所有有序下标
	for i, w := range wordsDict {
		d[w] = append(d[w], i)
	}
	return WordDistance{d}
}

func (this *WordDistance) Shortest(word1 string, word2 string) int {
	a, b := this.d[word1], this.d[word2]
	ans := 0x3f3f3f3f
	i, j := 0, 0
	// 双指针同步推进两个下标切片
	for i < len(a) && j < len(b) {
		ans = min(ans, abs(a[i]-b[j]))
		// 移动较小值一侧的指针以期缩小两下标差
		if a[i] <= b[j] {
			i++
		} else {
			j++
		}
	}
	return ans
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}

/**
 * Your WordDistance object will be instantiated and called as such:
 * obj := Constructor(wordsDict);
 * param_1 := obj.Shortest(word1,word2);
 */