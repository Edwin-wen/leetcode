// ============================================================================
// 1600. 王位继承顺序 - 方法二：显式栈前序遍历
//
// 【算法思路】
// 与方法一相同，王位继承顺序对应多叉树的前序遍历，用哈希表 g 记录子女列表、集合 dead 标记去世成员。
// 当家族树退化为极长的单链时，递归 DFS 可能导致栈溢出。改用显式栈 stk 模拟前序遍历：初始将国王压栈，每次弹出栈顶 x，若 x 未去世则加入答案。
// 随后将 x 的子女列表按逆序压入栈中，保证最年长的孩子位于栈顶并优先被弹出访问。
//
// 【图示推演】
// 假设家族树：king -> [Alice, Bob]，Alice -> [Jack]，Alice 已去世：
//   初始栈: [king]
//   弹出 king -> 输出 king，逆序压入 Bob, Alice -> 栈: [Bob, Alice]
//   弹出 Alice -> 已去世跳过，压入 Jack -> 栈: [Bob, Jack]
//   弹出 Jack -> 输出 Jack -> 栈: [Bob]
//   弹出 Bob -> 输出 Bob -> 栈空，结果: [「king」, 「Jack」, 「Bob」]。
//
// 【复杂度分析】
// 时间复杂度：birth 和 death 均为 O(1)；getInheritanceOrder 为 O(n)，n 为家族总人数。
// 空间复杂度：O(n)，用于存储树结构、死亡集合及显式遍历栈。
// ============================================================================

type ThroneInheritance struct {
	king string
	dead map[string]bool
	g    map[string][]string
}

func Constructor(kingName string) ThroneInheritance {
	return ThroneInheritance{kingName, map[string]bool{}, map[string][]string{}}
}

func (this *ThroneInheritance) Birth(parentName string, childName string) {
	this.g[parentName] = append(this.g[parentName], childName)
}

func (this *ThroneInheritance) Death(name string) {
	this.dead[name] = true
}

func (this *ThroneInheritance) GetInheritanceOrder() (ans []string) {
	// 用切片模拟显式栈，初始压入国王
	stk := []string{this.king}
	for len(stk) > 0 {
		x := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		// 若成员未去世则加入继承顺序
		if !this.dead[x] {
			ans = append(ans, x)
		}
		children := this.g[x]
		// 逆序将子女压栈，保证最年长孩子先被访问
		for i := len(children) - 1; i >= 0; i-- {
			stk = append(stk, children[i])
		}
	}
	return
}

/**
 * Your ThroneInheritance object will be instantiated and called as such:
 * obj := Constructor(kingName);
 * obj.Birth(parentName,childName);
 * obj.Death(name);
 * param_3 := obj.GetInheritanceOrder();
 */
