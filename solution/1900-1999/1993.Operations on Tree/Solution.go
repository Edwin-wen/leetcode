// ============================================================================
// 1993. 树上的操作 - 方法一：邻接表 + 递归 DFS
//
// 【算法思路】
// 1. 用数组 locked[i] 记录节点 i 的上锁用户（-1 表示未上锁），并建 children 邻接表存储每个节点的子节点列表。
// 2. lock / unlock 均为 O(1) 单点状态检查与修改。
// 3. upgrade(num, user)：先沿 parent 指针向上检查 num 及所有祖先是否均未上锁；若满足，再从 num 递归 DFS 遍历所有子孙，解锁遇到的所有上锁子孙并标记 find = true；若 find 为真则给 num 上锁并返回 true。
//
// 【图示推演】
// upgrade(num, user) 流程：
//   1) 沿 parent[x] 向上爬至根 -1：任一节点 locked[x] != -1 -> 返回 false
//   2) dfs(num) 遍历全部子孙：发现 locked[y] != -1 则解锁并置 find = true
//   3) 若 find == true，置 locked[num] = user 并返回 true
//
// 【复杂度分析】
// 时间复杂度：初始化与 upgrade 为 O(n)，lock 与 unlock 为 O(1)。
// 空间复杂度：O(n)，用于存储 locked、children 邻接表及递归栈。
// ============================================================================

type LockingTree struct {
	locked   []int
	parent   []int
	children [][]int
}

func Constructor(parent []int) LockingTree {
	n := len(parent)
	locked := make([]int, n)
	for i := range locked {
		locked[i] = -1
	}
	children := make([][]int, n)
	for i := 1; i < n; i++ {
		children[parent[i]] = append(children[parent[i]], i)
	}
	return LockingTree{locked, parent, children}
}

func (this *LockingTree) Lock(num int, user int) bool {
	if this.locked[num] == -1 {
		this.locked[num] = user
		return true
	}
	return false
}

func (this *LockingTree) Unlock(num int, user int) bool {
	if this.locked[num] == user {
		this.locked[num] = -1
		return true
	}
	return false
}

func (this *LockingTree) Upgrade(num int, user int) bool {
	x := num
	// 沿父节点指针向上检查自身及所有祖先是否均未上锁
	for ; x != -1; x = this.parent[x] {
		if this.locked[x] != -1 {
			return false
		}
	}
	find := false
	var dfs func(int)
	dfs = func(x int) {
		for _, y := range this.children[x] {
			// 递归遍历子孙节点，解锁所有已上锁子孙并记录 find
			if this.locked[y] != -1 {
				find = true
				this.locked[y] = -1
			}
			dfs(y)
		}
	}
	dfs(num)
	if !find {
		return false
	}
	// 满足全部三个条件，给当前节点 num 上锁
	this.locked[num] = user
	return true
}

/**
 * Your LockingTree object will be instantiated and called as such:
 * obj := Constructor(parent);
 * param_1 := obj.Lock(num,user);
 * param_2 := obj.Unlock(num,user);
 * param_3 := obj.Upgrade(num,user);
 */
