// ============================================================================
// 421. 数组中两个数的最大异或值 - 方法一：0-1 前缀树（Trie）
//
// 【算法思路】
// 题目中所有元素满足 0 <= nums[i] < 2^31，可将每个数视作从第 30 位（最高位）到第 0 位（最低位）的 31 位 0-1 二进制串。
// 异或运算想要尽量大，应从最高位起优先取与当前位相反的比特（0 配 1 或 1 配 0 得 1）。
// 建立二叉树形态的 0-1 前缀树：插入每个数后（或全部插入后），再以每个数 x 从高位到低位在树中贪心查询——只要存在 children[v ^ 1] 分支就走相反位并将结果对应第 i 位置 1，否则只能沿同位分支向下。
//
// 【图示推演】
// 以 4 位简化演示 nums = [3(0011), 5(0101)] 插入与查询：
//            root
//            ╱
//           0
//          ╱ ╲
//         0   1    <- 5 与 3 在第 2 位分叉（1 vs 0）
//          ╲ ╱
//          1 0
//   查询 5(0101): 第3位走0(同), 第2位走0(反,+4), 第1位走1(反,+2), 第0位走1(同) -> 异或=6
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为数组长度，M 为元素值域上界（固定 31 位常数，可视为 O(31n)）。
// 空间复杂度：O(n log M)，前缀树最多存储 31n 个节点。
// ============================================================================

type Trie struct {
	children [2]*Trie
}

func newTrie() *Trie {
	return &Trie{}
}

func (t *Trie) insert(x int) {
	node := t
	// 按二进制第 30 位至第 0 位的顺序把整数插入 0-1 字典树
	for i := 30; i >= 0; i-- {
		v := x >> i & 1
		if node.children[v] == nil {
			node.children[v] = newTrie()
		}
		node = node.children[v]
	}
}

func (t *Trie) search(x int) int {
	node := t
	ans := 0
	for i := 30; i >= 0; i-- {
		v := x >> i & 1
		// 若相反位分支存在则累加 (1 << i) 并走相反分支
		if node.children[v^1] != nil {
			ans |= 1 << i
			node = node.children[v^1]
		} else {
			node = node.children[v]
		}
	}
	return ans
}

func findMaximumXOR(nums []int) (ans int) {
	trie := newTrie()
	for _, x := range nums {
		// 逐个插入并更新全局最大异或和
		trie.insert(x)
		ans = max(ans, trie.search(x))
	}
	return ans
}