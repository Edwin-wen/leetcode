// ============================================================================
// 3327. 判断 DFS 字符串是否是回文串 - 方法二：显式栈 + 字符串哈希
//
// 【算法思路】
// 当树退化为长度为 10^5 的链时，递归 DFS 可能触发栈溢出。改用显式栈模拟后序遍历：栈中保存 (节点 i, 状态 state)。
// 首次弹出 (i, 0) 时记录子树左端点 l = len(dfsStr) + 1，先压入出栈标记 (i, 1)，再逆序压入所有子节点 (child, 0)，确保子节点按编号升序被访问；再次弹出 (i, 1) 时追加 s[i] 并记录右端点 r。
// 随后对正串 dfsStr 与反转串分别建立滚动哈希，O(1) 校验每个节点区间 [l, r] 的前半与反串对应前半是否一致。
//
// 【图示推演】
// 显式栈模拟后序遍历（以节点 0 的孩子 [1, 2] 为例）：
//   弹出 (0,0) -> 记录 l[0]=1，压入 (0,1)、(2,0)、(1,0)
//   先处理完子树 1，再处理完子树 2
//   弹出 (0,1) -> 追加 s[0]，记录 r[0]=len(dfsStr)，与递归后序完全一致。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈出栈各两次，哈希构建与查询均为 O(n)。
// 空间复杂度：O(n)，显式栈、邻接表及哈希数组均占用线性空间。
// ============================================================================

type Hashing struct {
	p   []int64
	h   []int64
	mod int64
}

func NewHashing(word string, base, mod int64) *Hashing {
	n := len(word)
	p := make([]int64, n+1)
	h := make([]int64, n+1)
	p[0] = 1
	for i := 1; i <= n; i++ {
		p[i] = p[i-1] * base % mod
		h[i] = (h[i-1]*base + int64(word[i-1])) % mod
	}
	return &Hashing{p, h, mod}
}

func (hs *Hashing) query(l, r int) int64 {
	// O(1) 计算子串 [l, r] 的滚动哈希值
	return (hs.h[r] - hs.h[l-1]*hs.p[r-l+1]%hs.mod + hs.mod) % hs.mod
}

func findAnswer(parent []int, s string) (ans []bool) {
	n := len(s)
	g := make([][]int, n)
	for i := 1; i < n; i++ {
		g[parent[i]] = append(g[parent[i]], i)
	}
	dfsStr := []byte{}
	pos := make([][2]int, n)
	stk := [][2]int{{0, 0}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		i, state := cur[0], cur[1]
		if state == 0 {
			pos[i][0] = len(dfsStr) + 1
			stk = append(stk, [2]int{i, 1})
			// 逆序压入子节点，保证出栈顺序按节点编号升序遍历
			for t := len(g[i]) - 1; t >= 0; t-- {
				stk = append(stk, [2]int{g[i][t], 0})
			}
		} else {
			dfsStr = append(dfsStr, s[i])
			pos[i][1] = len(dfsStr)
		}
	}

	const base = 13331
	const mod = 998244353
	h1 := NewHashing(string(dfsStr), base, mod)
	for i, j := 0, len(dfsStr)-1; i < j; i, j = i+1, j-1 {
		dfsStr[i], dfsStr[j] = dfsStr[j], dfsStr[i]
	}
	h2 := NewHashing(string(dfsStr), base, mod)
	for i := 0; i < n; i++ {
		l, r := pos[i][0], pos[i][1]
		k := r - l + 1
		// 比较区间前半段与反转串对应前半段的哈希值判断是否回文
		v1 := h1.query(l, l+k/2-1)
		v2 := h2.query(n-r+1, n-r+1+k/2-1)
		ans = append(ans, v1 == v2)
	}
	return
}
