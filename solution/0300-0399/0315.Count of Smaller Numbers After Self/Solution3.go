// ============================================================================
// 315. 计算右侧小于当前元素的个数 - 方法三：归并排序统计右侧较小元素
//
// 【题目描述】
// 给你一个整数数组 nums ，按要求返回一个新数组 counts 。数组 counts 有该性质： counts[i] 的值是 nums[i] 右侧小于 nums[i] 的元素的数量。
//
// 示例 1：
//
// 输入：nums = [5,2,6,1]
// 输出：[2,1,1,0]
// 解释：
// 5 的右侧有 2 个更小的元素 (2 和 1)
// 2 的右侧仅有 1 个更小的元素 (1)
// 6 的右侧有 1 个更小的元素 (1)
// 1 的右侧有 0 个更小的元素
//
// 示例 2：
//
// 输入：nums = [-1]
// 输出：[0]
//
// 示例 3：
//
// 输入：nums = [-1,-1]
// 输出：[0,0]
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - -10^4 <= nums[i] <= 10^4
//
// 【算法思路】
// 将原数组每个元素包装为 (数值, 原始下标) 二元组，执行升序归并排序。在合并左右两个有序子区间时：
// 设 leftIdx 指向左半有序段，rightIdx 指向右半有序段（右半段起点为 splitIdx 或 mid + 1）。
// 每当左半段当前元素不大于右半段当前元素（或右半段已全部并入缓冲）而将左半段元素放入结果时，右半段中「已经提前并入缓冲的那部分元素」均严格小于该左侧元素，且原位置都在它的右侧，因此将这些右侧已消耗元素个数累加到该左侧元素原始下标对应的计数中。
//
// 【图示推演】
// 示例：[(5,0), (2,1), (6,2), (1,3)]
// 分治左 [(5,0),(2,1)] -> 合并时 2<5 先入缓冲，随后 5 入缓冲时右侧已消耗 1 个 -> cnt[0]+=1 -> 序为 [(2,1),(5,0)]
// 分治右 [(6,2),(1,3)] -> 合并时 1<6 先入缓冲，随后 6 入缓冲时右侧已消耗 1 个 -> cnt[2]+=1 -> 序为 [(1,3),(6,2)]
// 总合并 [(2,1),(5,0)] 与 [(1,3),(6,2)]: 1 先入; 2 入时右已消耗 1 -> cnt[1]+=1; 5 入时右已消耗 1 -> cnt[0]+=1 -> 最终 [2,1,1,0]
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，标准归并排序时间复杂度。
// - 空间复杂度：O(n)，归并辅助缓存数组与递归栈占线性空间。
// ============================================================================

type Pair struct {
	val   int
	index int
}

var (
	tmp   []Pair
	count []int
)

func countSmaller(nums []int) []int {
	tmp, count = make([]Pair, len(nums)), make([]int, len(nums))
	array := make([]Pair, len(nums))
	for i, v := range nums {
		array[i] = Pair{val: v, index: i}
	}
	sorted(array, 0, len(array)-1)
	return count
}

func sorted(arr []Pair, low, high int) {
	if low >= high {
		return
	}
	mid := low + (high-low)/2
	sorted(arr, low, mid)
	sorted(arr, mid+1, high)
	merge(arr, low, mid, high)
}

func merge(arr []Pair, low, mid, high int) {
	left, right := low, mid+1
	idx := low
	for left <= mid && right <= high {
		// 左侧值 <= 右侧值时，已越过中点被消费的 right - mid - 1 个右侧元素均严格较小
		if arr[left].val <= arr[right].val {
			count[arr[left].index] += right - mid - 1
			tmp[idx], left = arr[left], left+1
		} else {
			tmp[idx], right = arr[right], right+1
		}
		idx++
	}
	for left <= mid {
		// 收尾左半段剩余元素，累加已消费的全部右半段长度
		count[arr[left].index] += right - mid - 1
		tmp[idx] = arr[left]
		idx, left = idx+1, left+1
	}
	for right <= high {
		tmp[idx] = arr[right]
		idx, right = idx+1, right+1
	}
	// 排序
	// 将排好序的临时结果写回原切片
	for i := low; i <= high; i++ {
		arr[i] = tmp[i]
	}
}
