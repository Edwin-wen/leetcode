// ============================================================================
// 4053. 使每个元素变为回文数的最少操作次数 - 方法一：预处理回文数 + 二分查找
// 【算法思路】
// 每次操作加 2 或减 2 不改变奇偶性，且各元素相互独立，因此每个 x 只需变为最近的同奇偶正回文数 p，操作次数为 |x - p| / 2。
// 枚举前缀 1..10^5 分别镜像拼接偶数长度与奇数长度回文数，按奇偶分组排序。查询时在同奇偶有序表中二分首个 >= x 的回文，与前驱回文比较取最小距离除以 2 累加。
// 【图示推演】
// 预处理分组: ps[0](偶回文) = [2, 4, 6, 8, 22, 44, ...], ps[1](奇回文) = [1, 3, ..., 121, 131, ...]
// 示例: nums = [10, 12, 14, 16] (均为偶数，查 ps[0])
// x=10: 前驱8(差2), 后继22(差12) -> min=2 -> 2/2 = 1 次
// x=12: 前驱8(差4), 后继22(差10) -> min=4 -> 4/2 = 2 次
// x=14: 前驱8(差6), 后继22(差8) -> 3次; x=16: 后继22(差6) -> 3次, 总计 9 次
// 【复杂度分析】
// 时间复杂度：预处理 O(M log M)，查询 O(n log M)；空间复杂度：O(M)，M 约 2*10^5。
// ============================================================================

var ps [2][]int64

// init 中预处理偶数位与奇数位回文数并按奇偶排序
func init() {
	for i := int64(1); i <= 100000; i++ {
		s := strconv.FormatInt(i, 10)
		t1 := reverse(s)
		t2 := reverse(s[:len(s)-1])
		// 构造偶数长度回文 x 并按最低位奇偶归类
		x, _ := strconv.ParseInt(s+t1, 10, 64)
		ps[x&1] = append(ps[x&1], x)
		y, _ := strconv.ParseInt(s+t2, 10, 64)
		ps[y&1] = append(ps[y&1], y)
	}
	sort.Slice(ps[0], func(a, b int) bool { return ps[0][a] < ps[0][b] })
	sort.Slice(ps[1], func(a, b int) bool { return ps[1][a] < ps[1][b] })
}

func reverse(s string) string {
	b := []byte(s)
	for i, j := 0, len(b)-1; i < j; i, j = i+1, j-1 {
		b[i], b[j] = b[j], b[i]
	}
	return string(b)
}

func minOperations(nums []int) int64 {
	var ans int64
	for _, x := range nums {
		p := ps[x&1]
		// 在同奇偶有序回文表中二分首个 >= x 的位置
		i := sort.Search(len(p), func(i int) bool { return p[i] >= int64(x) })
		t := int64(1 << 62)
		if i < len(p) {
			t = p[i] - int64(x)
		}
		if i > 0 {
			t = min(t, int64(x)-p[i-1])
		}
		// 比较前后两个相邻回文的距离，除以 2 累加操作数
		ans += t / 2
	}
	return ans
}
