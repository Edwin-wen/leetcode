// ============================================================================
// 1600. 王位继承顺序 - 方法一：多叉树的前序遍历
//
// 【算法思路】
// 题目定义的 Successor 递推规则本质上是家族多叉树的前序遍历：先访问当前节点，再按出生先后顺序依次遍历其所有子女子树。
// 死亡操作不会改变家族树的结构，只需在输出继承顺序时跳过已去世成员。因此用哈希表 g 按出生顺序存储每个人的子女列表，用哈希集合 dead 记录去世成员。
// birth 和 death 操作均为 O(1)；调用 getInheritanceOrder 时从国王 king 出发做一次递归前序 DFS，将所有不在 dead 中的节点依次加入答案。
//
// 【图示推演】
// 假设家族树：king -> [Alice, Bob]，Alice -> [Jack]，且 Alice 已去世：
//        king
//       ╱    ╲
//    Alice*   Bob
//     │
//    Jack
//   前序遍历顺序: king -> Alice(跳过) -> Jack -> Bob
//   返回继承顺序: [「king」, 「Jack」, 「Bob」]。
//
// 【复杂度分析】
// 时间复杂度：birth 和 death 均为 O(1)；getInheritanceOrder 为 O(n)，其中 n 为家族总人数。
// 空间复杂度：O(n)，用于存储邻接表 g、死亡集合 dead 以及递归调用栈。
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
	// 将新生儿追加到父节点的子女切片末尾
	this.g[parentName] = append(this.g[parentName], childName)
}

func (this *ThroneInheritance) Death(name string) {
	// 标记该成员已去世
	this.dead[name] = true
}

func (this *ThroneInheritance) GetInheritanceOrder() (ans []string) {
	var dfs func(string)
	dfs = func(x string) {
		// 若当前节点未去世，将其加入继承顺序
		if !this.dead[x] {
			ans = append(ans, x)
		}
		// 按出生顺序递归遍历所有子女
		for _, y := range this.g[x] {
			dfs(y)
		}
	}
	dfs(this.king)
	return
}

/**
 * Your ThroneInheritance object will be instantiated and called as such:
 * obj := Constructor(kingName);
 * obj.Birth(parentName,childName);
 * obj.Death(name);
 * param_3 := obj.GetInheritanceOrder();
 */
