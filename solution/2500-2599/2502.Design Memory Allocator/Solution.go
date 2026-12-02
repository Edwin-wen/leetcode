// ============================================================================
// 2502. 设计内存分配器 - 方法一：数组直接模拟
// 【算法思路】
// 使用长度为 n 的整型数组 m 模拟内存空间，0 表示空闲，正整数表示占用的 mID。
// allocate(size, mID)：从左到右扫描数组并累计连续空闲单元个数 cnt，遇到已占用单元则重置 cnt = 0；一旦 cnt == size，说明找到最左侧合法区间 [i - size + 1, i]，将其全部填充为 mID 并返回起始下标。
// freeMemory(mID)：遍历数组，将所有等于 mID 的位置清零并统计释放的单元总数。
// 【图示推演】
// n = 10, 初始 m = [0,0,0,0,0,0,0,0,0,0]
// allocate(1,1)->0, allocate(1,2)->1, allocate(1,3)->2 => m=[1,2,3,0,0,0,0,0,0,0]
// freeMemory(2)->1                                     => m=[1,0,3,0,0,0,0,0,0,0]
// allocate(3,4)->3 (最左连续3个0为[3..5])              => m=[1,0,3,4,4,4,0,0,0,0]
// 【复杂度分析】
// 时间复杂度：单次 allocate 与 freeMemory 均为 O(n)，q 次操作总时间复杂度 O(nq)。
// 空间复杂度：O(n)，内存数组占用 O(n) 空间。
// ============================================================================

type Allocator struct {
	m []int
}

func Constructor(n int) Allocator {
	return Allocator{m: make([]int, n)}
}

func (this *Allocator) Allocate(size int, mID int) int {
	cnt := 0
	for i := 0; i < len(this.m); i++ {
		// 已占用单元打断连续空闲段，清零计数
		if this.m[i] > 0 {
			cnt = 0
		} else if cnt++; cnt == size {
			// 凑满 size 个连续空闲单元，写入 mID 并返回起始下标
			for j := i - size + 1; j <= i; j++ {
				this.m[j] = mID
			}
			return i - size + 1
		}
	}
	return -1
}

func (this *Allocator) FreeMemory(mID int) int {
	ans := 0
	for i := 0; i < len(this.m); i++ {
		// 将所有等于 mID 的单元清零并累加释放数
		if this.m[i] == mID {
			this.m[i] = 0
			ans++
		}
	}
	return ans
}

/**
 * Your Allocator object will be instantiated and called as such:
 * obj := Constructor(n);
 * param_1 := obj.Allocate(size,mID);
 * param_2 := obj.FreeMemory(mID);
 */
